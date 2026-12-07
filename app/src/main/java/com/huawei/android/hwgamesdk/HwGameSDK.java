package com.huawei.android.hwgamesdk;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class HwGameSDK {
    private static final String TAG = "HwGameSDK";
    private GameEngineCallBack mGameEngineCallback = null;

    public interface GameEngineCallBack {
        void changeContinuousFpsMissedRate(int r1, int r2);

        void changeDxFpsRate(int r1, float f);

        void changeFpsRate(int r1);

        void changeMuteEnabled(boolean z);

        void changeSpecialEffects(int r1);

        void queryExpectedFps(int[] r1, int[] r2);
    }

    public enum GameScene {
        GAME_LAUNCH_BEGIN,
        GAME_LAUNCH_END,
        GAME_SCENECHANGE_BEGIN,
        GAME_SCENECHANGE_END,
        GAME_INSCENE;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static GameScene[] valuesCustom() {
            GameScene[] gameSceneArrValuesCustom = values();
            int length = gameSceneArrValuesCustom.length;
            GameScene[] gameSceneArr = new GameScene[length];
            System.arraycopy(gameSceneArrValuesCustom, 0, gameSceneArr, 0, length);
            return gameSceneArr;
        }
    }

    public int getApiLevel() {
        throw new NoExtAPIException("method not supported.");
    }

    public boolean registerGame(GameEngineCallBack gameEngineCallBack) {
        Log.d(TAG, "registerGame");
        this.mGameEngineCallback = gameEngineCallBack;
        throw new NoExtAPIException("registerGame isn't supported.");
    }

    public void notifyGameScene(GameScene gameScene, int r4, int r5) {
        Log.d(TAG, "gameScene:" + gameScene + ", cpuLevel:" + r4 + ", gpuLevel:" + r5);
        throw new NoExtAPIException("notifyGameScene isn't supported.");
    }

    public void notifyContinuousFpsMissed(int r3, int r4, int r5) {
        Log.d(TAG, "notifyContinuousFpsMissed, cycle: " + r3 + ", maxFrameMissed:" + r4 + ", times: " + r5);
        throw new NoExtAPIException("notifyContinuousFpsMissed isn't supported.");
    }

    public void notifyFpsDx(int r3, float f, int r5) {
        Log.d(TAG, "notifyFpsDx, cycle: " + r3 + ", maxFrameDx:" + f + ", frame: " + r5);
        throw new NoExtAPIException("notifyFpsDx isn't supported.");
    }

    public void notifyFpsChanged(float f, float f2) {
        Log.d(TAG, "notifyFpsChanged, oldFps:" + f + ", newFps: " + f2);
        throw new NoExtAPIException("notifyFpsChanged isn't supported.");
    }
}
