package com.amazon.device.drm.a;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: LicenseImplementationFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f166a = new a();
    private static volatile c b;

    private a() {
    }

    public static a a() {
        return f166a;
    }

    public c a(Context context) {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    if (com.amazon.a.a.a((Application) context.getApplicationContext())) {
                        b = new com.amazon.device.drm.a.d.c();
                    } else {
                        b = new com.amazon.device.drm.a.b.c();
                    }
                }
            }
        }
        return b;
    }
}
