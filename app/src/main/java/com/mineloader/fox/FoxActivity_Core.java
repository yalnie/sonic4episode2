package com.mineloader.fox;

import com.sega.sonic4episode2.R;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.text.HtmlCompat;
import androidx.core.view.ViewCompat;
import com.bda.controller.Controller;
import com.bda.controller.ControllerListener;
import com.bda.controller.StateEvent;
import com.greenthrottle.gcs.api.ControllerEvent;
import com.greenthrottle.unifier.ControllerPlayer;
import com.greenthrottle.unifier.GreenThrottleService;
import com.sega.f2fextension.ADS_ID;
import com.sega.f2fextension.Android_Age;
import com.sega.f2fextension.Android_F2F;
import com.sega.f2fextension.Android_GL_Sync;
import com.sega.f2fextension.Android_Utils;
import com.sega.f2fextension.F2FAndroidJNI;
import com.sega.sdk.agent.MogaHack;
import com.sega.sonic4episode2.BuildConfig;
import cz.msebera.android.httpclient.HttpStatus;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import net.gogame.GameWebView;
import net.gogame.GoGameAgeGate;
import net.gogame.GoGameJniAdapter;
import net.gogame.SegaAboutPopup;
import net.gogame.SegaForeverPopUp;
import net.gogame.SegaLegalsPopup;

/* JADX INFO: loaded from: classes.dex */
public class FoxActivity_Core extends Android_F2F implements SensorEventListener, AudioManager.OnAudioFocusChangeListener {
    public static int AjustX = 0;
    public static int AjustY = 0;
    public static boolean DEBUG_GAMEDATAMODE = false;
    public static int DisplayHeight = 0;
    public static int DisplayWidth = 0;
    public static int DrawHeight = 0;
    public static int DrawWidth = 0;
    public static String IS_FIRST_TIME_INSTALL = "IS_FIRST_TIME_INSTALL";
    public static boolean NO_EX_ITEMS = false;
    public static String PackageName = null;
    public static int ScreenHeight = 0;
    public static int ScreenWidth = 0;
    protected static String TAG = "FOXCore";
    public static final int foxState_Download = 1;
    public static final int foxState_Movie = 3;
    public static final int foxState_Normal = 2;
    public static final int foxState_NotStarted = 0;
    public static final int foxState_bluetoothservice = 4;
    public static boolean isInitedFoxActivity;
    private static FoxActivity_Core m_Activity;
    public static int m_foxState;
    public GLSurfaceView glSurfaceView;
    private Sensor mAccelerometer;
    private SensorManager mSensorManager;
    public FrameLayout m_mgView;
    private RelativeLayout m_rootLayout;
    private int m_selfOrientation;
    public MovieHelper.myVideoView myVideoView;
    Controller mController = null;
    private boolean isFirstTimeInstall = true;
    private SegaForeverPopUp foreverPopup = null;
    private SegaAboutPopup segaAboutPopup = null;
    private SegaLegalsPopup segaLegalsPopup = null;
    private GoGameAgeGate ggAgeGate = null;
    private PlayService mPlayService = null;
    private SUB_MENU_STATE current_state = SUB_MENU_STATE.NONE;
    public Display display = null;
    private long m_ResumeTime = 0;
    public boolean m_isHandledBackkey = false;
    public boolean isBackGesture = false;
    int REQUEST_CODE = HttpStatus.SC_SWITCHING_PROTOCOLS;
    String[] permissionArrays = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN"};
    private float my_prevValueAxisX = 0.0f;
    private float my_prevValueAxisY = 0.0f;
    private float my_prevValueAxis_Hat_X = 0.0f;
    private float my_prevValueAxis_Hat_Y = 0.0f;
    boolean isBackGestureHandling = false;
    boolean cheatKeyUp = true;
    FrameLayout.LayoutParams paramsBottom = new FrameLayout.LayoutParams(-2, -2);
    FrameLayout.LayoutParams paramsCenter = new FrameLayout.LayoutParams(-2, -2);

    private enum SUB_MENU_STATE {
        NONE,
        AGE_GATE,
        REMOVE_ADS,
        CONTACT_PAGE,
        LEGALS_PAGE,
        END_OF_SERVICE
    }

    public void FOX_showShutdownPopup() {
    }

    @Override // com.sega.f2fextension.Android_F2F
    public boolean GetAdsTest() {
        return false;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int r2) {
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int r1) {
    }

    public void resetStateMenu() {
        this.current_state = SUB_MENU_STATE.NONE;
        GoGameJniAdapter.setGamePause(false, GoGameJniAdapter.PAUSE_REASON_EXTERNAL_MENU);
    }

    public void setStateMenuAbout() {
        this.current_state = SUB_MENU_STATE.CONTACT_PAGE;
    }

