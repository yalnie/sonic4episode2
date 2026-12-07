package com.sega.f2fextension;

import com.sega.sonic4episode2.R;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.vending.expansion.downloader.Constants;
import com.mineloader.fox.AudioHelper$$ExternalSyntheticApiModelOutline0;
import cz.msebera.android.httpclient.HttpStatus;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class Android_Notification {
    private static final String APP_NAME = "J_F2F_APP_NAME";
    private static final String NUMBER_NOTIFY = "J_F2F_NUMBER_NOTIFY";
    private static String PAD = "F2F_NOTIFY_PAD_";
    private static String TAG = "Android_Notification";
    private static boolean m_have_set_notify_resource = false;
    static Android_Notification m_notify_mgr = null;
    private static boolean m_use_notification = true;
    private String m_app_name = "";
    private int m_number_notify = 0;

    public static Android_Notification getNotifyMgr() {
        if (m_notify_mgr == null) {
            m_notify_mgr = new Android_Notification();
        }
        return m_notify_mgr;
    }

    public static Boolean useNotify() {
        return Boolean.valueOf(m_use_notification);
    }

    public static void setUseNotify(Boolean bool) {
        m_use_notification = bool.booleanValue();
    }

    public Android_Notification() {
        Log.d(TAG, "Android_Notification");
    }

    protected void setAppName(Context context, String str) {
        this.m_app_name = str;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).edit();
        editorEdit.putString(APP_NAME, str);
        editorEdit.apply();
    }

    protected void setNumberNotify(Context context, int r4) {
        this.m_number_notify = r4;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).edit();
        editorEdit.putInt(NUMBER_NOTIFY, r4);
        editorEdit.apply();
    }

    protected void ResetNotify(Context context) {
        setNotifyCounterToSave(context, 0);
    }

    private int getNotifyCounterFromSave(Context context) {
        if (context != null) {
            return context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).getInt(context.getString(R.string.save_notification), 0);
        }
        return 0;
    }

    private void setNotifyCounterToSave(Context context, int r4) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).edit();
        editorEdit.putInt(context.getString(R.string.save_notification), r4);
        editorEdit.apply();
    }

    private String getNotifyDisplayStringFromSave(Context context, int r5) {
        if (context == null) {
            return "";
        }
        return context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).getString(PAD + "STR_" + Integer.toString(r5), "");
    }

    private long getNotifyDisplayTimeFromSave(Context context, int r6) {
        if (context == null) {
            return 0L;
        }
        return context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).getLong(PAD + Integer.toString(r6), 0L);
    }

    private Calendar getTimeAndStringDisplayNotify(int r11) {
        Calendar calendar = Calendar.getInstance();
        int[] r0 = F2FAndroidJNI.GetArrayDate();
        calendar.set(1, r0[0]);
        calendar.set(2, r0[1] - 1);
        calendar.set(5, r0[2]);
        calendar.set(11, r0[3]);
        calendar.set(12, r0[4]);
        calendar.set(13, r0[5]);
        Log.d(TAG, "Time correct is : " + r0[0] + Constants.FILENAME_SEQUENCE_SEPARATOR + r0[1] + Constants.FILENAME_SEQUENCE_SEPARATOR + r0[2] + " " + r0[3] + Constants.FILENAME_SEQUENCE_SEPARATOR + r0[4] + Constants.FILENAME_SEQUENCE_SEPARATOR + r0[5]);
        return calendar;
    }

    private String getAppName(Context context) {
        String str = this.m_app_name;
        if (str == null || (str != null && str.isEmpty())) {
            this.m_app_name = context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).getString(APP_NAME, "");
        }
        return this.m_app_name;
    }

    private int getNumberNotify(Context context) {
        if (this.m_number_notify == 0) {
            this.m_number_notify = context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).getInt(NUMBER_NOTIFY, 7);
        }
        return this.m_number_notify;
    }

    public void setNotifyResourceToSave(Context context) {
        if (context != null && Android_F2F.IsInitActivity() && F2FAndroidJNI.isInitParam()) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getString(R.string.share_preference_file), 0).edit();
            int numberNotify = getNumberNotify(context);
            for (int r1 = 0; r1 < numberNotify; r1++) {
                String notifyParam = F2FAndroidJNI.getNotifyParam(r1, 6);
                if (notifyParam.isEmpty()) {
                    return;
                }
                editorEdit.putString(PAD + "STR_" + Integer.toString(r1), notifyParam);
                StringBuilder sb = new StringBuilder();
                sb.append(PAD);
                sb.append(Integer.toString(r1));
                editorEdit.putLong(sb.toString(), getTimeAndStringDisplayNotify(r1).getTimeInMillis());
            }
            editorEdit.apply();
            m_have_set_notify_resource = true;
        }
    }

    public void setAlarm(Context context) {
        int notifyCounterFromSave;
        if (context != null && m_use_notification && (notifyCounterFromSave = getNotifyCounterFromSave(context)) < getNumberNotify(context)) {
            long notifyDisplayTimeFromSave = getNotifyDisplayTimeFromSave(context, notifyCounterFromSave);
            if (notifyDisplayTimeFromSave <= 0) {
                return;
            }
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent(context, (Class<?>) Android_AlarmReceiver.class);
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setAction("android.media.action.DISPLAY_NOTIFICATION");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, HttpStatus.SC_SWITCHING_PROTOCOLS, intent, 67108864);
            String str = new SimpleDateFormat("yyyy-MM-dd  HH-mm-ss").format(Long.valueOf(notifyDisplayTimeFromSave));
            Log.d(TAG, "Time Actual is : " + str);
            alarmManager.set(0, notifyDisplayTimeFromSave, broadcast);
        }
    }

    public void onAlarm(Context context) {
        Class<?> cls;
        Bitmap bitmapDecodeResource;
        Log.d(TAG, "onReceive Alarm Receiver : ");
        if (context == null) {
            return;
        }
        Android_Age.setContext(context);
        if (m_use_notification) {
            int notifyCounterFromSave = getNotifyCounterFromSave(context);
            Log.d(TAG, "onReceive Alarm Receiver : " + notifyCounterFromSave);
            String notifyDisplayStringFromSave = getNotifyDisplayStringFromSave(context, notifyCounterFromSave);
            Log.d(TAG, "onReceive TEXT : " + notifyDisplayStringFromSave);
            setNotifyCounterToSave(context, notifyCounterFromSave + 1);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (Build.VERSION.SDK_INT < 24 || notificationManager.areNotificationsEnabled()) {
                notificationManager.cancelAll();
                Intent intent = new Intent();
                try {
                    cls = Class.forName("com.mineloader.fox.FoxActivity_Core");
                } catch (Exception e) {
                    e.printStackTrace();
                    cls = null;
                }
                if (cls == null) {
                    return;
                }
                intent.setClass(context, cls);
                intent.setFlags(536870912);
                PendingIntent activity = PendingIntent.getActivity(context, (int) System.currentTimeMillis(), intent, 67108864);
                NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
                String appName = getAppName(context);
                bigTextStyle.setBigContentTitle(appName).bigText(notifyDisplayStringFromSave);
                try {
                    bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).icon);
                } catch (PackageManager.NameNotFoundException unused) {
                    bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_launcher);
                }
                NotificationCompat.Builder contentText = new NotificationCompat.Builder(context, "SEGA_NOTIFY").setSmallIcon(R.drawable.icon_sega).setContentTitle(appName).setLargeIcon(bitmapDecodeResource).setTicker(notifyDisplayStringFromSave).setContentText(notifyDisplayStringFromSave);
                contentText.setStyle(bigTextStyle);
                contentText.setContentIntent(activity);
                NotificationManager notificationManager2 = (NotificationManager) context.getSystemService("notification");
                if (Build.VERSION.SDK_INT >= 26) {
                    notificationManager2.createNotificationChannel(AudioHelper$$ExternalSyntheticApiModelOutline0.m("SEGA_NOTIFY", "Notification", 3));
                    contentText.setChannelId("SEGA_NOTIFY");
                }
                notificationManager2.notify((context.getPackageName() + TAG).hashCode(), contentText.build());
            }
        }
    }
}
