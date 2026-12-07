package com.sega.f2fextension.ads;

import android.util.Log;
import com.sega.RESULT;
import com.sega.f2fextension.Android_IAB;
import com.sega.f2fextension.F2FAndroidJNI;

/* JADX INFO: loaded from: classes.dex */
public class Android_InterstitialAds {
    public static final int INTERS_CLICKED = 2;
    public static final int INTERS_DISMISSED = 3;
    public static final int INTERS_FAILED = -1;
    public static final int INTERS_INIT_FAILED = -2;
    public static final int INTERS_LOADED = 0;
    public static final int INTERS_SHOWN = 1;
    public static final int INTERS_SHOWN_FAILED = 4;
    public static final int INTERS_START_SHOWN = 5;
    public static final int MAX_RELOAD_XPROMOTE = 2;
    public static final String TAG = "Android_InterstitialAds";
    public static final int TIME_REFRESH = 5000;
    public static final int TIME_REFRESH_XPROMOTE = 1000;
    protected boolean mInited = false;
    protected Android_F2F_Interstitial[] mListInterstitials;

    protected boolean checkAdsID() {
        return true;
    }

    protected boolean checkAdsType() {
        return true;
    }

    protected int getAdsCount() {
        return 4;
    }

    protected int getAdsProvider() {
        return 0;
    }

    protected Android_F2F_Interstitial createInterstitial(String str, int r3) {
        Android_F2F_Interstitial android_F2F_Interstitial = new Android_F2F_Interstitial();
        android_F2F_Interstitial.onInit(str, r3, this);
        return android_F2F_Interstitial;
    }

    protected String getAdsID(int r3) {
        return Android_Ads.ADS_ID(getAdsProvider(), 1, r3);
    }

    public RESULT onInit() {
        if (this.mInited) {
            return RESULT.S_INITED;
        }
        this.mInited = true;
        this.mListInterstitials = new Android_F2F_Interstitial[getAdsCount()];
        for (int r0 = 0; r0 < getAdsCount(); r0++) {
            String adsID = getAdsID(r0);
            if (checkAdsID() && adsID.isEmpty()) {
                this.mListInterstitials[r0] = null;
            } else {
                this.mListInterstitials[r0] = createInterstitial(adsID, r0);
            }
        }
        return RESULT.S_OK;
    }

    public boolean onCache() {
        if (!this.mInited) {
            Log.v(TAG, "onCache failed due not init");
            return false;
        }
        Log.v(TAG, "onCache");
        for (int r1 = 0; r1 < getAdsCount(); r1++) {
            getAdsID(r1);
            Android_F2F_Interstitial android_F2F_Interstitial = this.mListInterstitials[r1];
            if (android_F2F_Interstitial != null) {
                android_F2F_Interstitial.onLoad();
            }
        }
        return true;
    }

    public RESULT onShow(int r4) {
        Android_F2F_Interstitial android_F2F_Interstitial;
        if (Android_IAB.stateUserRemoveAds() == 1) {
            return RESULT.S_FAILED;
        }
        if (!this.mInited) {
            return RESULT.S_NOT_INITED;
        }
        Log.d(TAG, "onShow with type : " + r4);
        int adsCount = r4 >= getAdsCount() ? getAdsCount() - 1 : r4;
        if (r4 >= 0 && (android_F2F_Interstitial = this.mListInterstitials[adsCount]) != null) {
            if (android_F2F_Interstitial != null) {
                if (!android_F2F_Interstitial.onShow()) {
                    return RESULT.S_NOT_EXIST;
                }
                return RESULT.S_OK;
            }
            return RESULT.S_FAILED;
        }
        Log.e(TAG, "[ERROR] onShow with type : " + r4 + " FAILED : null pointer !!");
        F2FAndroidJNI.jni_callbackInterstitialAds(r4, -2);
        return RESULT.S_NULL_POINTER;
    }

    public RESULT isAvailable(int r3) {
        Android_F2F_Interstitial android_F2F_Interstitial;
        if (!this.mInited) {
            return RESULT.S_NOT_INITED;
        }
        if (Android_IAB.stateUserRemoveAds() == 1) {
            return RESULT.S_FAILED;
        }
        int adsCount = r3 >= getAdsCount() ? getAdsCount() - 1 : r3;
        if (r3 < 0 || (android_F2F_Interstitial = this.mListInterstitials[adsCount]) == null) {
            Log.e(TAG, "[ERROR] isAvailable :  FAILED with type : " + r3);
            F2FAndroidJNI.jni_callbackInterstitialAds(r3, -2);
            return RESULT.S_NULL_POINTER;
        }
        if (android_F2F_Interstitial.isAvailable()) {
            return RESULT.S_OK;
        }
        return RESULT.S_FAILED;
    }

    public boolean isShown() {
        if (!this.mInited) {
            return false;
        }
        for (int r0 = 0; r0 < getAdsCount(); r0++) {
            Android_F2F_Interstitial android_F2F_Interstitial = this.mListInterstitials[r0];
            if (android_F2F_Interstitial != null && android_F2F_Interstitial.isShow()) {
                return true;
            }
        }
        return false;
    }

    public void onDestroy() {
        if (this.mInited) {
            Log.d(TAG, "onDestroy");
            for (int r0 = 0; r0 < getAdsCount(); r0++) {
                Android_F2F_Interstitial android_F2F_Interstitial = this.mListInterstitials[r0];
                if (android_F2F_Interstitial != null) {
                    android_F2F_Interstitial.onDestroy();
                }
            }
            this.mListInterstitials = null;
            this.mInited = true;
        }
    }

    public void onStop() {
        if (this.mInited) {
            Log.d(TAG, "onStop");
            for (int r0 = 0; r0 < getAdsCount(); r0++) {
                Android_F2F_Interstitial android_F2F_Interstitial = this.mListInterstitials[r0];
                if (android_F2F_Interstitial != null) {
                    android_F2F_Interstitial.onStop();
                }
            }
        }
    }

    public void onResume() {
        if (this.mInited) {
            Log.d(TAG, "onResume");
            for (int r0 = 0; r0 < getAdsCount(); r0++) {
                Android_F2F_Interstitial android_F2F_Interstitial = this.mListInterstitials[r0];
                if (android_F2F_Interstitial != null) {
                    android_F2F_Interstitial.onResume();
                }
            }
        }
    }

    public void onPause() {
        if (this.mInited) {
            Log.d(TAG, "onPause");
            for (int r0 = 0; r0 < getAdsCount(); r0++) {
                Android_F2F_Interstitial android_F2F_Interstitial = this.mListInterstitials[r0];
                if (android_F2F_Interstitial != null) {
                    android_F2F_Interstitial.onPause();
                }
            }
        }
    }

    public Android_F2F_Interstitial getInterstitialByType(int r3) {
        for (int r0 = 0; r0 < getAdsCount(); r0++) {
            if (this.mListInterstitials[r0] != null && (!checkAdsType() || this.mListInterstitials[r0].getType() == r3)) {
                return this.mListInterstitials[r0];
            }
        }
        return null;
    }

    public static String getNameInterstitial(int r1) {
        if (r1 == 0) {
            return "Android_Ads.INTERSTITIAL_PRESTITIAL";
        }
        if (r1 == 1) {
            return "Android_Ads.INTERSTITIAL_INTERSTITIAL";
        }
        if (r1 == 2) {
            return "Android_Ads.INTERSTITIAL_RESUME";
        }
        if (r1 == 3) {
            return "Android_Ads.INTERSTITIAL_XPROMOTION";
        }
        return "Android_Ads.TYPE_UNKNOWN";
    }
}
