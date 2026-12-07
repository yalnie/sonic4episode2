package com.sega.f2fextension;

import android.util.Log;
import android.widget.RelativeLayout;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class Android_MP {
    protected static final int STATE_IN_ROOM_VALUE_ADD = 11;
    protected static final int STATE_IN_ROOM_VALUE_CHANGE = 12;
    protected static final int STATE_IN_ROOM_VALUE_REMOVE = 13;
    protected static final int STATE_QUIT_MATCH_BE_KICKED = 2;
    protected static final int STATE_QUIT_MATCH_INVALID = -1;
    protected static final int STATE_QUIT_MATCH_IN_GAME = 1;
    protected static final int STATE_QUIT_MATCH_NO_RESPOND = 3;
    protected static final int STATE_QUIT_MATCH_PRESS_BTN = 0;
    protected static final int STATE_QUIT_MATCH_ROOM_FULL = 4;
    protected static final int STATE_REMAIN_PLAYER_VALUE_ADD = 14;
    protected static final int STATE_REMAIN_PLAYER_VALUE_CHANGE = 15;
    protected static final int STATE_REMAIN_PLAYER_VALUE_REMOVE = 16;
    protected static final int STATE_ROOM_ADD = 0;
    protected static final int STATE_ROOM_CHANGE = 1;
    protected static final int STATE_ROOM_CREATE = 3;
    public static final int STATE_ROOM_DISABLE = 3;
    protected static final int STATE_ROOM_EXIT = 5;
    public static final int STATE_ROOM_FULL = 1;
    public static final int STATE_ROOM_IDLE = 0;
    public static final int STATE_ROOM_INVALID = -1;
    protected static final int STATE_ROOM_JOIN = 4;
    protected static final int STATE_ROOM_KICK = 7;
    public static final int STATE_ROOM_PLAYING = 2;
    protected static final int STATE_ROOM_REFRESH = 8;
    protected static final int STATE_ROOM_REMOVE = 2;
    protected static final int STATE_ROOM_START = 6;
    protected static final int STATE_START_MP_SERVICE = 9;
    protected static final int STATE_STOP_MP_SERVICE = 10;
    protected static final String TAG = "Android_MP";
    protected static final int USER_ID_EMAIL = 2;
    protected static final int USER_ID_UID = 0;
    protected static final int USER_ID_USER_NAME = 1;
    private static String mNameMultiplayer = "";

    protected void createMatch(String str, String str2) {
    }

    protected void deleteMatch(String str) {
    }

    protected void deletePlayingMatch(String str) {
    }

    protected void findMatch() {
    }

    protected boolean init(Android_Auth android_Auth, RelativeLayout relativeLayout) {
        return true;
    }

    public boolean isFocus() {
        return false;
    }

    protected void joinMatch(String str, String str2, String str3) {
    }

    public boolean onBackKey() {
        return false;
    }

    protected void onCloseAllLayout() {
    }

    public void onDestroy() {
    }

    protected void onHandleInRoomView(int r1, String str, String str2, String str3, String str4, String str5, int r7, long j, long j2, String[] strArr) {
    }

    protected void onListRoomsViewModify(int r1, String str, String str2, String str3, String str4, int r6, String[] strArr) {
    }

    protected void onOpenLayout(int r1) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    protected void onVisibleMatchListView(boolean z) {
    }

    protected void quickMatch() {
    }

    protected void quitMatch(String str, String str2, boolean z, int r4) {
    }

    protected void refreshMatch(String str, String str2) {
    }

    protected void restoreStateMatch(String str) {
    }

    protected void sendDataToServer(String str) {
    }

    protected void startMatch(String str, String str2, String str3, String str4, boolean z) {
    }

    static Android_MP create() {
        return new Android_MP();
    }

    public static Android_MP create(Android_Auth android_Auth, RelativeLayout relativeLayout) {
        Log.e(TAG, "Default instance");
        Android_MP android_MP = new Android_MP();
        if (android_MP.init(android_Auth, relativeLayout)) {
            return android_MP;
        }
        return null;
    }

    private static Android_MP createRealtimeDatabaseFirebase() {
        try {
            Class<?> cls = Class.forName("com.sega.f2fextension.firebase.Android_RealtimeDatabase_Firebase");
            Constructor<?> constructor = cls != null ? cls.getConstructor(null) : null;
            if (constructor != null) {
                Android_MP android_MP = (Android_MP) constructor.newInstance(null);
                Log.e(TAG, "FINISH new instance");
                return android_MP;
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

    protected Android_MP() {
    }

    public static void setNameDatabase(String str) {
        mNameMultiplayer = str;
    }

    public static String getNameDatabase() {
        if (mNameMultiplayer.isEmpty()) {
            mNameMultiplayer = F2FAndroidJNI.getNameMPDB();
        }
        return mNameMultiplayer;
    }
}
