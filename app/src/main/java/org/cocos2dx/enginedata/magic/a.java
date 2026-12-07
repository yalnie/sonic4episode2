package org.cocos2dx.enginedata.magic;

import android.util.Log;
import com.huawei.android.hwgamesdk.HwGameSDK;
import com.huawei.android.hwgamesdk.NoExtAPIException;
import org.cocos2dx.enginedata.IEngineDataManager;

/* JADX INFO: compiled from: EngineDataManagerHuawei.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements IEngineDataManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f205a = "EngineDataManagerHuawei";
    private static /* synthetic */ int[] f;
    private IEngineDataManager.OnSystemCommandListener b;
    private boolean c = false;
    private HwGameSDK d = new HwGameSDK();
    private HwGameSDK.GameEngineCallBack e = new HwGameSDK.GameEngineCallBack() { // from class: org.cocos2dx.enginedata.magic.a.1
        @Override // com.huawei.android.hwgamesdk.HwGameSDK.GameEngineCallBack
        public void changeDxFpsRate(int r2, float f2) {
            if (a.this.b != null) {
                a.this.b.onChangeLowFpsConfig(r2, f2);
            }
        }

        @Override // com.huawei.android.hwgamesdk.HwGameSDK.GameEngineCallBack
        public void queryExpectedFps(int[] r2, int[] r3) {
            if (a.this.b != null) {
                a.this.b.onQueryFps(r2, r3);
            }
        }

        @Override // com.huawei.android.hwgamesdk.HwGameSDK.GameEngineCallBack
        public void changeFpsRate(int r2) {
            if (!a.this.c || a.this.b == null) {
                return;
            }
            a.this.b.onChangeExpectedFps(r2);
        }

        @Override // com.huawei.android.hwgamesdk.HwGameSDK.GameEngineCallBack
        public void changeSpecialEffects(int r2) {
            if (a.this.b != null) {
                a.this.b.onChangeSpecialEffectLevel(r2);
            }
        }

        @Override // com.huawei.android.hwgamesdk.HwGameSDK.GameEngineCallBack
        public void changeMuteEnabled(boolean z) {
            if (a.this.b != null) {
                a.this.b.onChangeMuteEnabled(z);
            }
        }

        @Override // com.huawei.android.hwgamesdk.HwGameSDK.GameEngineCallBack
        public void changeContinuousFpsMissedRate(int r2, int r3) {
            if (a.this.b != null) {
                a.this.b.onChangeContinuousFrameLostConfig(r2, r3);
            }
        }
    };

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void destroy() {
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void pause() {
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void resume() {
    }

    static /* synthetic */ int[] a() {
        int[] r0 = f;
        if (r0 != null) {
            return r0;
        }
        int[] r1 = new int[IEngineDataManager.GameStatus.valuesCustom().length];
        try {
            r1[IEngineDataManager.GameStatus.INVALID.ordinal()] = 6;
        } catch (NoSuchFieldError unused) {
        }
        try {
            r1[IEngineDataManager.GameStatus.IN_SCENE.ordinal()] = 5;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            r1[IEngineDataManager.GameStatus.LAUNCH_BEGIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            r1[IEngineDataManager.GameStatus.LAUNCH_END.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            r1[IEngineDataManager.GameStatus.SCENE_CHANGE_BEGIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            r1[IEngineDataManager.GameStatus.SCENE_CHANGE_END.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        f = r1;
        return r1;
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyGameStatus(IEngineDataManager.GameStatus gameStatus, int r5, int r6) {
        HwGameSDK.GameScene gameScene;
        try {
            int r1 = a()[gameStatus.ordinal()];
            if (r1 == 1) {
                gameScene = HwGameSDK.GameScene.GAME_LAUNCH_BEGIN;
            } else if (r1 == 2) {
                gameScene = HwGameSDK.GameScene.GAME_LAUNCH_END;
            } else if (r1 == 3) {
                gameScene = HwGameSDK.GameScene.GAME_SCENECHANGE_BEGIN;
            } else if (r1 == 4) {
                gameScene = HwGameSDK.GameScene.GAME_SCENECHANGE_END;
            } else if (r1 == 5) {
                gameScene = HwGameSDK.GameScene.GAME_INSCENE;
            } else {
                Log.e(f205a, "error type: " + gameStatus);
                return;
            }
            this.d.notifyGameScene(gameScene, r5, r6);
        } catch (NoExtAPIException unused) {
            Log.d(f205a, "Unsupported function: notifyGameStatus");
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyContinuousFrameLost(int r2, int r3, int r4) {
        try {
            this.d.notifyContinuousFpsMissed(r2, r3, r4);
        } catch (NoExtAPIException unused) {
            Log.d(f205a, "Unsupported function: notifyGameStatus");
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyLowFps(int r2, float f2, int r4) {
        try {
            this.d.notifyFpsDx(r2, f2, r4);
        } catch (NoExtAPIException unused) {
            Log.d(f205a, "Unsupported function: notifyGameStatus");
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyFpsChanged(float f2, float f3) {
        try {
            this.d.notifyFpsChanged(f2, f3);
        } catch (NoExtAPIException unused) {
            Log.d(f205a, "Unsupported function: notifyFpsChanged");
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public String getVendorInfo() {
        return "HuaWei:" + this.d.getApiLevel();
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public boolean init(IEngineDataManager.OnSystemCommandListener onSystemCommandListener) {
        if (onSystemCommandListener == null) {
            return false;
        }
        this.b = onSystemCommandListener;
        try {
            int apiLevel = this.d.getApiLevel();
            if (apiLevel < 1) {
                Log.d(f205a, "Unsupported function: HwGameSDK.getApiLevel: " + apiLevel + ", min: 1");
                return false;
            }
            if (apiLevel >= 2) {
                this.c = true;
            }
            return this.d.registerGame(this.e);
        } catch (NoExtAPIException | NoSuchMethodError unused) {
            return false;
        }
    }
}
