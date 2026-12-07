package org.cocos2dx.enginedata;

import com.amazon.a.a.o.b.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.cocos2dx.enginedata.magic.a;

/* JADX INFO: loaded from: classes2.dex */
public class EngineDataManager implements IEngineDataManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f204a = "EngineDataManager";
    private static final int b = 1000;
    private static final String c = "1.0.0.0";
    private List<IEngineDataManager> d;

    public int getVersionCode() {
        return 1000;
    }

    public EngineDataManager() {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(new a());
    }

    public String getVersionName() {
        return c;
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public String getVendorInfo() {
        StringBuilder sb = new StringBuilder();
        for (int r1 = 0; r1 < this.d.size(); r1++) {
            sb.append(this.d.get(r1).getVendorInfo());
            if (r1 < this.d.size() - 1) {
                sb.append(f.f110a);
            }
        }
        return sb.toString();
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public boolean init(IEngineDataManager.OnSystemCommandListener onSystemCommandListener) {
        Iterator<IEngineDataManager> it = this.d.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().init(onSystemCommandListener)) {
                z = true;
            }
        }
        return z;
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void destroy() {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void pause() {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void resume() {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().resume();
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyGameStatus(IEngineDataManager.GameStatus gameStatus, int r4, int r5) {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().notifyGameStatus(gameStatus, r4, r5);
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyContinuousFrameLost(int r3, int r4, int r5) {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().notifyContinuousFrameLost(r3, r4, r5);
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyLowFps(int r3, float f, int r5) {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().notifyLowFps(r3, f, r5);
        }
    }

    @Override // org.cocos2dx.enginedata.IEngineDataManager
    public void notifyFpsChanged(float f, float f2) {
        Iterator<IEngineDataManager> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().notifyFpsChanged(f, f2);
        }
    }
}
