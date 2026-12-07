package com.amazon.device.iap.internal.c;

import com.amazon.device.iap.internal.e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SandboxImplementationRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements com.amazon.device.iap.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class, Class> f193a;

    static {
        HashMap map = new HashMap();
        f193a = map;
        map.put(e.class, d.class);
    }

    @Override // com.amazon.device.iap.internal.c
    public <T> Class<T> a(Class<T> cls) {
        return f193a.get(cls);
    }
}
