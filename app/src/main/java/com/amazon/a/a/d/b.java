package com.amazon.a.a.d;

/* JADX INFO: compiled from: KiwiException.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f26a = 1;
    private final String b;
    private final String c;
    private final String d;

    /* JADX WARN: 'thıs' call moved to the top of the method (can break code semantics) */
    protected b(String str) {
        this(str, (String) null);
    }

    /* JADX WARN: 'thıs' call moved to the top of the method (can break code semantics) */
    protected b(String str, String str2) {
        this(str, str2, (String) null);
    }

    protected b(String str, String str2, String str3) {
        super(str + ": " + str2 + ": " + str3);
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    protected b(String str, Throwable th) {
        this(str, b(th), th);
    }

    protected b(String str, String str2, Throwable th) {
        this(str, str2, a(th));
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.d;
    }

    private static String a(Throwable th) {
        if (th == null) {
            return null;
        }
        Throwable thC = c(th);
        StringBuilder sb = new StringBuilder();
        sb.append(b(th));
        sb.append(":");
        sb.append(th.getMessage());
        if (th != thC) {
            sb.append("/");
            sb.append(b(thC));
            sb.append(":");
            sb.append(thC.getMessage());
        }
        return sb.toString();
    }

    private static String b(Throwable th) {
        return th.getClass().getName();
    }

    private static Throwable c(Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }
}
