package com.sega.f2fextension;

import android.content.Intent;
import com.sega.RESULT;

/* JADX INFO: loaded from: classes.dex */
public class Android_Play {
    public static final int RESULT_CONNECTED = 0;
    public static final int RESULT_DISCONNECTED = 1;
    public static final int RESULT_RECONNECT_REQUIRED = 0;
    public static final int STATE_DISCONNECT_GG_PLAY = 2;
    public static final int STATE_START_GG_PLAY = 0;
    public static final int STATE_STOP_GG_PLAY = 1;
    private static final String TAG = "Android_Play";
    public static boolean USE_ANONYMOUS_SIGNIN = true;
    protected static String m_default_web_id = "";
    protected Android_MP m_multiplayer_service;
    protected Android_Config m_remote_config;

    protected int getCodeResult(int r1) {
        return -1;
    }

    protected boolean isFocus() {
        return false;
    }

    protected boolean isSignedIn() {
        return false;
    }

    protected void onActivityResult(int r1, int r2, Intent intent) {
    }

    protected boolean onBackKey() {
        return false;
    }

    protected void onDestroy() {
    }

    protected void onDestroyMPService() {
    }

    public boolean onHandlePlayerClient() {
        return false;
    }

    protected void onInit() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public boolean onShowAchievementPopUp() {
        return false;
    }

    public boolean onShowLeaderboardPopUp() {
        return false;
    }

    protected void onStop() {
    }

    public boolean onSubmitScoreLeaderboard(String str, long j) {
        return false;
    }

    public boolean onUnlockAchievement(String str) {
        return false;
    }

    protected Android_Play() {
    }

    protected boolean onStartMPService() {
        if (this.m_multiplayer_service != null) {
            return false;
        }
        this.m_multiplayer_service = Android_MP.create();
        return true;
    }

    protected boolean onStopMPService() {
        this.m_multiplayer_service = null;
        return true;
    }

    protected RESULT isMPValid() {
        if (Android_MP.getNameDatabase().isEmpty()) {
            return RESULT.S_NOT_EXIST;
        }
        if (this.m_multiplayer_service == null) {
            return RESULT.S_NULL_POINTER;
        }
        return RESULT.S_OK;
    }

    protected void onStartRemoteConfig() {
        if (this.m_remote_config == null) {
            this.m_remote_config = Android_Config.create(new Android_Config.Android_Config_Callback() { // from class: com.sega.f2fextension.Android_Play.1
                @Override // com.sega.f2fextension.Android_Config.Android_Config_Callback
                public void onFailed() {
                }

                @Override // com.sega.f2fextension.Android_Config.Android_Config_Callback
                public void onSucceed(String str, Object obj) {
                }
            });
        }
    }

    public static void setDefaultWebID(String str) {
        m_default_web_id = str;
    }

    public String getUserAdsID() {
        return "UNKNOWN";
    }

    protected void onHandleState(int r1, boolean z) {
        F2FAndroidJNI.jni_callback_SEGA_State(9);
        F2FAndroidJNI.jni_callback_SEGA_State(10);
    }

    public static int GET_GAME_ACTIVITY_CODE(int r1) {
        return Android_Utils.getActivity().getGGPlay().getCodeResult(r1);
    }
}
