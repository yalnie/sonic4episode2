package com.sega.f2fextension;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.amazon.a.a.o.b;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.sega.f2fextension.tracking.Android_Tracking_Interface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class Android_Tracking {
    private static final String APP_OPEN_TIME_KEY = "f2f_app_open";
    public static final String IAP_purchase = "af_purchase";
    public static final Map<Integer, String> MAP_EVENT_CODE;
    private static final String PAST_VERSION_KEY = "past_version";
    static final String TAG = "Android_Tracking";
    public static final int TYPE_APPCENTER = 1;
    public static final int TYPE_APPSFLYER = 0;
    public static final int TYPE_COUNT = 2;
    public static final int TYPE_INVALID = -1;
    public static final String ad_clicked = "ad_clicked";
    public static final String ad_impression = "ad_impression";
    public static final String ad_request = "ad_request";
    public static final String age_gate_complete = "age_gate";
    public static final String app_update = "game_update";
    public static final String emulation_boot = "emu_boot";
    public static final String interstitial_click = "ad_interstitial_clicked";
    private static Android_Tracking_Interface[] mTrackingImps = null;
    public static final String native_click = "ad_native_clicked";
    public static final String pausemenu_end = "pause_duration";
    public static final String pausemenu_start = "pause_start";
    public static final String session_length = "session_length";
    public static final String session_offline = "session_without_connectivity";
    public static final String session_online = "session_with_connectivity";
    private static Boolean have_init_analytics = false;
    private static Boolean is_start_tracking = false;
    private static boolean m_is_enable_anonymous_tracking = false;

    public enum EAdType {
        interstitial,
        ad_native,
        cross_ads,
        banner_ads,
        reward_ads
    }

    public enum EEvent {
        ad_initialize,
        ad_complete,
        ad_request,
        ad_impression,
        ad_banner_clicked,
        ad_native_clicked,
        ad_interstitial_clicked,
        ad_clicked,
        pause_menu_open,
        pause_menu_duration,
        level_start,
        level_complete,
        app_reopen,
        first_open
    }

    public enum EParam {
        ses_id,
        timestamp,
        ad_type
    }

    static {
        HashMap map = new HashMap();
        map.put(4, emulation_boot);
        map.put(0, pausemenu_start);
        map.put(1, pausemenu_end);
        MAP_EVENT_CODE = Collections.unmodifiableMap(map);
    }

    private static Bundle getBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
        }
        return bundle;
    }

    protected static Android_Tracking_Interface getTrackingImp(int r4) {
        if (mTrackingImps == null) {
            mTrackingImps = new Android_Tracking_Interface[2];
        }
        Android_Tracking_Interface[] android_Tracking_InterfaceArr = mTrackingImps;
        Android_Tracking_Interface android_Tracking_Interface = android_Tracking_InterfaceArr[r4];
        if (android_Tracking_Interface == null && r4 == 0) {
            try {
                Class<?> cls = Class.forName("com.sega.f2fextension.tracking.Android_Tracking_Appsflyer");
                Method method = cls != null ? cls.getMethod("create", null) : null;
                if (method != null) {
                    mTrackingImps[r4] = (Android_Tracking_Interface) method.invoke(null, null);
                }
            } catch (ClassNotFoundException e) {
                Log.e(TAG, "ERROR : getTrackingImp: ClassNotFoundException:" + e.getMessage());
            } catch (IllegalAccessException e2) {
                Log.e(TAG, "ERROR : getTrackingImp: IllegalAccessException:" + e2.getMessage());
            } catch (IllegalArgumentException e3) {
                Log.e(TAG, "ERROR : getTrackingImp: IllegalArgumentException:" + e3.getMessage());
            } catch (NoSuchMethodException e4) {
                Log.e(TAG, "ERROR : getTrackingImp: NoSuchMethodException:" + e4.getMessage());
            } catch (SecurityException e5) {
                Log.e(TAG, "ERROR : getTrackingImp: SecurityException:" + e5.getMessage());
            } catch (InvocationTargetException e6) {
                Log.e(TAG, "ERROR : getTrackingImp: InvocationTargetException:" + e6.getMessage());
            }
            Android_Tracking_Interface[] android_Tracking_InterfaceArr2 = mTrackingImps;
            if (android_Tracking_InterfaceArr2[r4] == null) {
                android_Tracking_InterfaceArr2[r4] = new Android_Tracking_Interface();
            }
        } else if (android_Tracking_Interface == null && r4 == 1 && android_Tracking_Interface == null) {
            android_Tracking_InterfaceArr[r4] = new Android_Tracking_Interface();
        }
        return mTrackingImps[r4];
    }

    protected static void setAnonymousTrackingEnable(boolean z) {
        m_is_enable_anonymous_tracking = z;
    }

    public static boolean isAnonymousTrackingEnable() {
        return m_is_enable_anonymous_tracking;
    }

    public static boolean isConsentAnalyticsTracking() {
        return F2FAndroidJNI.legalGetTypeAdsTracking(1) == 1;
    }

    private static void _logEvent(int r1, EEvent eEvent, Map<String, Object> map) {
        if (Android_Utils.NO_TRACKING) {
            return;
        }
        handleEvent(r1, eEvent.toString(), map);
        getTrackingImp(r1).track(eEvent.toString(), map);
    }

    private static void _logEvent(int r1, String str, Map<String, Object> map) {
        if (Android_Utils.NO_TRACKING) {
            return;
        }
        handleEvent(r1, str, map);
        getTrackingImp(r1).track(str, map);
    }

    protected static void trackAdInitialize() {
        Log.d(TAG, "@trackAdInitialize");
        _logEvent(0, EEvent.ad_initialize, (Map<String, Object>) null);
    }

    protected static void trackAdComplete() {
        Log.d(TAG, "@trackAdComplete");
        _logEvent(0, EEvent.ad_complete, (Map<String, Object>) null);
    }

    public static void onCreate(Activity activity, Application application) {
        if (Android_Utils.NO_TRACKING) {
            return;
        }
        for (int r0 = 0; r0 < 2; r0++) {
            getTrackingImp(r0).onCreate(activity, application);
        }
    }

    public static void pauseTracking(int r2) {
        for (int r0 = 0; r0 < 2; r0++) {
            getTrackingImp(r0).pauseTrack(r2);
        }
    }

    public static void beginTracking() {
        if (Android_Utils.NO_TRACKING || !Android_Age.haveCompleteAllState() || is_start_tracking.booleanValue()) {
            return;
        }
        is_start_tracking = true;
        if (have_init_analytics.booleanValue()) {
            return;
        }
        have_init_analytics = true;
        for (int r2 = 0; r2 < 2; r2++) {
            getTrackingImp(r2).init(Android_Utils.ADS_ID(ADS_ID.ID_APPSFYLER_DEV_KEY), Android_Utils.ADS_ID(ADS_ID.ID_APPCENTER_SECRET));
            try {
                String str = Android_Utils.getActivity().getPackageManager().getPackageInfo(Android_Utils.getActivity().getPackageName(), 0).versionName;
                if (!str.equals(UserValue.getValueDataString(PAST_VERSION_KEY, ""))) {
                    trackEvent(r2, app_update, "{\"app_version\":" + str + "}");
                    UserValue.saveValueString(PAST_VERSION_KEY, str);
                }
            } catch (PackageManager.NameNotFoundException e) {
                ExceptionHandler.getInstance().logException(e, null);
            }
            getTrackingImp(r2).beginTrack();
        }
    }

    public static void trackAdRequest(EAdType eAdType) {
        Log.d(TAG, "@trackAdRequest - type=" + eAdType.toString());
        HashMap map = new HashMap(1);
        map.put(EParam.ses_id.toString(), getDeviceID());
        map.put(EParam.ad_type.toString(), eAdType.toString());
        _logEvent(0, EEvent.ad_request, map);
    }

    public static void trackAdImpression(EAdType eAdType) {
        Log.d(TAG, "@trackAdImpression - type=" + eAdType.toString());
        HashMap map = new HashMap(1);
        map.put(EParam.ses_id.toString(), getDeviceID());
        map.put(EParam.ad_type.toString(), eAdType.toString());
        _logEvent(0, EEvent.ad_impression, map);
    }

    public static void trackAdClick(EAdType eAdType) {
        Log.d(TAG, "@trackAdClick - type=" + eAdType.toString());
        HashMap map = new HashMap(1);
        map.put(EParam.ses_id.toString(), getDeviceID());
        map.put(EParam.ad_type.toString(), eAdType.toString());
        if (eAdType == EAdType.interstitial) {
            _logEvent(0, EEvent.ad_interstitial_clicked, map);
        } else if (eAdType == EAdType.banner_ads) {
            _logEvent(0, EEvent.ad_banner_clicked, map);
        } else if (eAdType == EAdType.ad_native) {
            _logEvent(0, EEvent.ad_native_clicked, map);
        }
    }

    public static void trackEvent(int r2, String str) {
        Log.d(TAG, "@trackEvent: " + str);
        _logEvent(r2, str, (Map<String, Object>) null);
    }

    public static void trackEvent(int r2, String str, String str2, String str3) {
        Log.d(TAG, "@trackEvent: " + str + ", name: " + str2 + ", " + str3);
        HashMap map = new HashMap(1);
        map.put(str2, str3);
        _logEvent(r2, str, map);
    }

    public static void trackEvent(int r2, String str, HashMap<String, Object> map) {
        Log.d(TAG, "@trackEvent: " + str);
        _logEvent(r2, str, map);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:6:0x0007, B:8:0x000d, B:10:0x0027, B:9:0x0022), top: B:15:0x0007 }] */
    public static void trackEvent(int r2, String str, @Nullable String str2) {
        HashMap map;
        if (Android_Utils.NO_TRACKING) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.length() > 0) {
                    map = (HashMap) new Gson().fromJson(str2, new TypeToken<HashMap<String, Object>>() { // from class: com.sega.f2fextension.Android_Tracking.1
                    }.getType());
                } else {
                    map = new HashMap();
                }
            } catch (Exception e) {
                ExceptionHandler.getInstance().logException(e, TAG);
                return;
            }
        } else {
            map = new HashMap();
        }
        trackEvent(r2, str, (HashMap<String, Object>) map);
    }

    public static void trackEventJSON(int r4, String str, String str2) {
        Map<String, Object> map;
        if (Android_Utils.NO_TRACKING) {
            return;
        }
        if (str2 != null && str2 != "") {
            map = (Map) new Gson().fromJson(str2, new TypeToken<HashMap<String, Object>>() { // from class: com.sega.f2fextension.Android_Tracking.2
            }.getType());
        } else {
            map = new HashMap<>();
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Log.d(TAG, "eventName " + str + " | " + entry.getKey() + "/" + entry.getValue());
            }
        }
        getTrackingImp(r4).track(str, map);
    }

    public static void printVerionWithTag(String str) {
        for (int r0 = 0; r0 < 2; r0++) {
            getTrackingImp(r0).printVerionWithTag(str);
        }
    }

    public static String getDeviceID() {
        return getTrackingImp(0).getDeviceTrackingID();
    }

    public static void trackSessionStart(boolean z) {
        Android_Utils.startTimer(Android_Utils.TimerName.SESSION_LENGTH);
        trackEvent(0, "session_start");
        HashMap map = new HashMap();
        map.put("ses_id", getDeviceID());
        if (z) {
            trackEvent(0, session_online, (HashMap<String, Object>) map);
        } else {
            trackEvent(0, session_offline, (HashMap<String, Object>) map);
        }
    }

    public static void trackSessionEnd() {
        long jStopTimer = Android_Utils.stopTimer(Android_Utils.TimerName.SESSION_LENGTH);
        if (jStopTimer > 0) {
            Log.d(TAG, "trackSessionEnd, length = " + jStopTimer);
            HashMap map = new HashMap();
            map.put("ses_id", getDeviceID());
            map.put("num_sec", Long.toString(jStopTimer));
            trackEvent(0, session_length, (HashMap<String, Object>) map);
        }
    }

    private static void handleEvent(int r2, String str, Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (str.equals(emulation_boot)) {
            map.put(Android_Utils.TimerName.PAUSE_DURATION.toString(), Long.valueOf(Android_Utils.stopTimer(Android_Utils.TimerName.SEC_SINCE_STARTUP)));
            return;
        }
        if (str.equals(pausemenu_start)) {
            Android_Utils.startTimer(Android_Utils.TimerName.PAUSE_DURATION);
            return;
        }
        if (str.equals(pausemenu_end)) {
            map.put(Android_Utils.TimerName.PAUSE_DURATION.toString(), Long.valueOf(Android_Utils.stopTimer(Android_Utils.TimerName.PAUSE_DURATION)));
            return;
        }
        if (str.equals(session_length)) {
            map.put(Android_Utils.TimerName.SESSION_LENGTH.toString(), Long.valueOf(Android_Utils.stopTimer(Android_Utils.TimerName.SESSION_LENGTH)));
        } else if (str.equals(IAP_purchase)) {
            map.put(getTrackingImp(r2).getStringTrack(Android_Tracking_Interface.REVENUE), Android_IAB.getNumberIAP((String) map.get(b.B)));
            map.put(getTrackingImp(r2).getStringTrack(Android_Tracking_Interface.CURRENCY), Android_IAB.getCurrencyIAP());
        }
    }

    private static int GetAppLaunchTime() {
        int valueDataInt = UserValue.getValueDataInt(APP_OPEN_TIME_KEY, 0);
        UserValue.saveValueInt(APP_OPEN_TIME_KEY, valueDataInt + 1);
        return valueDataInt;
    }

    public static void trackAppLaunchTime(long j) {
        int r0 = GetAppLaunchTime();
        Log.d(TAG, "trackAppLaunchTime " + r0);
        if (r0 == 0) {
            trackEvent(0, EEvent.first_open.toString());
        } else {
            trackEvent(0, EEvent.app_reopen.toString(), "timestamp", Long.toString(j));
        }
    }

    public static void logException(Exception exc) {
        getTrackingImp(0).logException(exc);
    }
}
