package com.sega.f2fextension.ads;

import android.app.Activity;
import android.util.Log;
import com.sega.RESULT;
import com.sega.f2fextension.Android_IAB;
import com.sega.f2fextension.F2FAndroidJNI;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class Android_RewardVideo {
    public static final int REWARDEDVIDEO_COMPLETED = 4;
    public static final int REWARDEDVIDEO_END = 2;
    public static final int REWARDEDVIDEO_FAILED = -1;
    public static final int REWARDEDVIDEO_FAILED_TO_START = -2;
    public static final int REWARDEDVIDEO_INIT_FAILED = -3;
    public static final int REWARDEDVIDEO_LOADED = 0;
    public static final int REWARDEDVIDEO_LOADING = 6;
    public static final int REWARDEDVIDEO_SHOWING_INTERRUPTED = 3;
    public static final int REWARDEDVIDEO_STARTED = 1;
    public static final int REWARDEDVIDEO_WAITING = 5;
    public static final String REWARD_VIDEO_CONSENT_STATUS = "REWARD_VIDEO_CONSENT_STATUS";
    public static final String TAG = "Android_RewardVideo";
    protected boolean mInited = false;
    protected LinkedList<Android_F2F_RewardVideo> mListRewardVideos;

    protected int getAdsProvider() {
        return 0;
    }

    protected Android_F2F_RewardVideo createRewardVideo(String str, int r3) {
        Android_F2F_RewardVideo android_F2F_RewardVideo = new Android_F2F_RewardVideo();
        android_F2F_RewardVideo.onInit(str, r3);
        return android_F2F_RewardVideo;
    }

    protected String getAdsID(int r3) {
        return Android_Ads.ADS_ID(getAdsProvider(), 2, r3);
    }

    public RESULT onInit(Activity activity) {
        if (this.mInited) {
            return RESULT.S_INITED;
        }
        if (getAdsID(0).isEmpty()) {
            F2FAndroidJNI.callbackRewardVideo(-1, -3, 0.0f, "");
            return RESULT.S_EMPTY;
        }
        this.mInited = true;
        this.mListRewardVideos = new LinkedList<>();
        if (!getAdsID(0).isEmpty()) {
            Android_F2F_RewardVideo android_F2F_RewardVideoCreateRewardVideo = createRewardVideo(getAdsID(0), 0);
            android_F2F_RewardVideoCreateRewardVideo.onLoad();
            this.mListRewardVideos.add(android_F2F_RewardVideoCreateRewardVideo);
        } else {
            this.mListRewardVideos.add(null);
        }
        return RESULT.S_OK;
    }

    public RESULT onLoad(int r6) {
        if (!this.mInited || r6 >= this.mListRewardVideos.size() || (r6 != -1 && this.mListRewardVideos.get(r6) == null)) {
            F2FAndroidJNI.callbackRewardVideo(r6, -3, 0.0f, "");
            Log.e(TAG, "OnLoad ERROR with type : " + r6);
            if (!this.mInited) {
                return RESULT.S_NOT_INITED;
            }
            if (r6 >= this.mListRewardVideos.size() || (r6 != -1 && this.mListRewardVideos.get(r6) == null)) {
                return RESULT.S_NOT_EXIST;
            }
        }
        Log.d(TAG, "OnLoad with type : " + r6);
        if (r6 >= 0) {
            if (this.mListRewardVideos.get(r6) != null) {
                this.mListRewardVideos.get(r6).onLoad();
                return RESULT.S_OK;
            }
            return RESULT.S_FAILED;
        }
        for (int r7 = 0; r7 < this.mListRewardVideos.size(); r7++) {
            if (this.mListRewardVideos.get(r7) != null) {
                this.mListRewardVideos.get(r7).onLoad();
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
        for (int r1 = 0; r1 < this.mListRewardVideos.size(); r1++) {
            getAdsID(r1);
            if (this.mListRewardVideos.get(r1) != null) {
                this.mListRewardVideos.get(r1).onLoad();
            }
        }
        return true;
    }

    public RESULT onShow(int r5) {
        if (Android_IAB.stateUserRemoveAds() == 1) {
            return RESULT.S_FAILED;
        }
        if (!this.mInited || r5 >= this.mListRewardVideos.size() || (r5 < this.mListRewardVideos.size() && this.mListRewardVideos.get(r5) == null)) {
            F2FAndroidJNI.callbackRewardVideo(r5, -3, 0.0f, "");
            Log.e(TAG, "OnShow ERROR with type : " + r5);
            if (!this.mInited) {
                return RESULT.S_NOT_INITED;
            }
            if (r5 >= this.mListRewardVideos.size() || (r5 < this.mListRewardVideos.size() && this.mListRewardVideos.get(r5) == null)) {
                return RESULT.S_NOT_EXIST;
            }
        }
        Log.d(TAG, "OnShow with type : " + r5);
        if (r5 >= 0 && this.mListRewardVideos.get(r5) != null) {
            this.mListRewardVideos.get(r5).onShow();
            return RESULT.S_OK;
        }
        return RESULT.S_FAILED;
    }

    public RESULT isAvailable(int r3) {
        if (!this.mInited) {
            return RESULT.S_NOT_INITED;
        }
        if (Android_IAB.stateUserRemoveAds() == 1) {
            return RESULT.S_FAILED;
        }
        if (r3 >= 0 && r3 < this.mListRewardVideos.size() && this.mListRewardVideos.get(r3) != null && this.mListRewardVideos.get(r3).isAvailable()) {
            return RESULT.S_OK;
        }
        return RESULT.S_FAILED;
    }

    public void onDestroy() {
        if (this.mInited) {
            Log.d(TAG, "onDestroy");
            for (int r1 = 0; r1 < this.mListRewardVideos.size(); r1++) {
                if (this.mListRewardVideos.get(r1) != null) {
                    this.mListRewardVideos.get(r1).onDestroy();
                }
            }
            this.mInited = false;
        }
    }

    public void onStop() {
        if (this.mInited) {
            Log.d(TAG, "onStop");
        }
    }

    public void onResume() {
        if (this.mInited) {
            Log.d(TAG, "onResume");
            for (int r0 = 0; r0 < this.mListRewardVideos.size(); r0++) {
                if (this.mListRewardVideos.get(r0) != null) {
                    this.mListRewardVideos.get(r0).onResume();
                }
            }
        }
    }

    public void onPause() {
        if (this.mInited) {
            Log.d(TAG, "onPause");
            for (int r0 = 0; r0 < this.mListRewardVideos.size(); r0++) {
                if (this.mListRewardVideos.get(r0) != null) {
                    this.mListRewardVideos.get(r0).onPause();
                }
            }
        }
    }

    public void setConsent(boolean z) {
        if (this.mInited) {
            Log.v(TAG, "Consent status of reward video set to :" + z);
        }
    }
}
