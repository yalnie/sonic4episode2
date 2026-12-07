package com.sega.f2fextension;

import android.content.Context;
import android.content.res.AssetManager;
import android.opengl.GLSurfaceView;
import com.sega.RESULT;

/* JADX INFO: loaded from: classes.dex */
public class F2FAndroidJNI {
    public static String ANDROID_ADS_SELECTION = "AdsNetwork";
    public static final int ANDROID_STATE_BACKGROUND = 1;
    public static final int ANDROID_STATE_BECOME_ACTIVE = 3;
    public static final int ANDROID_STATE_FOREGROUND = 2;
    public static final int ANDROID_STATE_LAUNCH = 0;
    public static final int ANDROID_STATE_RESIGN_ACTIVE = 4;
    public static final int ANDROID_STATE_TERMINAL = 5;
    public static String ANDROID_VERSION = "Version";
    public static final int F2F_STR_DIALOG_BUTTON_CANCEL = 38;
    public static final int F2F_STR_DIALOG_BUTTON_OK = 39;
    public static String NO_AD_SAVE = "NoAds";
    public static String PREVIOUS_SUBCRIBLE_STATE = "PREVIOUS_SUBCRIBLE_STATE";
    public static final int STRING_BACKKEY_DISABLE = 100024;
    public static final int STRING_BTN_OPT_OUT = 100013;
    public static final int STRING_BTN_SET_AGE = 100012;
    public static final int STRING_BTN_WD_CONSENT = 100014;
    public static final int STRING_GDPR_CLICK = 100021;
    public static final int STRING_GDPR_PRIVACY = 100019;
    public static final int STRING_GDPR_TERM = 100020;
    public static final int STRING_LEGAL_DEVICEID_SHARE = 100007;
    public static final int STRING_LEGAL_OPTOUT_INS = 100008;
    public static final int STRING_LEGAL_OVER_AGE = 100005;
    public static final int STRING_LEGAL_UNDER_AGE = 100006;
    public static final int STRING_MORE_INFO = 100011;
    public static final int STRING_MORE_INFO_ANDROID = 100010;
    public static final int STRING_MORE_INFO_IOS = 100009;
    public static final int STRING_SCR_WD_CONSENT = 100015;
    public static final int STRING_SCR_WD_CONSENT_OVER = 100016;
    public static final int STRING_SCR_WD_CONSENT_OVER1 = 100017;
    public static final int STRING_SCR_WD_CONSENT_OVER2 = 100018;

    enum SEGA_WEBSITES {
        TERMS_OF_USE,
        PRIVCY_POLICY,
        CONTACT
    }

    public static native String GETSTR(int r0);

    public static native int[] GetArrayDate();

    public static native void SetJavaObj(Object obj);

    public static native void addItemIAP(String str, String str2, int r2, boolean z);

    public static native void addTypeAdsProvider(int r0);

    public static native void callBackLegalForm(int r0);

    public static native void callBackSegaState(int r0);

    public static native void callbackBannerState(int r0, int r1, int r2);

    public static native void callbackCSState(int r0);

    public static native void callbackGridAds(int r0);

    public static native void callbackIAP(String str, int r1, boolean z);

    public static native void callbackInterstitialAds(int r0, int r1);

    public static native void callbackPopJam(int r0);

    public static native void callbackRewardVideo(int r0, int r1, float f, String str);

    public static native void callbackStateIAU(int r0);

    public static native int canHandleBackButtonAtState(int r0);

    public static native byte[] capturePixelInNative(int r0, int r1, int r2);

    public static native boolean containFlagCS(int r0);

    public static native boolean containTypeAdsProvider(int r0);

    public static native byte[] convertArray(long j, int r2);

    public static native void dialogCallFuncBtn(int r0, int r1);

    public static native void dialogCallbackVisible(int r0, int r1, boolean z);

    public static native int dialogGetTag(int r0);

    public static native boolean dialogIsVisible(int r0);

