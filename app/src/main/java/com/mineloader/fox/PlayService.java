package com.mineloader.fox;

import android.content.Intent;
import android.util.Log;
import com.sega.f2fextension.Android_Utils;

/* JADX INFO: loaded from: classes.dex */
public class PlayService {
    public static final int ACHIEVEMENT_POPUP = 1;
    public static final int LEADERBOARD_POPUP = 0;
    public static final int SIGN_IN_FAILED = 1;
    public static final int SIGN_IN_SUCCEED = 0;
    protected static final String TAG = "PlayService";
    protected boolean mIsInited = false;
    private FoxActivity_Core mActivityRef = null;

    public void showOnlineSignIn() {
    }

    public void showPopUpPlayService(int r1) {
    }

    public void submitAchievement(int r1, int r2) {
    }

    public void submitLeaderboard(int r1, int r2) {
    }

    public static PlayService create() {
        return new PlayService();
    }

    protected boolean init(FoxActivity_Core foxActivity_Core) {
        if (Android_Utils.NO_GG_SERVICE || this.mIsInited) {
            return false;
        }
        this.mIsInited = true;
        this.mActivityRef = foxActivity_Core;
        return true;
    }

    protected FoxActivity_Core getActivity() {
        FoxActivity_Core foxActivity_Core = this.mActivityRef;
        return foxActivity_Core != null ? foxActivity_Core : (FoxActivity_Core) Android_Utils.getActivity();
    }

    public void onActivityResult(int r1, int r2, Intent intent) {
        Log.e(TAG, "Unknown ActivityResult" + r1);
    }
}
