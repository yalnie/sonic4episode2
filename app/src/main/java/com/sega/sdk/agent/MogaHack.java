package com.sega.sdk.agent;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.bda.controller.Controller;
import com.bda.controller.IControllerService;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MogaHack {
    /* JADX WARN: Code duplicated, block: B:32:0x004f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public static void init(Controller controller, Context context) {
        Field declaredField = null;
        boolean z = false;
        ServiceConnection serviceConnection = null;
        try {
            Class<?> cls = controller.getClass();
            declaredField = cls.getDeclaredField("mIsBound");
            declaredField.setAccessible(true);
            z = declaredField.getBoolean(controller);
            Field declaredField2 = cls.getDeclaredField("mServiceConnection");
            declaredField2.setAccessible(true);
            serviceConnection = (ServiceConnection) declaredField2.get(controller);
        } catch (IllegalAccessException e) {
            Log.e("MogaHack", "MOGA Lollipop Hack IllegalAccessException (get)", e);
        } catch (IllegalArgumentException e2) {
            Log.e("MogaHack", "MOGA Lollipop Hack IllegalArgumentException (get)", e2);
        } catch (NoSuchFieldException e3) {
            Log.e("MogaHack", "MOGA Lollipop Hack NoSuchFieldException (get)", e3);
        }
        if (z || serviceConnection == null) {
            return;
        }
        Intent intent = new Intent(IControllerService.class.getName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            Log.e("MogaHack", "Somebody is trying to intercept our intent. Disabling MOGA controller for security.");
            return;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
        context.startService(intent);
        context.bindService(intent, serviceConnection, 1);
        try {
            declaredField.setBoolean(controller, true);
        } catch (IllegalAccessException e10) {
            Log.e("MogaHack", "MOGA Lollipop Hack IllegalAccessException (set)", e10);
        } catch (IllegalArgumentException e11) {
            Log.e("MogaHack", "MOGA Lollipop Hack IllegalArgumentException (set)", e11);
        }
    }
}