    public static native int[] getBannerInfo(int r0);

    public static native int getCSCreateTicketViewType();

    public static native String getCSInfo(int r0);

    public static native int getCountryType();

    public static native int getF2FCoppaAge();

    public static native String getNameMPDB();

    public static native String getNotifyParam(int r0, int r1);

    public static native String getPopJamVideoFeedUrl();

    public static native int getTypeAdsProvider(int r0);

    public static native String getURL(int r0);

    public static native void glEventQueue(float f);

    public static native RESULT hideBanner(int r0);

    public static native void infoPlayPassChangeHandler(int r0, int r1);

    public static native boolean isBannerForcePause(int r0);

    public static native boolean isInitParam();

    public static native boolean isInterstitialDisplay();

    public static native boolean isRVForPaidUser();

    public static native boolean isUserConsentGDPR();

    public static native boolean isUserWithdrawConsent();

    public static native boolean legalCanChangeAdsBehavious();

    public static native boolean legalContainTickBoxDataCollection(int r0);

    public static native void legalDialogEvent(int r0, int r1);

    public static native int legalGetAdsChoice();

    public static native int legalGetAgePointByDetermine(int r0);

    public static native int legalGetAgeRange();

    public static native int legalGetCurrentTypeRegion();

    public static native String legalGetSpecificString();

    public static native int legalGetTypeAdsTracking(int r0);

    public static native int legalGetUserAge();

    public static native void legalSetUserAge(int r0);

    public static native boolean legalUseNewFlowType(int r0);

    static native void nativeSetApkPath(String str);

    static native void nativeSetContext(Context context, AssetManager assetManager);

    public static native void onCreateMatch();

    public static native void onDialogMPVisible(int r0, boolean z);

    public static native void onFindQuickMatch();

    public static native void onHandleAnonymousIDResult(boolean z);

    public static native void onJoinMatch(String str);

    public static native void onKickPlayer();

    public static native void onQuitCurrentMatch();

    public static native void onReceiveInfoIAUConfig(String str, String str2);

    public static native void onReceiveInfoIAUJSONConfig(boolean z, String str);

    public static native void onStartMatch();

    public static native void onStopMPService();

    public static native boolean onVerifyNameCS(String str);

    static native void readDataAssert(String str, String str2, long j, long j2);

    public static native boolean receiceRoomChangeFromServer(int r0, String str, String str2);

    public static native void receiveDataFromServer(String str);

    public static native void setAppState(int r0);

    public static native void setGLScreenSize(int r0, int r1);

    public static native void setMPUserIDParam(int r0, String str);

    public static native void setObbFileName(String str, int r1);

    public static native void setPremiumUserInfo(String str, int r1);

    public static native void setScreenScaleDesity(float f, float f2);

    public static native void setScreenSize(int r0, int r1);

    public static native void setSupportNewGGPlayAPI(boolean z);

    public static native void setSupportPlayPass();

    public static native void setupNativeCrashesListener(String str);

    public static native RESULT showBanner(int r0);

    public static native boolean useFirebaseFeature();

    public static native void verifyConsentAds();

    public static void jni_callbackIAP(String str, int r1, boolean z) {
        callbackIAP(str, r1, z);
    }

    public static void jni_callback_SEGA_State(int r1) {
        if (Android_F2F.IsInitActivity()) {
            callBackSegaState(r1);
        }
    }

    public static void jni_callbackInterstitialAds(int r2, int r3) {
        GLSurfaceView gLView;
        if (r3 == 1) {
            GLSurfaceView gLView2 = Android_Utils.getActivity().getGLView();
            if (gLView2 != null && gLView2.getVisibility() == 0) {
                gLView2.setVisibility(4);
            }
        } else if (r3 == 3 && (gLView = Android_Utils.getActivity().getGLView()) != null && gLView.getVisibility() != 0) {
            gLView.setVisibility(0);
        }
        callbackInterstitialAds(r2, r3);
    }
}