    public static FoxActivity_Core GetInstance() {
        return m_Activity;
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        System.out.println("**** onStart");
        super.onStart();
        bluetoothservice.getInstance().Init(this);
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        System.out.println("**** onCreate");
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        m_Activity = this;
        try {
            Class<?> cls = Class.forName("com.mineloader.fox.OnlineGooglePlayGS");
            Method method = cls != null ? cls.getMethod("create", null) : null;
            if (method != null) {
                this.mPlayService = (PlayService) method.invoke(null, null);
            }
        } catch (ClassNotFoundException e) {
            Log.e(TAG, "ERROR : onCreate Sonic4ep2: ClassNotFoundException:" + e.getMessage());
        } catch (IllegalAccessException e2) {
            Log.e(TAG, "ERROR : onCreate Sonic4ep2: IllegalAccessException:" + e2.getMessage());
        } catch (IllegalArgumentException e3) {
            Log.e(TAG, "ERROR : onCreate Sonic4ep2: IllegalArgumentException:" + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            Log.e(TAG, "ERROR : onCreate Sonic4ep2: NoSuchMethodException:" + e4.getMessage());
        } catch (SecurityException e5) {
            Log.e(TAG, "ERROR : onCreate Sonic4ep2: SecurityException:" + e5.getMessage());
        } catch (InvocationTargetException e6) {
            Log.e(TAG, "ERROR : onCreate Sonic4ep2: InvocationTargetException:" + e6.getMessage());
        }
        if (this.mPlayService == null) {
            this.mPlayService = PlayService.create();
        }
        try {
            PackageName = getPackageName();
            DEBUG_GAMEDATAMODE = getPackageManager().getPackageInfo(PackageName, 0).versionCode <= 318;
            Log.w(TAG, "Model:" + Build.MODEL + " DEVICE:" + Build.DEVICE);
        } catch (Exception e7) {
            Log.w(TAG, e7.getMessage());
        }
        DEBUG_GAMEDATAMODE = false;
        foxJniLib.ResLoc = getFilesDir().getAbsolutePath() + "/";
        foxJniLib.ResLoc = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/obb/" + getPackageName() + "/";
        initActivity();
        Log.d(TAG, "onCreate : data.obb");
        foxJniLib.SetRootPath(this, 255, BuildConfig.USE_INTERNAL_DATA);
        StartFoxActivity();
        setVolumeControlStream(3);
        this.m_selfOrientation = getRequestedOrientation();
        USE_NEW_GG_PLAY_API = true;
        F2FAndroidJNI.setSupportNewGGPlayAPI(USE_NEW_GG_PLAY_API);
        this.paramsBottom.gravity = 81;
        this.paramsCenter.gravity = 19;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r2, String[] strArr, int[] r4) {
        if (strArr.length == 0 && r4.length == 0) {
            hasPermissions(this, this.permissionArrays);
            return;
        }
        super.onRequestPermissionsResult(r2, strArr, r4);
        if (r2 == this.REQUEST_CODE) {
            for (int r3 = 0; r3 < this.permissionArrays.length; r3++) {
            }
        }
    }

    static boolean cpuinfo() {
        if (System.getProperty("os.arch").equals("aarch64")) {
            Log.d(TAG, "aarch64 use OBB version 36");
            return true;
        }
        Log.d(TAG, "use OBB version 22");
        return false;
    }

    public boolean hasPermission(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public void hasPermissions(Context context, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (int r1 = 0; r1 < strArr.length; r1++) {
            if (!hasPermission(context, strArr[r1])) {
                arrayList.add(strArr[r1]);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ActivityCompat.requestPermissions(this, (String[]) arrayList.toArray(new String[arrayList.size()]), this.REQUEST_CODE);
    }

    public void StartFoxActivity() {
        if (isInitedFoxActivity) {
            return;
        }
        StartFOXGame();
        GoGameJniAdapter.JNIInit(this);
        isInitedFoxActivity = true;
    }

    @Override // com.sega.f2fextension.Android_F2F
    public void initActivity() {
        super.initActivity();
        if (this.m_rootLayout == null) {
            RelativeLayout mainLayout = getMainLayout();
            this.m_rootLayout = mainLayout;
            View rootView = mainLayout.getRootView();
            if (rootView != null) {
                rootView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
    }

    public void StartFOXGame() {
        APKFileHelper.getInstance().setContext(this);
        AudioHelper.getInstance().setContext(this);
        bluetoothservice.getInstance().Init(this);
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        this.mSensorManager = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        this.mAccelerometer = defaultSensor;
        this.mSensorManager.registerListener(this, defaultSensor, 1);
        Controller controller = Controller.getInstance(getApplicationContext());
        this.mController = controller;
        MogaHack.init(controller, this);
        this.mController.setListener(new ExampleControllerListener(), null);
        this.display = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        this.display.getRealSize(point);
        int r2 = point.x;
        DisplayWidth = r2;
        ScreenWidth = r2;
        int r0 = point.y;
        DisplayHeight = r0;
        ScreenHeight = r0;
        int r3 = ScreenWidth;
        if (r3 / r0 < 1.7f) {
            DrawWidth = r3;
            DrawHeight = (int) ((r3 * 9.0f) / 16.0f);
        } else if (r3 / r0 > 1.8f) {
            DrawHeight = r0;
            DrawWidth = (int) ((r0 * 16.0f) / 9.0f);
        } else {
            DrawWidth = r3;
            DrawHeight = r0;
        }
        AjustX = (DisplayWidth - DrawWidth) / 2;
        AjustY = (r0 - DrawHeight) / 2;
        GLSurfaceView gLSurfaceView = new GLSurfaceView(this);
        this.glSurfaceView = gLSurfaceView;
        gLSurfaceView.setEGLContextClientVersion(2);
        this.glSurfaceView.setEGLConfigChooser(true);
        this.glSurfaceView.setRenderer(new foxRenderer());
        this.glSurfaceView.setPreserveEGLContextOnPause(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.m_rootLayout.getLayoutParams());
        layoutParams.addRule(13);
        layoutParams.width = DrawWidth;
        layoutParams.height = DrawHeight;
        this.glSurfaceView.setLayoutParams(layoutParams);
        this.glSurfaceView.getHolder().setFixedSize(DrawWidth, DrawHeight);
        SetFixSizeLayout(this.m_rootLayout);
        super.setGlView(this.glSurfaceView);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        MovieHelper.myVideoView myvideoview;
        MovieHelper.myVideoView myvideoview2;
        if (z) {
            AudioHelper.getInstance().SysLockResumed();
            onStopMusic();
            getWindow().getDecorView().setSystemUiVisibility(5894);
            if (m_foxState >= 2) {
                setRequestedOrientation(this.m_selfOrientation);
                try {
                    this.mSensorManager.registerListener(this, this.mAccelerometer, 1);
                } catch (Exception e) {
                    Log.e(TAG, "mSensorManager.registerListener: " + e.getMessage());
                }
                if (m_foxState == 3 && (myvideoview2 = this.myVideoView) != null) {
                    myvideoview2.start();
                }
                GLSurfaceView gLSurfaceView = this.glSurfaceView;
                if (gLSurfaceView != null) {
                    gLSurfaceView.setRenderMode(1);
                }
                foxJniLib.SafeResume();
                return;
            }
            return;
        }
        AudioHelper.getInstance().SysLockPaused();
        if (m_foxState < 2 || SystemClock.elapsedRealtime() - this.m_ResumeTime >= 1000) {
            return;
        }
        if (m_foxState == 3 && (myvideoview = this.myVideoView) != null) {
            myvideoview.pause();
        }
        GLSurfaceView gLSurfaceView2 = this.glSurfaceView;
        if (gLSurfaceView2 != null) {
            gLSurfaceView2.setRenderMode(0);
        }
        foxJniLib.SafePause();
        this.mSensorManager.unregisterListener(this);
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        MovieHelper.myVideoView myvideoview;
        System.out.println("**** onResume");
        super.onResume();
        if (foxJniLib.sFoxJniLib.isRequestPause()) {
            foxJniLib.sFoxJniLib.setRequestPause(false);
            AudioHelper.getInstance().SysLockResumed();
            onStopMusic();
            setRequestedOrientation(this.m_selfOrientation);
            Controller controller = this.mController;
            if (controller != null) {
                controller.onResume();
            }
            this.m_ResumeTime = SystemClock.elapsedRealtime();
            if (hasWindowFocus()) {
                getWindow().setFlags(1024, 1024);
                this.mSensorManager.registerListener(this, this.mAccelerometer, 1);
                GLSurfaceView gLSurfaceView = this.glSurfaceView;
                if (gLSurfaceView != null) {
                    gLSurfaceView.setRenderMode(1);
                }
                int r0 = m_foxState;
                if (r0 >= 2) {
                    if (r0 == 3 && (myvideoview = this.myVideoView) != null) {
                        myvideoview.start();
                    }
                    foxJniLib.SafeResume();
                }
            }
        }
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        MovieHelper.myVideoView myvideoview;
        System.out.println("**** onPause");
        super.onPause();
        if (foxJniLib.sFoxJniLib.isRequestPause()) {
            return;
        }
        if (bluetoothservice.getInstance().getState() == 4) {
            bluetoothservice.getInstance().stop();
        }
        foxJniLib.sFoxJniLib.setRequestPause(true);
        AudioHelper.getInstance().SysLockPaused();
        Controller controller = this.mController;
        if (controller != null) {
            controller.onPause();
        }
        GLSurfaceView gLSurfaceView = this.glSurfaceView;
        if (gLSurfaceView != null) {
            gLSurfaceView.setRenderMode(0);
        }
        int r0 = m_foxState;
        if (r0 >= 2) {
            if (r0 == 3 && (myvideoview = this.myVideoView) != null) {
                myvideoview.pause();
            }
            foxJniLib.SafePause();
        }
        this.m_ResumeTime = SystemClock.elapsedRealtime();
        this.mSensorManager.unregisterListener(this);
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        System.out.println("**** onStop");
        if (bluetoothservice.getInstance().getState() == 4) {
            bluetoothservice.getInstance().stop();
        }
        super.onStop();
        this.mSensorManager.unregisterListener(this);
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        System.out.println("**** onDestroy");
        Controller controller = this.mController;
        if (controller != null) {
            controller.exit();
        }
        super.onDestroy();
        if (m_foxState >= 2) {
            bluetoothservice.getInstance().Destroy();
            this.glSurfaceView.onPause();
            foxJniLib.SafeExit();
        }
        System.exit(0);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        Log.w(TAG, "onLowMemory");
        super.onLowMemory();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m_foxState >= 2) {
            return foxJniLib.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 16) == 0 || motionEvent.getAction() != 2) {
            return false;
        }
        float axisValue = motionEvent.getAxisValue(15);
        float axisValue2 = motionEvent.getAxisValue(16);
        Log.w(TAG, "AXIS_HAT_X: " + axisValue + " AXIS_HAT_Y: " + axisValue2);
        if (axisValue >= 0.5f && this.my_prevValueAxis_Hat_X < 0.5f) {
            foxJniLib.onKeyEvnet(22, 0);
            Log.w(TAG, "onGenericMotionEvent: 1");
        } else if (axisValue < 0.5f && this.my_prevValueAxis_Hat_X >= 0.5f) {
            foxJniLib.onKeyEvnet(22, 1);
            Log.w(TAG, "onGenericMotionEvent: 2");
        }
        if (axisValue <= -0.5f && this.my_prevValueAxis_Hat_X > -0.5f) {
            foxJniLib.onKeyEvnet(21, 0);
            Log.w(TAG, "onGenericMotionEvent: 3");
        } else if (axisValue > -0.5f && this.my_prevValueAxis_Hat_X <= -0.5f) {
            foxJniLib.onKeyEvnet(21, 1);
            Log.w(TAG, "onGenericMotionEvent: 4");
        }
        this.my_prevValueAxis_Hat_X = axisValue;
        if (axisValue2 >= 0.5f && this.my_prevValueAxis_Hat_Y < 0.5f) {
            foxJniLib.onKeyEvnet(20, 0);
            Log.w(TAG, "onGenericMotionEvent: 5");
        } else if (axisValue2 < 0.5f && this.my_prevValueAxis_Hat_Y >= 0.5f) {
            foxJniLib.onKeyEvnet(20, 1);
            Log.w(TAG, "onGenericMotionEvent: 6");
        }
        if (axisValue2 <= -0.5f && this.my_prevValueAxis_Hat_Y > -0.5f) {
            foxJniLib.onKeyEvnet(19, 0);
            Log.w(TAG, "onGenericMotionEvent: 7");
        } else if (axisValue2 > -0.5f && this.my_prevValueAxis_Hat_Y <= -0.5f) {
            foxJniLib.onKeyEvnet(19, 1);
            Log.w(TAG, "onGenericMotionEvent: 8");
        }
        this.my_prevValueAxis_Hat_Y = axisValue2;
        float axisValue3 = motionEvent.getAxisValue(0);
        float axisValue4 = motionEvent.getAxisValue(1);
        Log.w(TAG, "AXIS_X: " + axisValue3 + " AXIS_Y: " + axisValue4);
        if (axisValue3 >= 0.5f && this.my_prevValueAxisX < 0.5f) {
            foxJniLib.onKeyEvnet(22, 0);
            Log.w(TAG, "onGenericMotionEvent: 9");
        } else if (axisValue3 < 0.5f && this.my_prevValueAxisX >= 0.5f) {
            foxJniLib.onKeyEvnet(22, 1);
            Log.w(TAG, "onGenericMotionEvent: 10");
        }
        if (axisValue3 <= -0.5f && this.my_prevValueAxisX > -0.5f) {
            foxJniLib.onKeyEvnet(21, 0);
            Log.w(TAG, "onGenericMotionEvent: 11");
        } else if (axisValue3 > -0.5f && this.my_prevValueAxisX <= -0.5f) {
            foxJniLib.onKeyEvnet(21, 1);
            Log.w(TAG, "onGenericMotionEvent: 12");
        }
        this.my_prevValueAxisX = axisValue3;
        if (axisValue4 >= 0.5f && this.my_prevValueAxisY < 0.5f) {
            foxJniLib.onKeyEvnet(19, 0);
            Log.w(TAG, "onGenericMotionEvent: 13");
            if (this.current_state == SUB_MENU_STATE.CONTACT_PAGE) {
                if (SegaAboutPopup.getPost() == 1) {
                    SegaAboutPopup.setPost(0);
                    SegaAboutPopup.ShowImageButton(23, true);
                    SegaAboutPopup.ShowImageButton(22, false);
                } else {
                    SegaAboutPopup.setPost(1);
                    SegaAboutPopup.ShowImageButton(23, false);
                    SegaAboutPopup.ShowImageButton(22, true);
                }
            }
            if (this.current_state == SUB_MENU_STATE.LEGALS_PAGE) {
                if (SegaLegalsPopup.getPost() == 1) {
                    SegaLegalsPopup.setPost(0);
                    SegaLegalsPopup.ShowImageButton(23, true);
                    SegaLegalsPopup.ShowImageButton(22, false);
                } else {
                    SegaLegalsPopup.setPost(1);
                    SegaLegalsPopup.ShowImageButton(23, false);
                    SegaLegalsPopup.ShowImageButton(22, true);
                }
            }
        } else if (axisValue4 < 0.5f && this.my_prevValueAxisY >= 0.5f) {
            foxJniLib.onKeyEvnet(19, 1);
            Log.w(TAG, "onGenericMotionEvent: 14");
        }
        if (axisValue4 <= -0.5f && this.my_prevValueAxisY > -0.5f) {
            foxJniLib.onKeyEvnet(20, 0);
            Log.w(TAG, "onGenericMotionEvent: 15");
            if (this.current_state == SUB_MENU_STATE.CONTACT_PAGE) {
                if (SegaAboutPopup.getPost() == 1) {
                    SegaAboutPopup.setPost(0);
                    SegaAboutPopup.ShowImageButton(23, true);
                    SegaAboutPopup.ShowImageButton(22, false);
                } else {
                    SegaAboutPopup.setPost(1);
                    SegaAboutPopup.ShowImageButton(23, false);
                    SegaAboutPopup.ShowImageButton(22, true);
                }
            }
            if (this.current_state == SUB_MENU_STATE.LEGALS_PAGE) {
                if (SegaLegalsPopup.getPost() == 1) {
                    SegaLegalsPopup.setPost(0);
                    SegaLegalsPopup.ShowImageButton(23, true);
                    SegaLegalsPopup.ShowImageButton(22, false);
                } else {
                    SegaLegalsPopup.setPost(1);
                    SegaLegalsPopup.ShowImageButton(23, false);
                    SegaLegalsPopup.ShowImageButton(22, true);
                }
            }
        } else if (axisValue4 > -0.5f && this.my_prevValueAxisY <= -0.5f) {
            foxJniLib.onKeyEvnet(20, 1);
            Log.w(TAG, "onGenericMotionEvent: 16");
        }
        this.my_prevValueAxisY = axisValue4;
        return true;
    }

    @Override // com.sega.f2fextension.Android_F2F
    public void onBackGesture() {
        this.isBackGesture = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r6, KeyEvent keyEvent) {
        Log.d(TAG, "onKeyDown: " + r6);
        if (r6 == 4) {
            if (Build.VERSION.SDK_INT > 34) {
                if (!this.isBackGesture) {
                    return false;
                }
                this.isBackGestureHandling = true;
            }
            if (onHandleBackKey()) {
                this.m_isHandledBackkey = true;
                return true;
            }
        }
        if (foxJniLib.isPadCancelButton(r6) && this.current_state != SUB_MENU_STATE.NONE) {
            return true;
        }
        if (this.m_mgView != null) {
            return foxJniLib.isPadCancelButton(r6) || foxJniLib.isPadConfirmButton(r6);
        }
        boolean zOnKeyEvnet = (m_foxState == 2 && r6 == 4) ? true : foxJniLib.onKeyEvnet(r6, keyEvent.getAction());
        return !zOnKeyEvnet ? super.onKeyDown(r6, keyEvent) : zOnKeyEvnet;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r5, KeyEvent keyEvent) {
        Log.d(TAG, "onKeyUp: " + r5);
        boolean z = true;
        if (r5 == 4) {
            if (Build.VERSION.SDK_INT > 34) {
                if (!this.isBackGesture || !this.isBackGestureHandling) {
                    return false;
                }
                this.isBackGestureHandling = false;
            }
            if (this.m_isHandledBackkey) {
                this.m_isHandledBackkey = false;
                return true;
            }
        }
        if (foxJniLib.isPadCancelButton(r5) && this.current_state != SUB_MENU_STATE.NONE) {
            if (this.current_state != SUB_MENU_STATE.AGE_GATE) {
                if (this.current_state == SUB_MENU_STATE.REMOVE_ADS) {
                    SegaForeverPopUp.OnBackKeyPressed();
                } else if (this.current_state == SUB_MENU_STATE.CONTACT_PAGE) {
                    this.segaAboutPopup.OnBackKeyPressed();
                } else if (this.current_state == SUB_MENU_STATE.LEGALS_PAGE) {
                    this.segaLegalsPopup.OnBackKeyPressed();
                }
            }
            return true;
        }
        if (this.m_mgView != null) {
            if (foxJniLib.isPadCancelButton(r5)) {
                this.m_mgView.removeAllViews();
                this.m_rootLayout.removeView(this.m_mgView);
                foxJniLib.PlaySE("Cancel");
                this.m_mgView = null;
            }
            return foxJniLib.isPadCancelButton(r5) || foxJniLib.isPadConfirmButton(r5);
        }
        boolean zOnKeyEvnet = foxJniLib.onKeyEvnet(r5, keyEvent.getAction());
        if (m_foxState != 2 || !foxJniLib.isPadCancelButton(r5)) {
            z = zOnKeyEvnet;
        } else if (foxJniLib.IsExitBlock() == 0) {
            runOnUiThread(new AnonymousClass1());
        }
        return !z ? super.onKeyUp(r5, keyEvent) : z;
    }

    /* JADX INFO: renamed from: com.mineloader.fox.FoxActivity_Core$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(FoxActivity_Core.this);
            builder.setMessage(FoxActivity_Core.this.getString(R.string.text_quit_game)).setCancelable(false).setPositiveButton(FoxActivity_Core.this.getString(R.string.text_button_yes), new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.FoxActivity_Core.1.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r2) {
                    FoxActivity_Core.m_Activity.finish();
                }
            }).setNegativeButton(FoxActivity_Core.this.getString(R.string.text_button_no), new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.FoxActivity_Core.1.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r2) {
                    dialogInterface.cancel();
                }
            }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.mineloader.fox.FoxActivity_Core.1.1
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int r4, KeyEvent keyEvent) {
                    if (keyEvent.getAction() != 1) {
                        return foxJniLib.isPadConfirmButton(r4) || foxJniLib.isPadCancelButton(r4);
                    }
                    if (foxJniLib.isPadConfirmButton(r4)) {
                        if (!((AlertDialog) dialogInterface).getButton(-2).isFocused()) {
                            FoxActivity_Core.m_Activity.finish();
                        } else {
                            dialogInterface.cancel();
                        }
                        return true;
                    }
                    if (!foxJniLib.isPadCancelButton(r4)) {
                        return false;
                    }
                    dialogInterface.cancel();
                    return true;
                }
            });
            final AlertDialog alertDialogCreate = builder.create();
            if (Build.VERSION.SDK_INT >= 33) {
                alertDialogCreate.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, new OnBackInvokedCallback() { // from class: com.mineloader.fox.FoxActivity_Core$1$$ExternalSyntheticLambda2
                    @Override // android.window.OnBackInvokedCallback
                    public final void onBackInvoked() {
                        FoxActivity_Core.AnonymousClass1.lambda$run$0(alertDialogCreate);
                    }
                });
            }
            alertDialogCreate.show();
        }

        static /* synthetic */ void lambda$run$0(Dialog dialog) {
            Log.d("SSEGA", "AlerDialog Android T OnBackInvoke");
            dialog.cancel();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        foxJniLib.SetSensorData(this.display.getRotation(), sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2]);
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        MovieHelper.myVideoView myvideoview;
        Log.w(TAG, "onConfigurationChanged: " + configuration.toString());
        if (configuration.orientation != 2) {
            if (m_foxState == 3 && (myvideoview = this.myVideoView) != null) {
                myvideoview.pause();
            }
            GLSurfaceView gLSurfaceView = this.glSurfaceView;
            if (gLSurfaceView != null) {
                gLSurfaceView.setRenderMode(0);
            }
            foxJniLib.SafePause();
            this.mSensorManager.unregisterListener(this);
            this.m_rootLayout.setVisibility(4);
        } else {
            this.m_rootLayout.setVisibility(0);
        }
        super.onConfigurationChanged(configuration);
    }

    public void requestMovie(String str) {
        m_foxState = 3;
        m_Activity.runOnUiThread(new AnonymousClass2(str));
    }

    /* JADX INFO: renamed from: com.mineloader.fox.FoxActivity_Core$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ String val$finalMvName;

        AnonymousClass2(String str) {
            this.val$finalMvName = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FoxActivity_Core.this.myVideoView != null && FoxActivity_Core.this.m_rootLayout.indexOfChild(FoxActivity_Core.this.myVideoView) >= 0) {
                FoxActivity_Core.this.m_rootLayout.removeView(FoxActivity_Core.this.myVideoView);
            }
            FoxActivity_Core.this.myVideoView = MovieHelper.CreatemyVideoView(FoxActivity_Core.m_Activity);
            FoxActivity_Core.this.myVideoView.setVideoSource(this.val$finalMvName);
            FoxActivity_Core.m_foxState = 3;
            FoxActivity_Core.this.m_rootLayout.addView(FoxActivity_Core.this.myVideoView);
            FoxActivity_Core.this.glSurfaceView.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(FoxActivity_Core.this.m_rootLayout.getLayoutParams());
            layoutParams.addRule(13);
            layoutParams.width = FoxActivity_Core.ScreenWidth;
            layoutParams.height = FoxActivity_Core.ScreenHeight;
            FoxActivity_Core.this.myVideoView.setLayoutParams(layoutParams);
            FoxActivity_Core.this.myVideoView.start();
            FoxActivity_Core.this.myVideoView.setMovieEndListener(new MovieHelper.OnMovieEndListener() { // from class: com.mineloader.fox.FoxActivity_Core.2.1
                @Override // com.mineloader.fox.MovieHelper.OnMovieEndListener
                public void onMovieEnd(int r2) {
                    FoxActivity_Core.m_Activity.runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.2.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            FoxActivity_Core.m_foxState = 2;
                            FoxActivity_Core.this.myVideoView.setVisibility(8);
                            FoxActivity_Core.this.glSurfaceView.setVisibility(0);
                        }
                    });
                }
            });
        }
    }

    @Override // com.sega.f2fextension.Android_F2F, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int r2, int r3, Intent intent) {
        super.onActivityResult(r2, r3, intent);
        if (r2 == 1001) {
            return;
        }
        PlayService playService = this.mPlayService;
        if (playService != null) {
            playService.onActivityResult(r2, r3, intent);
        }
        Log.e(TAG, "Unknown ActivityResult" + r2);
    }

    class ExampleControllerListener implements ControllerListener {
        @Override // com.bda.controller.ControllerListener
        public void onMotionEvent(com.bda.controller.MotionEvent motionEvent) {
        }

        ExampleControllerListener() {
        }

        @Override // com.bda.controller.ControllerListener
        public void onKeyEvent(com.bda.controller.KeyEvent keyEvent) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 99) {
                keyCode = 99;
            } else if (keyCode == 100) {
                keyCode = 100;
            } else if (keyCode == 109) {
                keyCode = 96;
            }
            foxJniLib.onKeyEvnet(keyCode, keyEvent.getAction());
            if (FoxActivity_Core.this.m_rootLayout.getKeepScreenOn()) {
                return;
            }
            FoxActivity_Core.this.m_rootLayout.setKeepScreenOn(true);
            Log.i(FoxActivity_Core.TAG, "onKeyEvent setKeepScreenOn");
        }

        @Override // com.bda.controller.ControllerListener
        public void onStateEvent(StateEvent stateEvent) {
            if (stateEvent.getState() != 1) {
                return;
            }
            final boolean z = stateEvent.getAction() == 1;
            FoxActivity_Core.this.runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.ExampleControllerListener.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.i(FoxActivity_Core.TAG, "onStateEvent setKeepScreenOn : " + z);
                    FoxActivity_Core.this.m_rootLayout.setKeepScreenOn(z);
                }
            });
        }
    }

    public class JavaTestGTS extends GreenThrottleService {
        private int[] RemapCode;
        public boolean bConntect = false;
        private GTSHandler m_handler;

        @Override // com.greenthrottle.unifier.GreenThrottleService
        protected void AnalogEvent(ControllerPlayer controllerPlayer, ControllerEvent.CommonCodes commonCodes, float f, float f2) {
        }

        @Override // com.greenthrottle.unifier.GreenThrottleService
        protected void ServiceStatus(boolean z) {
        }

        class GTSHandler extends Handler {
            public static final int HANDLER_ANALOG = 1;
            public static final int HANDLER_BUTTON = 0;
            public static final int HANDLER_CONTROLLER = 2;
            public static final int HANDLER_SERVICE = 3;

            GTSHandler() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int r0 = message.what;
                if (r0 != 0) {
                    if (r0 != 2) {
                        return;
                    }
                    FoxActivity_Core.this.m_rootLayout.setKeepScreenOn(message.arg1 > 0);
                } else {
                    if (!FoxActivity_Core.this.m_rootLayout.getKeepScreenOn()) {
                        FoxActivity_Core.this.m_rootLayout.setKeepScreenOn(true);
                        Log.i(FoxActivity_Core.TAG, "onKeyEvent setKeepScreenOn");
                    }
                    foxJniLib.onKeyEvnet(message.arg1, message.arg2);
                }
            }
        }

        public JavaTestGTS() {
            this.m_handler = null;
            this.m_handler = new GTSHandler();
            int[] r3 = new int[ControllerEvent.CommonCodes.__LAST__.v()];
            this.RemapCode = r3;
            r3[ControllerEvent.CommonCodes.A_BUTTON.v()] = 96;
            this.RemapCode[ControllerEvent.CommonCodes.B_BUTTON.v()] = 97;
            this.RemapCode[ControllerEvent.CommonCodes.X_BUTTON.v()] = 99;
            this.RemapCode[ControllerEvent.CommonCodes.Y_BUTTON.v()] = 100;
            this.RemapCode[ControllerEvent.CommonCodes.START_BUTTON.v()] = 108;
            this.RemapCode[ControllerEvent.CommonCodes.BACK_BUTTON.v()] = 109;
            this.RemapCode[ControllerEvent.CommonCodes.L1_BUTTON.v()] = 102;
            this.RemapCode[ControllerEvent.CommonCodes.L2_BUTTON.v()] = 104;
            this.RemapCode[ControllerEvent.CommonCodes.R1_BUTTON.v()] = 103;
            this.RemapCode[ControllerEvent.CommonCodes.R2_BUTTON.v()] = 105;
            this.RemapCode[ControllerEvent.CommonCodes.DPAD_UP.v()] = 19;
            this.RemapCode[ControllerEvent.CommonCodes.DPAD_RIGHT.v()] = 22;
            this.RemapCode[ControllerEvent.CommonCodes.DPAD_DOWN.v()] = 20;
            this.RemapCode[ControllerEvent.CommonCodes.DPAD_LEFT.v()] = 21;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        @Override // com.greenthrottle.unifier.GreenThrottleService
        protected void ButtonAction(ControllerPlayer controllerPlayer, ControllerEvent.CommonCodes commonCodes, boolean z) {
            int r4;
            if (commonCodes.v() >= 0) {
                int r5 = commonCodes.v();
                int[] r1 = this.RemapCode;
                if (r5 < r1.length) {
                    r4 = r1[commonCodes.v()];
                } else {
                    r4 = 0;
                }
            } else {
                r4 = 0;
            }
            if (r4 > 0) {
                Message messageObtainMessage = this.m_handler.obtainMessage(0);
                messageObtainMessage.arg1 = r4;
                messageObtainMessage.arg2 = !z ? 1 : 0;
                this.m_handler.sendMessage(messageObtainMessage);
            }
        }

        @Override // com.greenthrottle.unifier.GreenThrottleService
        protected void ControllerAction(ControllerPlayer controllerPlayer, boolean z) {
            if (z) {
                this.bConntect = true;
            } else {
                this.bConntect = this.m_boundPlayerControllers.size() > 0;
            }
            Message messageObtainMessage = this.m_handler.obtainMessage(2);
            messageObtainMessage.arg1 = this.bConntect ? 1 : 0;
            this.m_handler.sendMessage(messageObtainMessage);
        }
    }

    class foxRenderer implements GLSurfaceView.Renderer {
        foxRenderer() {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            if (FoxActivity_Core.m_foxState < 2) {
                foxJniLib.SafeInit(FoxActivity_Core.m_Activity);
                foxJniLib.DrawEGLCreated();
                foxJniLib.SetGameDrawInited();
                FoxActivity_Core.m_foxState = 2;
                return;
            }
            Log.w(FoxActivity_Core.TAG, "onSurfaceCreated");
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int r4, int r5) {
            Log.w(FoxActivity_Core.TAG, "onSurfaceChanged width=" + r4 + " - height= " + r5);
            F2FAndroidJNI.setGLScreenSize(r4, r5);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            if (FoxActivity_Core.m_foxState >= 2) {
                foxJniLib.DrawFrame(foxJniLib.continueFlag);
            }
            Android_GL_Sync.sync(60);
        }
    }

    public void setOrientation(int r1) {
        setRequestedOrientation(r1);
    }

    /* JADX INFO: renamed from: com.mineloader.fox.FoxActivity_Core$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(FoxActivity_Core.m_Activity);
            builder.setMessage(FoxActivity_Core.this.getString(R.string.text_load_saved_game)).setCancelable(false).setPositiveButton(FoxActivity_Core.this.getString(R.string.text_button_yes), new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.FoxActivity_Core.3.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r3) {
                    synchronized (foxJniLib.sFoxJniLib) {
                        foxJniLib.continueFlag = 1;
                        foxJniLib.sFoxJniLib.onSyncNotifyAll();
                        dialogInterface.cancel();
                    }
                }
            }).setNegativeButton(FoxActivity_Core.this.getString(R.string.text_button_no), new DialogInterface.OnClickListener() { // from class: com.mineloader.fox.FoxActivity_Core.3.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r3) {
                    synchronized (foxJniLib.sFoxJniLib) {
                        foxJniLib.continueFlag = 2;
                        foxJniLib.sFoxJniLib.onSyncNotifyAll();
                        dialogInterface.cancel();
                    }
                }
            }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.mineloader.fox.FoxActivity_Core.3.1
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int r4, KeyEvent keyEvent) {
                    if (keyEvent.getAction() != 1) {
                        return foxJniLib.isPadConfirmButton(r4) || foxJniLib.isPadCancelButton(r4);
                    }
                    if (foxJniLib.isPadConfirmButton(r4)) {
                        if (((AlertDialog) dialogInterface).getButton(-2).isFocused()) {
                            synchronized (foxJniLib.sFoxJniLib) {
                                foxJniLib.continueFlag = 2;
                                foxJniLib.sFoxJniLib.onSyncNotifyAll();
                                dialogInterface.cancel();
                            }
                        } else {
                            synchronized (foxJniLib.sFoxJniLib) {
                                foxJniLib.continueFlag = 1;
                                foxJniLib.sFoxJniLib.onSyncNotifyAll();
                                dialogInterface.cancel();
                            }
                        }
                        return true;
                    }
                    if (!foxJniLib.isPadCancelButton(r4)) {
                        return false;
                    }
                    synchronized (foxJniLib.sFoxJniLib) {
                        foxJniLib.continueFlag = 1;
                        foxJniLib.sFoxJniLib.onSyncNotifyAll();
                        dialogInterface.cancel();
                    }
                    return true;
                }
            });
            final AlertDialog alertDialogCreate = builder.create();
            if (Build.VERSION.SDK_INT >= 33) {
                alertDialogCreate.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, new OnBackInvokedCallback() { // from class: com.mineloader.fox.FoxActivity_Core$3$$ExternalSyntheticLambda0
                    @Override // android.window.OnBackInvokedCallback
                    public final void onBackInvoked() {
                        FoxActivity_Core.AnonymousClass3.lambda$run$0(alertDialogCreate);
                    }
                });
            }
            alertDialogCreate.show();
        }

        static /* synthetic */ void lambda$run$0(Dialog dialog) {
            Log.d("SSEGA", "AlerDialog Android T OnBackInvoke");
            synchronized (foxJniLib.sFoxJniLib) {
                foxJniLib.continueFlag = 1;
                foxJniLib.sFoxJniLib.onSyncNotifyAll();
                dialog.cancel();
            }
        }
    }

    public void openContinueMsg() {
        m_Activity.runOnUiThread(new AnonymousClass3());
    }

    public static boolean isTablet() {
        return Android_Utils.isTablet();
    }

    public void FOX_visibleItem(int r3, int r4) {
        if (r3 == 5 || !NO_EX_ITEMS) {
            if (r3 == 0) {
                GoGameJniAdapter.JNIShowRemoveAdsButton_Overlay(r4);
                return;
            }
            if (r3 == 1) {
                GoGameJniAdapter.JNIShowSettingButtonOverlay(r4);
                return;
            }
            if (r3 == 3) {
                GoGameJniAdapter.JNIShowAboutButton_Overlay(r4);
                return;
            }
            if (r3 != 4) {
                if (r3 == 5) {
                    GoGameJniAdapter.JNIShowAboutButtonOverlay(r4);
                }
            } else if (Android_Age.isEnoughAge()) {
                GoGameJniAdapter.JNIShowLdbAchBtn(r4);
            } else {
                GoGameJniAdapter.JNIShowLdbAchBtn(0);
            }
        }
    }

    public boolean FOX_isVisibleItem(int r2) {
        if (r2 == 5 || !NO_EX_ITEMS) {
            return GoGameJniAdapter.JNIIsItemVisible(r2);
        }
        return false;
    }

    public void FOX_VisbleBackground(boolean z) {
        GoGameJniAdapter.VisibleBG_About(z);
    }

    public void FOX_LOG(String str) {
        Log.v(TAG, str);
    }

    public void updateContinueFlag(int r1) {
        foxJniLib.continueFlag = r1;
    }

    public void FOX_showAgeGate() {
        if (NO_EX_ITEMS) {
            return;
        }
        if (GoGameAgeGate.USE_AS_OBJECT) {
            runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.4
                @Override // java.lang.Runnable
                public void run() {
                    FoxActivity_Core.this.current_state = SUB_MENU_STATE.AGE_GATE;
                    if (FoxActivity_Core.this.ggAgeGate == null) {
                        FoxActivity_Core.this.ggAgeGate = new GoGameAgeGate();
                    }
                    FoxActivity_Core.this.ggAgeGate.onShow();
                    GoGameJniAdapter.setGamePause(true, GoGameJniAdapter.PAUSE_REASON_EXTERNAL_MENU);
                }
            });
        } else {
            Android_Utils.getActivity().startActivity(new Intent(Android_Utils.getActivity(), (Class<?>) GoGameAgeGate.class));
        }
    }

