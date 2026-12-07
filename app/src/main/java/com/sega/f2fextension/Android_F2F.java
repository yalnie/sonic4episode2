package com.sega.f2fextension;

import com.sega.sonic4episode2.R;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.sega.RESULT;
import com.sega.f2fdownloader.f2fDownloaderActivity;
import com.sega.f2fextension.ads.Android_Ads;
import com.sega.f2fextension.ads.Android_GridAds;
import com.sega.f2fextension.ads.Android_PopJam_Activity;
import com.sega.f2fextension.utils.CallableX;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Android_F2F extends f2fBaseActivity {
    public static final int ACTIVITY_STATE_ON_CREATE = 0;
    public static final int ACTIVITY_STATE_ON_DESTROY = 5;
    public static final int ACTIVITY_STATE_ON_PAUSE = 3;
    public static final int ACTIVITY_STATE_ON_RESUME = 2;
    public static final int ACTIVITY_STATE_ON_START = 1;
    public static final int ACTIVITY_STATE_ON_STOP = 4;
    public static final int ADMOB_ADS_PROVIDER = 8;
    public static final int COUNT_ADS_PROVIDER = 12;
    public static final int DURATION = 1000;
    public static final int GL_VIEW_ID = 10999;
    public static final int IS_ADS_PROVIDER = 10;
    public static final int MAX_ADS_PROVIDER = 6;
    public static final int MOPUB_ADS_PROVIDER = 1;
    public static final int NONE_ADS_PROVIDER = 0;
    public static final int REQUEST_ACCESS_BLUETOOTH_ADVERTISE = 1113;
    public static final int REQUEST_ACCESS_BLUETOOTH_CONNECT = 1112;
    public static final int REQUEST_ACCESS_COARSE_LOCATION = 1111;
    public static final int REQUEST_BLUETOOTH_ENABLE = 0;
    public static final int REQUEST_DISCOVERABLE = 1;
    public static final int SEGA_ADS_BEGIN_INIT = 2;
    public static final int SEGA_ADS_DESTROY = 4;
    public static final int SEGA_ADS_FINISH_INIT = 3;
    public static final int SEGA_ALLOW_NOTIFICATION = 11;
    public static final int SEGA_INTERNET_CHANGE_AVAILABLE = 5;
    public static final int SEGA_INTERNET_CHANGE_UNAVAILABLE = 6;
    public static final int SEGA_INTRO_VIDEO_ENDED = 1;
    public static final int SEGA_INTRO_VIDEO_STARTED = 0;
    public static final int SEGA_IN_APP_UPDATE_BEGIN = 7;
    public static final int SEGA_IN_APP_UPDATE_END = 8;
    public static final int SEGA_NOT_ALLOW_NOTIFICATION = 12;
    public static final int SEGA_SIGN_IN_BEGIN = 9;
    public static final int SEGA_SIGN_IN_END = 10;
    static final String TAG = "Android_F2F";
    public static final int UNITY_ADS_PROVIDER = 4;
    public static boolean USE_NEW_GG_PLAY_API = false;
    public static final int VIEW_IDX_ADS_BANNER = 2;
    public static final int VIEW_IDX_DIALOG = 9;
    public static final int VIEW_IDX_IAU = 6;
    public static final int VIEW_IDX_INPUT_NAME = 5;
    public static final int VIEW_IDX_LEGAL_DIALOG = 4;
    public static final int VIEW_IDX_MP = 7;
    public static final int VIEW_IDX_NO_INTERNET = 10;
    public static final int VIEW_IDX_OPENGL = 0;
    public static final int VIEW_IDX_OPENGL_PAUSE = 1;
    public static final int VIEW_IDX_POPJAM = 8;
    public static final int VIEW_IDX_SUBMENU = 3;
    public static Class<?> gameActivityClass;
    static boolean isInitActivity;
    private static LinkedList<Activity> mListActivityStacks;
    ActivityResultCallback<ActivityResult> activityResultCallback;
    CallableX requestPermissionLauncherFailCallback;
    CallableX requestPermissionLauncherSuccessCallback;
    private GLSurfaceView glView = null;
    private Android_Ads mAdsMgr = null;
    private Android_IAB mIABMgr = null;
    private Android_Age mAgeMgr = null;
    private Android_Play mGGPlay = null;
    private Android_IAU mInAppUpdate = null;
    private Android_CS mCSSupport = null;
    private RelativeLayout m_app_main_layout = null;
    private String MAIN_OBB_FILE_NAME = "";
    private String PATH_OBB_FILE_NAME = "";
    private int mUseTypeAdsProvider = 0;
    OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback(true) { // from class: com.sega.f2fextension.Android_F2F.1
        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            Log.d("SSEGA", "Android M handleOnBackPressed");
            Android_F2F.this.onBackGesture();
        }
    };
    String sAssetsPath = "";
    ActivityResultLauncher<String[]> locationPermissionRequest = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.sega.f2fextension.Android_F2F$$ExternalSyntheticLambda2
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            Android_F2F.this.m244lambda$new$2$comsegaf2fextensionAndroid_F2F((Map) obj);
        }
    });
    ActivityResultLauncher<String> singlePermissionRequest = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.sega.f2fextension.Android_F2F$$ExternalSyntheticLambda3
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            Android_F2F.this.m245lambda$new$3$comsegaf2fextensionAndroid_F2F((Boolean) obj);
        }
    });
    ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: com.sega.f2fextension.Android_F2F.5
        @Override // androidx.activity.result.ActivityResultCallback
        public void onActivityResult(ActivityResult activityResult) {
            if (Android_F2F.this.activityResultCallback == null) {
                return;
            }
            Android_F2F.this.activityResultCallback.onActivityResult(activityResult);
        }
    });
    ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.sega.f2fextension.Android_F2F$$ExternalSyntheticLambda4
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            Android_F2F.this.m246lambda$new$4$comsegaf2fextensionAndroid_F2F((Boolean) obj);
        }
    });

    public boolean GetAdsTest() {
        return false;
    }

    public int GetBannerLayout(int r1) {
        return 0;
    }

    public ViewGroup.LayoutParams GetBannerLayoutParams(int r1) {
        return null;
    }

    public int GetNativeAdsLayout(int r1) {
        return 0;
    }

    public int GetOuterViewBannerLayout(int r1) {
        return 0;
    }

    public void HideNativeAds() {
    }

    public void SetFixSizeLayout(ViewGroup viewGroup) {
    }

    public void cacheNativeAds(int r1) {
    }

    public int getPopJamButtonLayout() {
        return -1;
    }

    public int getPopJamMainLayout() {
        return -1;
    }

    public void showNativeAds(int r1) {
    }

    public static boolean IsInitActivity() {
        return isInitActivity;
    }

    public static void onActivityStateCallback(int r3, Activity activity) {
        if (mListActivityStacks == null) {
            mListActivityStacks = new LinkedList<>();
        }
        Android_F2F activity2 = Android_Utils.getActivity();
        if (activity2 != null) {
            if (!Android_Utils.NO_ADS) {
                String localClassName = activity.getLocalClassName();
                Android_CS cSSupport = activity2.getCSSupport();
                if (cSSupport != null && cSSupport.isCSAcivity(localClassName)) {
                    cSSupport.onHandleCSActivity(activity, r3);
                }
            }
            if (activity != activity2) {
                if (r3 == 1) {
                    mListActivityStacks.add(activity);
                } else if (r3 == 4) {
                    mListActivityStacks.remove(activity);
                }
            }
        }
    }

    public static Activity getTopActivity() {
        Activity activity = Android_Utils.getActivity();
        if (Android_PopJam_Activity.isPopJamViewFullyVisible()) {
            activity = Android_PopJam_Activity.getPopJamActivity();
        }
        LinkedList<Activity> linkedList = mListActivityStacks;
        if (linkedList == null || linkedList.isEmpty()) {
            return activity;
        }
        LinkedList<Activity> linkedList2 = mListActivityStacks;
        Activity activity2 = linkedList2.get(linkedList2.size() - 1);
        String localClassName = activity2.getLocalClassName();
        return (!localClassName.contains("sega") || localClassName.contains("IntroVideo")) ? activity : activity2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Android_Utils.NO_ADS = true;
        Android_Utils.NO_GG_SERVICE = true;
        Android_Utils.NO_TRACKING = true;
        Android_Utils.USE_AGE_LEGAL = -1;
        Android_Utils.USE_TEST_URL = 0;
        if (getIntent().getExtras() != null) {
            String stringExtra = getIntent().getStringExtra(f2fDownloaderActivity.MAIN_OBB_NAME);
            if (stringExtra != null) {
                this.MAIN_OBB_FILE_NAME = stringExtra;
            }
            String stringExtra2 = getIntent().getStringExtra(f2fDownloaderActivity.PATH_OBB_NAME);
            if (stringExtra2 != null) {
                this.PATH_OBB_FILE_NAME = stringExtra2;
            }
        }
        getOnBackPressedDispatcher().addCallback(this, this.onBackPressedCallback);
    }

    public void initActivity() {
        Android_Utils.setActivity(this);
        Android_NetworkStatus.getInstance(this);
        UserValue.context = this;
        UserValue.mirageFromOldRef();
        setMainLayout((RelativeLayout) getLayoutInflater().inflate(R.layout.main_layout, (ViewGroup) findViewById(android.R.id.content), false));
        clearLocalNotification(this);
        getIABMgr();
        getAgeMgr();
        getGGPlay();
        getCSSupport();
        if (!Android_Utils.NO_TRACKING) {
            Android_Tracking.onCreate(this, getApplication());
        }
        F2FAndroidJNI.SetJavaObj(this);
        if (Android_Utils.DELAY_TIME_LOAD_NATIVE_LIB <= 0) {
            F2FAndroidJNI.nativeSetContext(this, getAssets());
            F2FAndroidJNI.nativeSetApkPath(getAssetsPath());
            Android_Tracking.trackAppLaunchTime(System.currentTimeMillis());
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.sega.f2fextension.Android_F2F.2
                @Override // java.lang.Runnable
                public void run() {
                    Android_F2F android_F2F = Android_F2F.this;
                    F2FAndroidJNI.nativeSetContext(android_F2F, android_F2F.getAssets());
                    F2FAndroidJNI.nativeSetApkPath(Android_F2F.this.getAssetsPath());
                    Android_Tracking.trackAppLaunchTime(System.currentTimeMillis());
                }
            }, Android_Utils.DELAY_TIME_LOAD_NATIVE_LIB);
        }
        Android_NetworkStatus.activateTimer();
        Android_Utils.handleGetScreenSize();
        if (!Android_Utils.NO_TRACKING) {
            Android_Tracking.beginTracking();
        }
        if (!this.MAIN_OBB_FILE_NAME.isEmpty()) {
            F2FAndroidJNI.setObbFileName(this.MAIN_OBB_FILE_NAME, 0);
        }
        if (!this.PATH_OBB_FILE_NAME.isEmpty()) {
            F2FAndroidJNI.setObbFileName(this.PATH_OBB_FILE_NAME, 1);
        }
        Android_Utils.getUserAdsID();
        isInitActivity = true;
    }

    public void setSystemUiVisibilityImmersive(Activity activity) {
        if (Integer.valueOf(Build.VERSION.SDK).intValue() >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 4102);
            final int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility() | 4102;
            final View decorView = activity.getWindow().getDecorView();
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.sega.f2fextension.Android_F2F.3
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int r2) {
                    if ((r2 & 4) == 0) {
                        decorView.setSystemUiVisibility(systemUiVisibility);
                    }
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        setSystemUiVisibilityImmersive(Android_Utils.getActivity());
        F2FAndroidJNI.setAppState(0);
        try {
            Android_NetworkStatus.getInstance(this).checkThreadNetworkConnection();
            Android_Tracking.trackSessionStart(Android_Utils.getInternetState() != 0);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (isAdsValid()) {
            this.mAdsMgr.onStop(this);
        }
        initLocalNotification();
        F2FAndroidJNI.setAppState(5);
        Android_Tracking.trackSessionEnd();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        F2FAndroidJNI.setAppState(4);
        super.onPause();
        if (isAdsValid()) {
            this.mAdsMgr.onPause();
        }
        F2FAndroidJNI.setAppState(1);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        F2FAndroidJNI.setAppState(2);
        super.onResume();
        if (isAdsValid()) {
            this.mAdsMgr.onResume();
        }
        getGGPlay().onResume();
        clearLocalNotification(this);
        setSystemUiVisibilityImmersive(Android_Utils.getActivity());
        F2FAndroidJNI.setAppState(3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("SSEGA", "onDestroy $$$$");
        super.onDestroy();
        getGGPlay().onDestroy();
        getIABMgr().onFinish();
        exitGame();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    public void onBackGesture() {
        onHandleBackKey();
    }

    public boolean onHandleBackKey() {
        if (Android_Utils.onDialogBackkey()) {
            return true;
        }
        Android_CS android_CS = this.mCSSupport;
        if (android_CS != null && android_CS.onBackKey()) {
            return true;
        }
        Android_Age android_Age = this.mAgeMgr;
        if (android_Age != null && android_Age.onBackKey()) {
            return true;
        }
        Android_Play android_Play = this.mGGPlay;
        if (android_Play != null && android_Play.onBackKey()) {
            return true;
        }
        if (!Android_GridAds.isGridShown()) {
            return false;
        }
        Android_GridAds.onBackKey();
        return true;
    }

    public boolean isFocus() {
        if (Android_GridAds.isGridShown() || Android_Utils.isDialogFocus()) {
            return true;
        }
        Android_CS android_CS = this.mCSSupport;
        if (android_CS != null && android_CS.isFocus()) {
            return true;
        }
        Android_Age android_Age = this.mAgeMgr;
        if (android_Age != null && android_Age.isFocus()) {
            return true;
        }
        Android_Play android_Play = this.mGGPlay;
        return android_Play != null && android_Play.isFocus();
    }

    public void exitGame() {
        initLocalNotification();
        INTERNAL_unbindIAPService();
        if (isAdsValid()) {
            this.mAdsMgr.onDestroy();
        }
        delay(50);
        System.exit(0);
    }

    public void delay(final int r2) {
        runOnUiThread(new Runnable() { // from class: com.sega.f2fextension.Android_F2F.4
            @Override // java.lang.Runnable
            public void run() {
                new Handler().postDelayed(new Runnable() { // from class: com.sega.f2fextension.Android_F2F.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        System.out.println("XXX");
                    }
                }, r2);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r2, int r3, Intent intent) {
        getGGPlay().onActivityResult(r2, r3, intent);
        getIABMgr().onActivityResult(r2, r3, intent);
        Android_CS cSSupport = getCSSupport();
        if (cSSupport != null) {
            cSSupport.onActivityResult(r2, r3, intent);
        }
        super.onActivityResult(r2, r3, intent);
    }

    public Android_IAB getIABMgr() {
        if (this.mIABMgr == null) {
            try {
                Class<?> cls = Class.forName("com.sega.f2fextension.google.Android_IAB_Google");
                Method method = cls != null ? cls.getMethod("create", null) : null;
                if (method != null) {
                    this.mIABMgr = (Android_IAB) method.invoke(null, null);
                }
            } catch (ClassNotFoundException e) {
                Log.e(TAG, "ERROR : getIABMgr: ClassNotFoundException:" + e.getMessage());
            } catch (IllegalAccessException e2) {
                Log.e(TAG, "ERROR : getIABMgr: IllegalAccessException:" + e2.getMessage());
            } catch (IllegalArgumentException e3) {
                Log.e(TAG, "ERROR : getIABMgr: IllegalArgumentException:" + e3.getMessage());
            } catch (NoSuchMethodException e4) {
                Log.e(TAG, "ERROR : getIABMgr: NoSuchMethodException:" + e4.getMessage());
            } catch (SecurityException e5) {
                Log.e(TAG, "ERROR : getIABMgr: SecurityException:" + e5.getMessage());
            } catch (InvocationTargetException e6) {
                Log.e(TAG, "ERROR : getIABMgr: InvocationTargetException:" + e6.getMessage());
            }
            if (this.mIABMgr == null) {
                this.mIABMgr = new Android_IAB();
            }
        }
        return this.mIABMgr;
    }

    private void INTERNAL_unbindIAPService() {
        getIABMgr().onFinish();
    }

    private void INTERNAL_initAds() {
        Class<?> cls;
        if (this.mAdsMgr == null) {
            if (!Android_Utils.NO_ADS) {
                try {
                    int r1 = this.mUseTypeAdsProvider;
                    if (r1 == 1) {
                        cls = Class.forName("com.sega.f2fextension.ads.mopub.Android_Mopub_Ads");
                    } else if (r1 == 4) {
                        cls = Class.forName("com.sega.f2fextension.ads.unity.Android_Unity_Ads");
                    } else if (r1 == 6) {
                        cls = Class.forName("com.sega.f2fextension.ads.applovinmax.Android_Max_Ads");
                    } else if (r1 == 8) {
                        cls = Class.forName("com.sega.f2fextension.ads.admob.Android_AdMob_Ads");
                    } else {
                        cls = r1 == 10 ? Class.forName("com.sega.f2fextension.ads.ironsource.Android_IS_Ads") : null;
                    }
                    Method method = cls != null ? cls.getMethod("create", null) : null;
                    if (method != null) {
                        this.mAdsMgr = (Android_Ads) method.invoke(null, null);
                    }
                } catch (ClassNotFoundException e) {
                    Log.e(TAG, "ERROR : getAdsMgr: ClassNotFoundException:" + e.getMessage());
                } catch (IllegalAccessException e2) {
                    Log.e(TAG, "ERROR : getAdsMgr: IllegalAccessException:" + e2.getMessage());
                } catch (IllegalArgumentException e3) {
                    Log.e(TAG, "ERROR : getAdsMgr: IllegalArgumentException:" + e3.getMessage());
                } catch (NoSuchMethodException e4) {
                    Log.e(TAG, "ERROR : getAdsMgr: NoSuchMethodException:" + e4.getMessage());
                } catch (SecurityException e5) {
                    Log.e(TAG, "ERROR : getAdsMgr: SecurityException:" + e5.getMessage());
                } catch (InvocationTargetException e6) {
                    Log.e(TAG, "ERROR : getAdsMgr: InvocationTargetException:" + e6.getMessage());
                }
            }
            if (this.mAdsMgr == null) {
                this.mAdsMgr = new Android_Ads();
            }
            Android_Ads android_Ads = this.mAdsMgr;
            if (android_Ads != null) {
                android_Ads.setLayout(this.m_app_main_layout);
                this.mAdsMgr.init();
            }
        }
    }

    public boolean isAdsValid() {
        return this.mAdsMgr != null;
    }

    public Android_Ads getAdsMgr() {
        return this.mAdsMgr;
    }

    protected void initAdsMgr() {
        INTERNAL_initAds();
    }

    public String getLocalPath() {
        return Android_Utils.getActivity().getFilesDir().getPath();
    }

    public String getAssertPath() {
        try {
            ApplicationInfo applicationInfo = Android_Utils.getActivity().getPackageManager().getApplicationInfo(Android_Utils.getActivity().getPackageName(), 0);
            if (applicationInfo == null) {
                return "";
            }
            return applicationInfo.sourceDir;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to locate assets, aborting...");
        }
    }

    public void readDataInAssert(String str) {
        long startOffset;
        long length;
        try {
            ApplicationInfo applicationInfo = Android_Utils.getActivity().getPackageManager().getApplicationInfo(Android_Utils.getActivity().getPackageName(), 0);
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = Android_Utils.getActivity().getAssets().openFd(str);
                startOffset = assetFileDescriptorOpenFd.getStartOffset();
                length = assetFileDescriptorOpenFd.getLength();
            } catch (IOException e) {
                e.printStackTrace();
                startOffset = 0;
                length = 0;
            }
            F2FAndroidJNI.readDataAssert(applicationInfo.sourceDir, str, startOffset, length);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            throw new RuntimeException("Unable to locate assets, aborting...");
        }
    }

    public String getAssetsPath() {
        if (this.sAssetsPath.equals("")) {
            try {
                this.sAssetsPath = Android_Utils.getActivity().getPackageManager().getApplicationInfo(Android_Utils.getActivity().getPackageName(), 0).sourceDir.replace("base.apk", "split_packs.apk");
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                throw new RuntimeException("Unable to locate assets, aborting...");
            }
        }
        return this.sAssetsPath;
    }

    public GLSurfaceView getGLView() {
        return this.glView;
    }

    public void setGlView(GLSurfaceView gLSurfaceView) {
        this.glView = gLSurfaceView;
        if (gLSurfaceView.getParent() != null) {
            ((ViewGroup) gLSurfaceView.getParent()).removeView(gLSurfaceView);
        }
        this.glView.setId(GL_VIEW_ID);
        if (Android_Utils.addToMainView(this.m_app_main_layout, this.glView, 0)) {
            Android_Utils.setActivity(this);
        }
    }

    public RelativeLayout getMainLayout() {
        return this.m_app_main_layout;
    }

    public void setMainLayout(RelativeLayout relativeLayout) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.m_app_main_layout == relativeLayout) {
            return;
        }
        this.m_app_main_layout = relativeLayout;
        if (Android_Utils.USE_POPUP_WINDOW) {
            if (Build.VERSION.SDK_INT == 25 || Build.VERSION.SDK_INT == 24) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            } else {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
            }
            marginLayoutParams.setMargins(0, 0, 0, 0);
            setContentView(this.m_app_main_layout, marginLayoutParams);
        } else {
            setContentView(this.m_app_main_layout);
        }
        if (isAdsValid()) {
            this.mAdsMgr.setLayout(this.m_app_main_layout);
        }
        getAgeMgr().setLayout(this.m_app_main_layout);
    }

    private void initLocalNotification() {
        if (Android_Utils.NO_ADS) {
            Android_Age.setAge(99);
        }
        if (Android_Age.isEnoughAge() && Android_Notification.useNotify().booleanValue() && IsInitActivity()) {
            Android_Notification.getNotifyMgr().setNotifyResourceToSave(this);
            Android_Notification.getNotifyMgr().setAlarm(this);
        }
    }

    private void clearLocalNotification(Context context) {
        if (Android_Notification.useNotify().booleanValue()) {
            ((NotificationManager) getSystemService("notification")).cancelAll();
            Android_Notification.getNotifyMgr().ResetNotify(context);
            Log.d("LocalNotification_Tag", "Clear all notification");
        }
    }

    public void setNotificationParam(String str, int r3) {
        Android_Notification.getNotifyMgr().setAppName(this, str);
        Android_Notification.getNotifyMgr().setNumberNotify(this, r3);
    }

    public void setUseNotification(boolean z) {
        Log.d("LocalNotification_Tag", "setUseNotification: " + z);
        Android_Notification.setUseNotify(Boolean.valueOf(z));
    }

    public void askPermissionNotification() {
        Log.d("LocalNotification_Tag", "askPermissionNotification");
        if (ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            this.requestPermissionLauncherSuccessCallback = new CallableX() { // from class: com.sega.f2fextension.Android_F2F$$ExternalSyntheticLambda5
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    Android_F2F.this.m242x101c18b5();
                }
            };
            this.requestPermissionLauncherFailCallback = new CallableX() { // from class: com.sega.f2fextension.Android_F2F$$ExternalSyntheticLambda6
                @Override // com.sega.f2fextension.utils.CallableX
                public final void call() {
                    Android_F2F.this.m243x76f4d876();
                }
            };
            this.requestPermissionLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
    }

    /* JADX INFO: renamed from: lambda$askPermissionNotification$0$com-sega-f2fextension-Android_F2F, reason: not valid java name */
    /* synthetic */ void m242x101c18b5() {
        setUseNotification(true);
    }

    /* JADX INFO: renamed from: lambda$askPermissionNotification$1$com-sega-f2fextension-Android_F2F, reason: not valid java name */
    /* synthetic */ void m243x76f4d876() {
        setUseNotification(false);
    }

    public String GetAdsID(ADS_ID r1) {
        return "";
    }

    public void stateGDPRCallBack(int r2, int r3) {
        if (getAgeMgr().isCompleteALlState(r2, r3)) {
            getIABMgr().onInit(this, null);
            if (USE_NEW_GG_PLAY_API && Android_Age.isEnoughAge()) {
                getGGPlay().onInit();
            }
            getCSSupport().onInit(this);
        }
    }

    public Android_Age getAgeMgr() {
        Class<?> cls;
        if (this.mAgeMgr == null) {
            if (Android_Utils.USE_AGE_LEGAL == -1) {
                this.mAgeMgr = new Android_Age();
            } else {
                try {
                    if (Android_Utils.USE_AGE_LEGAL == 0) {
                        cls = Class.forName("com.sega.f2fextension.legal.Android_Age_Gate");
                    } else {
                        cls = Android_Utils.USE_AGE_LEGAL == 1 ? Class.forName("com.sega.f2fextension.legal.Android_Age_Legal") : null;
                    }
                    Method method = cls != null ? cls.getMethod("create", null) : null;
                    if (method != null) {
                        this.mAgeMgr = (Android_Age) method.invoke(null, null);
                    }
                } catch (ClassNotFoundException e) {
                    Log.e(TAG, "ERROR : getAgeMgr: ClassNotFoundException:" + e.getMessage());
                } catch (IllegalAccessException e2) {
                    Log.e(TAG, "ERROR : getAgeMgr: IllegalAccessException:" + e2.getMessage());
                } catch (IllegalArgumentException e3) {
                    Log.e(TAG, "ERROR : getAgeMgr: IllegalArgumentException:" + e3.getMessage());
                } catch (NoSuchMethodException e4) {
                    Log.e(TAG, "ERROR : getAgeMgr: NoSuchMethodException:" + e4.getMessage());
                } catch (SecurityException e5) {
                    Log.e(TAG, "ERROR : getAgeMgr: SecurityException:" + e5.getMessage());
                } catch (InvocationTargetException e6) {
                    Log.e(TAG, "ERROR : getAgeMgr: InvocationTargetException:" + e6.getMessage());
                }
            }
            if (this.mAgeMgr == null) {
                this.mAgeMgr = new Android_Age();
            }
        }
        return this.mAgeMgr;
    }

    public void gridXpromoteState(int r2) {
        if (r2 == 1) {
            GLSurfaceView gLView = getGLView();
            if (gLView == null || gLView.getVisibility() != 0) {
                return;
            }
            gLView.setVisibility(4);
            return;
        }
        GLSurfaceView gLView2 = getGLView();
        if (gLView2 == null || gLView2.getVisibility() == 0) {
            return;
        }
        gLView2.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            Android_Utils.setDisplayCutout(getWindow().getDecorView().getRootWindowInsets().getDisplayCutout());
        }
    }

    public Android_Play getGGPlay() {
        if (this.mGGPlay == null) {
            try {
                Class<?> cls = Class.forName("com.sega.f2fextension.google.Android_Play_Google");
                Method method = cls != null ? cls.getMethod("create", null) : null;
                if (method != null) {
                    this.mGGPlay = (Android_Play) method.invoke(null, null);
                }
            } catch (ClassNotFoundException e) {
                Log.e(TAG, "ERROR : getGGPlay: ClassNotFoundException:" + e.getMessage());
            } catch (IllegalAccessException e2) {
                Log.e(TAG, "ERROR : getGGPlay: IllegalAccessException:" + e2.getMessage());
            } catch (IllegalArgumentException e3) {
                Log.e(TAG, "ERROR : getGGPlay: IllegalArgumentException:" + e3.getMessage());
            } catch (NoSuchMethodException e4) {
                Log.e(TAG, "ERROR : getGGPlay: NoSuchMethodException:" + e4.getMessage());
            } catch (SecurityException e5) {
                Log.e(TAG, "ERROR : getGGPlay: SecurityException:" + e5.getMessage());
            } catch (InvocationTargetException e6) {
                Log.e(TAG, "ERROR : getGGPlay: InvocationTargetException:" + e6.getMessage());
            }
            if (this.mGGPlay == null) {
                this.mGGPlay = new Android_Play();
            }
        }
        return this.mGGPlay;
    }

    protected RESULT validGGPlay() {
        if (Android_Utils.NO_GG_SERVICE) {
            return RESULT.S_ERROR;
        }
        if (this.mGGPlay == null) {
            return RESULT.S_NULL_POINTER;
        }
        return RESULT.S_OK;
    }

    public void onHandleGGPLay(int r2, boolean z) {
        getGGPlay().onHandleState(r2, z);
    }

    public boolean isSignedIn() {
        return getGGPlay().isSignedIn();
    }

    public void onGooglePlayConnected(boolean z) {
        if (z) {
            Log.v(TAG, "onSignInSucceeded");
            getIABMgr().connectBillingClient();
        } else {
            Log.v(TAG, "onSignInFailed");
        }
        F2FAndroidJNI.jni_callback_SEGA_State(10);
    }

    protected void onTriggerInAppUpdate(int r3) {
        if (this.mInAppUpdate == null) {
            Log.d(TAG, "current version differ with config, start update");
            this.mInAppUpdate = Android_IAU.create(getMainLayout(), r3);
        }
    }

    protected void onForceTriggerIAU(int r2) {
        Android_IAU android_IAU = this.mInAppUpdate;
        if (android_IAU == null) {
            return;
        }
        android_IAU.onTriggerIAU(r2);
    }

    protected boolean isCSValid() {
        return this.mCSSupport != null;
    }

    public Android_CS getCSSupport() {
        if (this.mCSSupport == null) {
            try {
                Class<?> cls = Class.forName("com.sega.f2fextension.cs.Android_CS_Zendesk");
                Method method = cls != null ? cls.getMethod("create", null) : null;
                if (method != null) {
                    this.mCSSupport = (Android_CS) method.invoke(null, null);
                }
            } catch (ClassNotFoundException e) {
                Log.e(TAG, "ERROR : getCSSupport: ClassNotFoundException:" + e.getMessage());
            } catch (IllegalAccessException e2) {
                Log.e(TAG, "ERROR : getCSSupport: IllegalAccessException:" + e2.getMessage());
            } catch (IllegalArgumentException e3) {
                Log.e(TAG, "ERROR : getCSSupport: IllegalArgumentException:" + e3.getMessage());
            } catch (NoSuchMethodException e4) {
                Log.e(TAG, "ERROR : getCSSupport: NoSuchMethodException:" + e4.getMessage());
            } catch (SecurityException e5) {
                Log.e(TAG, "ERROR : getCSSupport: SecurityException:" + e5.getMessage());
            } catch (InvocationTargetException e6) {
                Log.e(TAG, "ERROR : getCSSupport: InvocationTargetException:" + e6.getMessage());
            }
            if (this.mCSSupport == null) {
                this.mCSSupport = Android_CS.create();
            }
        }
        return this.mCSSupport;
    }

    public boolean checkLocationPermission() {
        return ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") == 0 || ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    /* JADX INFO: renamed from: lambda$new$2$com-sega-f2fextension-Android_F2F, reason: not valid java name */
    /* synthetic */ void m244lambda$new$2$comsegaf2fextensionAndroid_F2F(Map map) {
        if (map.containsValue(true)) {
            CallableX callableX = this.requestPermissionLauncherSuccessCallback;
            if (callableX != null) {
                callableX.call();
                return;
            }
            return;
        }
        CallableX callableX2 = this.requestPermissionLauncherFailCallback;
        if (callableX2 != null) {
            callableX2.call();
        }
    }

    /* JADX INFO: renamed from: lambda$new$3$com-sega-f2fextension-Android_F2F, reason: not valid java name */
    /* synthetic */ void m245lambda$new$3$comsegaf2fextensionAndroid_F2F(Boolean bool) {
        if (bool.booleanValue()) {
            CallableX callableX = this.requestPermissionLauncherSuccessCallback;
            if (callableX != null) {
                callableX.call();
                return;
            }
            return;
        }
        CallableX callableX2 = this.requestPermissionLauncherFailCallback;
        if (callableX2 != null) {
            callableX2.call();
        }
    }

    public void requestLocationPermission(CallableX callableX, CallableX callableX2) {
        this.requestPermissionLauncherSuccessCallback = callableX;
        this.requestPermissionLauncherFailCallback = callableX2;
        this.locationPermissionRequest.launch(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
    }

    public boolean checkBluetoothConnectPermission() {
        return Build.VERSION.SDK_INT < 31 || ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    public void launchActivityForResult(ActivityResultCallback<ActivityResult> activityResultCallback, Intent intent) {
        this.activityResultCallback = activityResultCallback;
        this.activityResultLauncher.launch(intent);
    }

    public void requestEnableBluetooth(ActivityResultCallback<ActivityResult> activityResultCallback) {
        this.activityResultCallback = activityResultCallback;
        this.activityResultLauncher.launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
    }

    public boolean checkBluetoothScanPermission() {
        return Build.VERSION.SDK_INT < 31 || ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN") == 0;
    }

    public void requestBluethoothScanPermission(CallableX callableX, CallableX callableX2) {
        this.requestPermissionLauncherSuccessCallback = callableX;
        this.requestPermissionLauncherFailCallback = callableX2;
        this.singlePermissionRequest.launch("android.permission.BLUETOOTH_SCAN");
    }

    public boolean checkBluetoothAdvertisePermission() {
        return Build.VERSION.SDK_INT < 31 || ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_ADVERTISE") == 0;
    }

    public void requestBluetoothDiscoverable(ActivityResultCallback<ActivityResult> activityResultCallback) {
        this.activityResultCallback = activityResultCallback;
        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_DISCOVERABLE");
        intent.putExtra("android.bluetooth.adapter.extra.DISCOVERABLE_DURATION", 1000);
        this.activityResultLauncher.launch(intent);
    }

    public void startActivityForResult(Intent intent, ActivityResultCallback activityResultCallback) {
        this.activityResultCallback = activityResultCallback;
        this.activityResultLauncher.launch(intent);
    }

    /* JADX INFO: renamed from: lambda$new$4$com-sega-f2fextension-Android_F2F, reason: not valid java name */
    /* synthetic */ void m246lambda$new$4$comsegaf2fextensionAndroid_F2F(Boolean bool) {
        if (bool.booleanValue()) {
            CallableX callableX = this.requestPermissionLauncherSuccessCallback;
            if (callableX != null) {
                callableX.call();
                return;
            }
            return;
        }
        CallableX callableX2 = this.requestPermissionLauncherFailCallback;
        if (callableX2 != null) {
            callableX2.call();
        }
    }

    public void requestBluetoohConnectPermission(CallableX callableX, CallableX callableX2) {
        this.requestPermissionLauncherSuccessCallback = callableX;
        this.requestPermissionLauncherFailCallback = callableX2;
        this.requestPermissionLauncher.launch("android.permission.BLUETOOTH_CONNECT");
    }

    public void requestBluetoothAdvertisePermission(CallableX callableX, CallableX callableX2) {
        this.requestPermissionLauncherSuccessCallback = callableX;
        this.requestPermissionLauncherFailCallback = callableX2;
        this.requestPermissionLauncher.launch("android.permission.BLUETOOTH_ADVERTISE");
    }
}
