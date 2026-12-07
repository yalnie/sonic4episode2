package com.sega.f2fextension;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.CountDownTimer;
import com.sega.f2fextension.ads.Android_BannerAds;

/* JADX INFO: loaded from: classes.dex */
public class Android_NetworkStatus {
    public static final int INTERNET_NOT_AVAILABLE = 0;
    public static final int INTERNET_WIFI = 2;
    public static final int INTERNET_WWAN = 1;
    private static Activity activity;
    private static CountDownTimer timer;
    private static Android_NetworkStatus instance = new Android_NetworkStatus();
    private static int networkStatus = 0;
    private static boolean mNeedToCheckFirst = true;
    private static int mPreviousHavePermission = -1;

    public static Android_NetworkStatus getInstance(Activity activity2) {
        activity = activity2;
        return instance;
    }

    public void checkThreadNetworkConnection() {
        int r2;
        NetworkInfo activeNetworkInfo;
        Activity activity2 = activity;
        if (activity2 == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) activity2.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            r2 = 0;
        } else {
            r2 = 1;
            if (activeNetworkInfo.getType() == 1) {
                r2 = 2;
            }
        }
        int r0 = networkStatus;
        if (r0 != r2 || mNeedToCheckFirst) {
            if (mNeedToCheckFirst) {
                if (r2 == 0) {
                    F2FAndroidJNI.jni_callback_SEGA_State(6);
                } else {
                    F2FAndroidJNI.jni_callback_SEGA_State(5);
                }
            } else if (r0 == 0) {
                F2FAndroidJNI.jni_callback_SEGA_State(5);
            } else if (r2 == 0) {
                F2FAndroidJNI.jni_callback_SEGA_State(6);
            }
            mNeedToCheckFirst = false;
        }
        networkStatus = r2;
    }

    public static int checkNetwork() {
        return networkStatus;
    }

    public static boolean haveNetworkConnection() {
        return networkStatus != 0;
    }

    public static void activateTimer() {
        Activity activity2 = activity;
        if (activity2 == null) {
            activity = Android_Utils.getActivity();
            return;
        }
        if (mPreviousHavePermission == -1) {
            if (Android_Utils.hasPermission(activity2, "android.permission.ACCESS_NETWORK_STATE")) {
                mPreviousHavePermission = 1;
            } else {
                mPreviousHavePermission = 0;
            }
        }
        if (mPreviousHavePermission != 1) {
            return;
        }
        if (timer == null) {
            timer = new CountDownTimer(10000L, Android_BannerAds.TIME_MIN_CACHE) { // from class: com.sega.f2fextension.Android_NetworkStatus.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    Android_NetworkStatus android_NetworkStatus = Android_NetworkStatus.getInstance(Android_NetworkStatus.activity);
                    if (android_NetworkStatus != null) {
                        android_NetworkStatus.checkThreadNetworkConnection();
                    }
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    Android_NetworkStatus.activateTimer();
                }
            };
        }
        timer.cancel();
        timer.start();
    }
}
