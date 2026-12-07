package org.cocos2dx.enginedata;

import com.sega.f2fextension.ads.Android_InterstitialAds;

/* JADX INFO: loaded from: classes2.dex */
public interface IEngineDataManager {

    public interface OnSystemCommandListener {
        void onChangeContinuousFrameLostConfig(int r1, int r2);

        void onChangeExpectedFps(int r1);

        void onChangeLowFpsConfig(int r1, float f);

        void onChangeMuteEnabled(boolean z);

        void onChangeSpecialEffectLevel(int r1);

        void onQueryFps(int[] r1, int[] r2);
    }

    void destroy();

    String getVendorInfo();

    boolean init(OnSystemCommandListener onSystemCommandListener);

    void notifyContinuousFrameLost(int r1, int r2, int r3);

    void notifyFpsChanged(float f, float f2);

    void notifyGameStatus(GameStatus gameStatus, int r2, int r3);

    void notifyLowFps(int r1, float f, int r3);

    void pause();

    void resume();

    public enum GameStatus {
        LAUNCH_BEGIN(0),
        LAUNCH_END(1),
        SCENE_CHANGE_BEGIN(2),
        SCENE_CHANGE_END(3),
        IN_SCENE(4),
        INVALID(Android_InterstitialAds.TIME_REFRESH);

        private int status;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static GameStatus[] valuesCustom() {
            GameStatus[] gameStatusArrValuesCustom = values();
            int length = gameStatusArrValuesCustom.length;
            GameStatus[] gameStatusArr = new GameStatus[length];
            System.arraycopy(gameStatusArrValuesCustom, 0, gameStatusArr, 0, length);
            return gameStatusArr;
        }

        GameStatus(int r3) {
            this.status = r3;
        }
    }
}
