package com.amazon.device.iap.internal.a;

/* JADX INFO: compiled from: ReceiptParsingException.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f181a = 7955687159702952249L;
    private final String b;
    private final String c;

    public e(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public e(String str, String str2, Throwable th) {
        super(th);
        this.b = str;
        this.c = str2;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }
}
