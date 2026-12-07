package com.sega.f2fextension;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class Android_AlarmReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Android_Notification.useNotify().booleanValue()) {
            Android_Notification.getNotifyMgr().onAlarm(context);
            Android_Notification.getNotifyMgr().setAlarm(context);
        }
    }
}
