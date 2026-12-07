package com.mineloader.fox;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class IntentReceiver extends BroadcastReceiver {
    private static final String logTag = "Sonic4ep2";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i(logTag, "Received intent: " + intent.toString());
        intent.getAction();
    }
}
