package com.amazon.a.a.g;

/* JADX INFO: compiled from: KiwiLogHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.amazon.a.a.o.c f30a = new com.amazon.a.a.o.c("Appstore SDK - Production Mode");

    @Override // com.amazon.a.a.g.b
    public boolean a() {
        return com.amazon.a.a.o.c.f111a;
    }

    @Override // com.amazon.a.a.g.b
    public boolean b() {
        return com.amazon.a.a.o.c.b;
    }

    @Override // com.amazon.a.a.g.b
    public boolean c() {
        return com.amazon.a.a.o.c.b();
    }

    @Override // com.amazon.a.a.g.b
    public void a(String str, String str2) {
        f30a.a(d(str, str2));
    }

    @Override // com.amazon.a.a.g.b
    public void b(String str, String str2) {
        f30a.b(d(str, str2));
    }

    @Override // com.amazon.a.a.g.b
    public void c(String str, String str2) {
        f30a.c(d(str, str2));
    }

    private static String d(String str, String str2) {
        return str + ": " + str2;
    }
}
