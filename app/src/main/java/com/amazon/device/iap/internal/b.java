package com.amazon.device.iap.internal;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: ImplementationFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f184a = new b();
    private static final String b = b.class.getName();
    private static volatile e c;

    private b() {
    }

    public static b a() {
        return f184a;
    }

    public e a(Context context) {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    if (com.amazon.a.a.a((Application) context.getApplicationContext())) {
                        c = new com.amazon.device.iap.internal.c.d();
                    } else {
                        c = new com.amazon.device.iap.internal.a.d();
                    }
                }
            }
        }
        return c;
    }
}
