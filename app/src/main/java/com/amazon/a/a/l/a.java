package com.amazon.a.a.l;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: ActivityResult.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f55a;
    private final int b;
    private final int c;
    private final Intent d;

    public a(Activity activity, int r2, int r3, Intent intent) {
        this.f55a = activity;
        this.b = r2;
        this.c = r3;
        this.d = intent;
    }

    public Activity a() {
        return this.f55a;
    }

    public int b() {
        return this.b;
    }

    public Intent c() {
        return this.d;
    }

    public int d() {
        return this.c;
    }

    public String toString() {
        return "ActivtyResult: [ requestCode: " + this.b + ", resultCode: " + this.c + ", activity: " + this.f55a + ", intent: " + this.d + "]";
    }
}