    public void FOX_showInterstBaseAds() {
        F2FAndroidJNI.isUserWithdrawConsent();
    }

    public void FOX_showRemoveAdsMenu() {
        if (NO_EX_ITEMS) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.5
            @Override // java.lang.Runnable
            public void run() {
                FoxActivity_Core.this.current_state = SUB_MENU_STATE.REMOVE_ADS;
                if (FoxActivity_Core.this.foreverPopup == null) {
                    FoxActivity_Core.this.foreverPopup = new SegaForeverPopUp(FoxActivity_Core.m_Activity);
                }
                FoxActivity_Core.this.foreverPopup.initializeUI();
                GoGameJniAdapter.setGamePause(true, GoGameJniAdapter.PAUSE_REASON_EXTERNAL_MENU);
            }
        });
    }

    public void FOX_ShowAboutPopup() {
        if (NO_EX_ITEMS) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.7
            @Override // java.lang.Runnable
            public void run() {
                FoxActivity_Core.this.current_state = SUB_MENU_STATE.CONTACT_PAGE;
                Log.v(FoxActivity_Core.TAG, "[NXT] ShowAboutPopup");
                if (FoxActivity_Core.this.segaAboutPopup == null) {
                    FoxActivity_Core.this.segaAboutPopup = new SegaAboutPopup(FoxActivity_Core.m_Activity);
                }
                FoxActivity_Core.this.segaAboutPopup.initializeUI();
            }
        });
    }

    public void FOX_ShowLegalsPopup() {
        if (NO_EX_ITEMS) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.8
            @Override // java.lang.Runnable
            public void run() {
                FoxActivity_Core.this.current_state = SUB_MENU_STATE.LEGALS_PAGE;
                Log.v(FoxActivity_Core.TAG, "[NXT] ShowLegalsPopup");
                if (FoxActivity_Core.this.segaLegalsPopup == null) {
                    FoxActivity_Core.this.segaLegalsPopup = new SegaLegalsPopup(FoxActivity_Core.m_Activity);
                }
                FoxActivity_Core.this.segaLegalsPopup.initializeUI();
            }
        });
    }

    public void ShowWebView(int r4) {
        Intent intent = new Intent(m_Activity, (Class<?>) GameWebView.class);
        intent.putExtra("IDURL", r4);
        m_Activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initPlayService() {
        PlayService playService;
        if (Android_Utils.NO_GG_SERVICE || (playService = this.mPlayService) == null) {
            return;
        }
        playService.init(this);
    }

    public void FOX_ShowGGPlayServicePopUp(int r2) {
        PlayService playService = this.mPlayService;
        if (playService != null) {
            playService.showPopUpPlayService(r2);
        }
    }

    public void submitAchievement(int r2, int r3) {
        PlayService playService = this.mPlayService;
        if (playService != null) {
            playService.submitAchievement(r2, r3);
        }
    }

    public void submitLeaderboard(int r2, int r3) {
        PlayService playService = this.mPlayService;
        if (playService != null) {
            playService.submitLeaderboard(r2, r3);
        }
    }

    public String FOX_GetSegaWebsite(int r1) {
        return GoGameJniAdapter.GetSegaWebsite(r1);
    }

    public String GET_STR(int r1) {
        return F2FAndroidJNI.GETSTR(r1);
    }

    /* JADX INFO: renamed from: com.mineloader.fox.FoxActivity_Core$10, reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$sega$f2fextension$ADS_ID;

        static {
            int[] r0 = new int[ADS_ID.values().length];
            $SwitchMap$com$sega$f2fextension$ADS_ID = r0;
            try {
                r0[ADS_ID.ID_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_PRESTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_RESUME_INTERSTITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_XPROMOTE_INTERSTITIAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_PRESTITIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_RESUME_INTERSTITIAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_XPROMOTE_INTERSTITIAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_PRESTITIAL_COPPA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_RESUME_INTERSTITIAL_COPPA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_XPROMOTE_INTERSTITIAL_COPPA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_PRESTITIAL_COPPA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_RESUME_INTERSTITIAL_COPPA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_XPROMOTE_INTERSTITIAL_COPPA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_BANNER_300x250.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_BANNER_300x250_COPPA.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_BANNER_320x50.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_PHONE_BANNER_320x50_COPPA.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_BANNER_300x250.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_BANNER_300x250_COPPA.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_BANNER_320x50.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_MOPUB_TABLET_BANNER_320x50_COPPA.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_APPSFYLER_DEV_KEY.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_APPCENTER_SECRET.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_APP.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IAP_REMOVEADS_IDENTIFIER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_COPPA.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_COPPA.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_BANNER_300x250.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_BANNER_300x250.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_BANNER_320x50.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_BANNER_320x50.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_BANNER_300x250_COPPA.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_BANNER_320x50_COPPA.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_BANNER_300x250_COPPA.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_BANNER_320x50_COPPA.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_PRESTITIAL.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_INTERSTITIAL.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_RESUME_INTERSTITIAL.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_PRESTITIAL_COPPA.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_INTERSTITIAL_COPPA.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_RESUME_INTERSTITIAL_COPPA.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_PRESTITIAL.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_INTERSTITIAL.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_RESUME_INTERSTITIAL.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_PRESTITIAL_COPPA.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_INTERSTITIAL_COPPA.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_RESUME_INTERSTITIAL_COPPA.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_REWARD_VIDEO.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_PHONE_REWARD_VIDEO_COPPA.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_REWARD_VIDEO.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_UNITY_ADS_TABLET_REWARD_VIDEO_COPPA.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_COPPA.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_COPPA.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_REWARD_VIDEO.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_REWARD_VIDEO.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_REWARD_VIDEO_COPPA.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_REWARD_VIDEO_COPPA.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_BANNER_320x50.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_BANNER_300x250.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_BANNER_POPJAM_NONCOPPA.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_BANNER_320x50.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_BANNER_300x250.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_BANNER_POPJAM_NONCOPPA.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_BANNER_320x50_COPPA.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_BANNER_300x250_COPPA.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_BANNER_POPJAM.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_BANNER_320x50_COPPA.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_BANNER_300x250_COPPA.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_BANNER_POPJAM.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_PRESTITIAL.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_INTERSTITIAL.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_RESUME_INTERSTITIAL.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_PRESTITIAL.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_INTERSTITIAL.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_RESUME_INTERSTITIAL.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_PRESTITIAL_COPPA.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_INTERSTITIAL_COPPA.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_PHONE_RESUME_INTERSTITIAL_COPPA.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_PRESTITIAL_COPPA.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_INTERSTITIAL_COPPA.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_IS_ADS_TABLET_RESUME_INTERSTITIAL_COPPA.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                $SwitchMap$com$sega$f2fextension$ADS_ID[ADS_ID.ID_COUNT.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
        }
    }

    @Override // com.sega.f2fextension.Android_F2F
    public String GetAdsID(ADS_ID r2) {
        switch (AnonymousClass10.$SwitchMap$com$sega$f2fextension$ADS_ID[r2.ordinal()]) {
            case 2:
            case 3:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_PRESTITIAL_ID);
            case 4:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_XPROMOTION_ID);
            case 5:
            case 6:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_PRESTITIAL_ID);
            case 7:
                return GetAdsID(ADS_ID.ID_MOPUB_PHONE_XPROMOTE_INTERSTITIAL);
            case 8:
            case 9:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_PRESTITIAL_COPPA_ID);
            case 10:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_XPROMOTION_COPPA_ID);
            case 11:
            case 12:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_PRESTITIAL_COPPA_ID);
            case 13:
                return GetAdsID(ADS_ID.ID_MOPUB_PHONE_XPROMOTE_INTERSTITIAL_COPPA);
            case 14:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_BANNER_ID);
            case 15:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_BANNER_COPPA_ID);
            case 16:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_BANNER_320x50_ID);
            case 17:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_BANNER_320x50_COPPA_ID);
            case 18:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_BANNER_ID);
            case 19:
                return getResources().getString(com.sega.sonic4episode2.R.string.MOPUB_BANNER_COPPA_ID);
            case 20:
                return GetAdsID(ADS_ID.ID_MOPUB_PHONE_BANNER_320x50);
            case 21:
                return GetAdsID(ADS_ID.ID_MOPUB_PHONE_BANNER_320x50_COPPA);
            case 22:
                return getResources().getString(com.sega.sonic4episode2.R.string.APPSFLYER_DEV_KEY);
            case 23:
                return "95bb97ba-a1b3-482c-a4e0-cf9a15480cbd";
            case 24:
                return "347411942";
            case 25:
                return getResources().getString(com.sega.sonic4episode2.R.string.PRODUCT_ID);
            case 26:
            case 27:
                return "1800306";
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                return "1802349";
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                return "banner";
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                return "video";
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case 52:
            case 53:
                return "rewardedVideo";
            case 54:
            case 55:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_INTERS_NON_COPPA);
            case 56:
            case 57:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_INTERS_COPPA);
            case 58:
            case 59:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_REWARD_NON_COPPA);
            case 60:
            case 61 /* 61 */:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_REWARD_COPPA);
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_BANNER_NON_COPPA);
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_BANNER_COPPA);
            case 74:
            case 75:
            case Base64.mimeLineLength /* 76 */:
            case 77:
            case 78:
            case 79:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_INTERS_NON_COPPA);
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case WallPaper.wpImgSize /* 85 */:
                return getResources().getString(com.sega.sonic4episode2.R.string.IS_INTERS_COPPA);
            default:
                return "";
        }
    }

    @Override // com.sega.f2fextension.Android_F2F
    public int GetBannerLayout(int r2) {
        if (r2 == 0) {
            return com.sega.sonic4episode2.R.layout.banner_ad_pause_menu_300x250;
        }
        if (r2 == 2) {
            return com.sega.sonic4episode2.R.layout.banner_ad_main_menu_320x50;
        }
        if (r2 == 3) {
            return com.sega.sonic4episode2.R.layout.banner_bottom_left;
        }
        if (r2 == 4) {
            return com.sega.sonic4episode2.R.layout.banner_ad_main_menu_320x50;
        }
        return com.sega.sonic4episode2.R.layout.banner_ad_main_menu_320x50;
    }

    @Override // com.sega.f2fextension.Android_F2F
    public ViewGroup.LayoutParams GetBannerLayoutParams(int r1) {
        if (r1 == 0) {
            return this.paramsCenter;
        }
        return this.paramsBottom;
    }

    @Override // com.sega.f2fextension.Android_F2F
    public int GetOuterViewBannerLayout(int r1) {
        return com.sega.sonic4episode2.R.id.banner_outer_view;
    }

    @Override // com.sega.f2fextension.Android_F2F
    public void SetFixSizeLayout(ViewGroup viewGroup) {
        viewGroup.getLayoutParams().width = DrawWidth;
        viewGroup.getLayoutParams().height = DrawHeight;
        viewGroup.setTranslationX(AjustX);
        viewGroup.setTranslationY(AjustY);
        viewGroup.requestLayout();
    }

    @Override // com.sega.f2fextension.Android_F2F
    public boolean isSignedIn() {
        return super.isSignedIn();
    }

    @Override // com.sega.f2fextension.Android_F2F
    public void onHandleGGPLay(int r1, boolean z) {
        super.onHandleGGPLay(r1, z);
    }

    @Override // com.sega.f2fextension.Android_F2F
    public void onGooglePlayConnected(boolean z) {
        super.onGooglePlayConnected(z);
        if (z) {
            Log.d(TAG, "Sign in gg play succeed");
            GoGameJniAdapter.SetGGServiceEnable(true);
        } else {
            Log.d(TAG, "Sign in gg play failed");
            GoGameJniAdapter.SetGGServiceEnable(false);
        }
    }

    @Override // com.sega.f2fextension.Android_F2F
    public void stateGDPRCallBack(int r2, int r3) {
        super.stateGDPRCallBack(r2, r3);
        if (getAgeMgr().isCompleteALlState(r2, r3)) {
            if (Android_Age.isEnoughAge()) {
                runOnUiThread(new Runnable() { // from class: com.mineloader.fox.FoxActivity_Core.9
                    @Override // java.lang.Runnable
                    public void run() {
                        FoxActivity_Core.this.initPlayService();
                    }
                });
            } else {
                GoGameJniAdapter.SetGGServiceEnable(false);
            }
        }
    }

    void onStopMusic() {
        ((AudioManager) getSystemService("audio")).requestAudioFocus(this, 3, 1);
    }
}
