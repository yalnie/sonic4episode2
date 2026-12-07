package com.sega.f2fextension;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class Android_Config {
    public static final String TAG = "Android_Config";
    protected Android_Config_Callback mCallBack = null;

    public interface Android_Config_Callback {
        void onFailed();

        void onSucceed(String str, Object obj);
    }

    public static Android_Config create(Android_Config_Callback android_Config_Callback) {
        Log.e(TAG, "Android_Auth: Default instance");
        Android_Config android_Config = new Android_Config();
        if (android_Config.init(android_Config_Callback)) {
            return android_Config;
        }
        return null;
    }

    public static Android_Config createFirebaseConfig() {
        try {
            Class<?> cls = Class.forName("com.sega.f2fextension.firebase.Android_Config_Firebase");
            Constructor<?> constructor = cls != null ? cls.getConstructor(null) : null;
            if (constructor != null) {
                Android_Config android_Config = (Android_Config) constructor.newInstance(null);
                Log.e(TAG, "Android_Auth: FINISH new instance");
                return android_Config;
            }
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "ERROR : ClassNotFoundException:" + e.getMessage());
        } catch (IllegalAccessException e2) {
            Log.e(TAG, "ERROR : IllegalAccessException:" + e2.getMessage());
        } catch (IllegalArgumentException e3) {
            Log.e(TAG, "ERROR : IllegalArgumentException:" + e3.getMessage());
        } catch (InstantiationException e4) {
            e = e4;
            Log.e(TAG, "ERROR : InvocationTargetException:" + e.getMessage());
        } catch (NoSuchMethodException e5) {
            Log.e(TAG, "ERROR : NoSuchMethodException:" + e5.getMessage());
        } catch (SecurityException e6) {
            Log.e(TAG, "ERROR : SecurityException:" + e6.getMessage());
        } catch (InvocationTargetException e7) {
            e = e7;
            Log.e(TAG, "ERROR : InvocationTargetException:" + e.getMessage());
        }
        Log.e(TAG, "FAIL can not create instance");
        return null;
    }

    protected boolean init(Android_Config_Callback android_Config_Callback) {
        this.mCallBack = android_Config_Callback;
        return true;
    }
}
