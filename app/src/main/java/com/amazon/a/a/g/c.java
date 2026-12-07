package com.amazon.a.a.g;

import android.util.Log;

/* JADX INFO: compiled from: SandboxLogHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f31a = true;
    private static final boolean b = true;
    private static final boolean c = true;

    @Override // com.amazon.a.a.g.b
    public boolean a() {
        return true;
    }

    @Override // com.amazon.a.a.g.b
    public boolean b() {
        return true;
    }

    @Override // com.amazon.a.a.g.b
    public boolean c() {
        return true;
    }

    @Override // com.amazon.a.a.g.b
    public void a(String str, String str2) {
        Log.d(str, a(str2));
    }

    @Override // com.amazon.a.a.g.b
    public void b(String str, String str2) {
        Log.e(str, a(str2));
    }

    @Override // com.amazon.a.a.g.b
    public void c(String str, String str2) {
        Log.v(str, a(str2));
    }

    private static String a(String str) {
        return "Appstore SDK - Sandbox Mode: " + str;
    }
}
