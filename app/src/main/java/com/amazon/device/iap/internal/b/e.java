package com.amazon.device.iap.internal.b;

import com.amazon.a.a.o.f;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

/* JADX INFO: compiled from: PurchaseRequestTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final e b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<String> f190a = new ConcurrentSkipListSet();

    public boolean a(String str) {
        if (f.a(str)) {
            return false;
        }
        return this.f190a.remove(str);
    }

    public void b(String str) {
        if (f.a(str)) {
            return;
        }
        this.f190a.add(str);
    }

    public static e a() {
        return b;
    }
}
