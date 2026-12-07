package com.mineloader.fox;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class VibHelper {
    private static VibHelper instance = new VibHelper();
    private Context context = null;

    public void Init() {
    }

    public void Vibrate(int r1) {
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public static VibHelper getInstance() {
        return instance;
    }
}
