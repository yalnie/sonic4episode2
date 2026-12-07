package com.sega.f2fextension;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class Android_Auth {
    public static final String TAG = "Android_Auth";
    protected boolean misInited = false;

    public boolean firebaseAuthWithGoogle(String str, String str2) {
        return false;
    }

    protected boolean init() {
        return true;
    }

    public void signIn() {
    }

    public void signOut() {
    }

    public static Android_Auth create() {
        Log.e(TAG, "Android_Auth: Default instance");
        Android_Auth android_Auth = new Android_Auth();
        if (android_Auth.init()) {
            return android_Auth;
        }
        return null;
    }

    public static Android_Auth createFirebaseAuth() {
        try {
            Class<?> cls = Class.forName("com.sega.f2fextension.firebase.Android_Auth_Firebase");
            Constructor<?> constructor = cls != null ? cls.getConstructor(null) : null;
            if (constructor != null) {
                Android_Auth android_Auth = (Android_Auth) constructor.newInstance(null);
                Log.e(TAG, "Android_Auth: FINISH new instance");
                return android_Auth;
            }
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "ERROR : Android_Auth: ClassNotFoundException:" + e.getMessage());
        } catch (IllegalAccessException e2) {
            Log.e(TAG, "ERROR : Android_Auth: IllegalAccessException:" + e2.getMessage());
        } catch (IllegalArgumentException e3) {
            Log.e(TAG, "ERROR : Android_Auth: IllegalArgumentException:" + e3.getMessage());
        } catch (InstantiationException e4) {
            e = e4;
            Log.e(TAG, "ERROR : Android_Auth: InvocationTargetException:" + e.getMessage());
        } catch (NoSuchMethodException e5) {
            Log.e(TAG, "ERROR : Android_Auth: NoSuchMethodException:" + e5.getMessage());
        } catch (SecurityException e6) {
            Log.e(TAG, "ERROR : Android_Auth: SecurityException:" + e6.getMessage());
        } catch (InvocationTargetException e7) {
            e = e7;
            Log.e(TAG, "ERROR : Android_Auth: InvocationTargetException:" + e.getMessage());
        }
        Log.e(TAG, "Android_Auth: FAIL can not create instance");
        return null;
    }

    public boolean isInited() {
        return this.misInited;
    }
}
