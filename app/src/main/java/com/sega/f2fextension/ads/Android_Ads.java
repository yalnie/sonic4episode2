package com.sega.f2fextension.ads;

import android.app.Activity;
import android.widget.RelativeLayout;
import com.sega.RESULT;
import com.sega.f2fextension.Android_Utils;
import com.sega.f2fextension.F2FAndroidJNI;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Android_Ads {
    public static final int INTERSTITIAL_INTERSTITIAL = 1;
    public static final int INTERSTITIAL_PRESTITIAL = 0;
    public static final int INTERSTITIAL_RESUME = 2;
    public static final int INTERSTITIAL_XPROMOTION = 3;
    public static final int NUMBER_INTERS = 4;
    public static final String TAG = "Android_Ads";
    public static final String TAG_SDK_VER = "F2F_SDK_VERSION";
    public static final int TYPE_ADS_BANNER = 0;
    public static final int TYPE_ADS_INIT = -1;
    public static final int TYPE_ADS_INTERSTITIAL = 1;
    public static final int TYPE_ADS_REWARD_VIDEO = 2;
    protected boolean isInitialized = false;
    protected boolean gridShowBeforeInit = false;

    protected boolean INTERNAL_init() {
        return false;
    }

    public boolean isInterstitialDisplay() {
        return false;
    }

    public void onClearValue() {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart(Activity activity) {
    }

    public void onStop(Activity activity) {
    }

    public void reInit() {
    }

    public Map<String, Object> setChildTag(Map<String, Object> map) {
        return map;
    }

    public void setConsentTrackBehaviousAds(boolean z) {
    }

    public void setLayout(RelativeLayout relativeLayout) {
    }

    public void setRegionAdsTrack(int r1) {
    }

    public static Android_Ads create() {
        return new Android_Ads();
    }

    public void init() {
        if (this.isInitialized) {
            return;
        }
        this.isInitialized = true;
        F2FAndroidJNI.jni_callback_SEGA_State(2);
    }

    public static String ADS_ID(int r0, int r1, int r2) {
        return "";
    }

    public RESULT validGridButton() {
        return RESULT.S_ERROR;
    }

    public RESULT validPopJamButton() {
        return RESULT.S_ERROR;
    }

    public RESULT validBannerAds() {
        return RESULT.S_ERROR;
    }

    public boolean usePopUpBanner() {
        return Android_Utils.USE_POPUP_WINDOW;
    }

    protected RESULT validRewardVideo() {
        return RESULT.S_ERROR;
    }

    protected RESULT validInterstitial() {
        return RESULT.S_ERROR;
    }

    public void printfSDK() {
        boolean z = Android_Utils.NO_ADS;
    }
}
