package com.amazon.a;

import android.app.Activity;

/* JADX INFO: compiled from: CrossPlatformPluginUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f129a = new com.amazon.a.a.o.c("CrossPlatformPluginUtils");

    private static boolean a() {
        if (a.b() != null) {
            return a.b().h();
        }
        return false;
    }

    public static void a(Activity activity) {
        com.amazon.a.a.o.a.a.a(a.d(), "AppstoreSDK not initialized");
        if (a()) {
            return;
        }
        a.b().c(activity);
        com.amazon.a.a.o.c cVar = f129a;
        if (com.amazon.a.a.o.c.f111a) {
            cVar.a("Notified Visibility for activity:" + activity);
        }
    }
}
