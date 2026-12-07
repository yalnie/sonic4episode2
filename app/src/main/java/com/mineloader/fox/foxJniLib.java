package com.mineloader.fox;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.google.android.vending.expansion.downloader.impl.DownloaderService;
import com.sega.f2fextension.Android_Utils;
import com.sega.f2fextension.F2FAndroidJNI;
import java.util.Objects;
import java.io.File;
import java.util.Iterator;
import java.util.Locale;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class foxJniLib {
    public static final int KEYCODE_BUTTON_L1_SHIFT = 8;
    public static final int KEYCODE_BUTTON_L2_SHIFT = 9;
    public static final int KEYCODE_BUTTON_L3_SHIFT = 10;
    public static final int KEYCODE_BUTTON_R1_SHIFT = 11;
    public static final int KEYCODE_BUTTON_R2_SHIFT = 12;
    public static final int KEYCODE_BUTTON_R3_SHIFT = 13;
    public static final int KEY_L_DOWN_SHIFT = 1;
    public static final int KEY_L_LEFT_SHIFT = 2;
    public static final int KEY_L_RIGHT_SHIFT = 3;
    public static final int KEY_L_UP_SHIFT = 0;
    public static final int KEY_R_DOWN_SHIFT = 5;
    public static final int KEY_R_LEFT_SHIFT = 6;
    public static final int KEY_R_RIGHT_SHIFT = 7;
    public static final int KEY_R_UP_SHIFT = 4;
    public static final int KEY_SELECT_SHIFT = 14;
    public static final int KEY_START_SHIFT = 15;
    public static final int MarketTarget_AmazonApp = 2;
    public static final int MarketTarget_Googleplay = 0;
    public static final int MarketTarget_OUYA = 3;
    public static final int MarketTarget_SamsungApp = 1;
    public static final int MarketTarget_Shield = 3;
    public static String ResLoc = null;
    public static String RootFName = null;
    public static final String TAG = "foxJniLib";
    private static final int _TPArray_Cnt = 4;
    private static int _dbgTest;
    private static int _sIsJpBuild;
    public static int continueFlag;
    private static int gmPadValue;
    private static int has_controller;
    static boolean isProcessingBackKey;
    private static boolean is_game_running;
    private static Thread m_GameThread;
    public static boolean m_isPadMode;
    private static String m_nativePlaySeName;
    public static final foxJniLib sFoxJniLib;
    static Vector<foxEventHandler> s_FoxEvtHanderList;
    private static float s_opt_TP_ScaleX;
    private static float s_opt_TP_ScaleY;
    private static final int[] s_remapKey;
    public static int stateGameProcess;
    private static _TPPointInfo[] tpArray;
    private FoxActivity_Core foxact;
    private boolean m_GameInited = false;
    private boolean m_GameDrawInited = false;
    private boolean mShouldExit = false;
    private boolean mExited = false;
    private boolean mRequestPaused = false;
    private boolean mPaused = false;

    public interface foxEventHandler {
        boolean OnKeyEvent(int r1, int r2);
    }

    public static native void DrawEGLCreated();

    public static native void DrawFrame(int r0);

    public static native void FileProcess();

    public static native int GameProcess();

    public static native int GetBuildTarget();

    public static native int GetMarketTarget();

    public static native int GetTweetClearRings();

    public static native void HasController(int r0);

    public static native int IsExitBlock();

    public static native boolean IsLiteVersion();

    public static native boolean IsTegra3Version();

    public static native void Release();

    public static native void SetContinueFlag(int r0);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void SetGamePath(int r0, String str, int r2);

    public static native void SetLanguageId(int r0);

    public static native void SetPadData(int r0);

    public static native void SetSensorData(int r0, float f, float f2, float f3);

    public static native void SetTPData(int r0, int r1, int r2, int r3);

    public static native long coreGetLPKFileInfo(String str);

    public static native void init(int r0, int r1);

    public static boolean isPadButtonA(int r1) {
        return r1 == 96 || r1 == 8;
    }

    public static boolean isPadButtonB(int r1) {
        return r1 == 97 || r1 == 9;
    }

    public static native void nativePlaySe(String str);

    public static native void pauseEvent();

    public static native void resumeEvent();

    static {
        System.loadLibrary("fox");
        has_controller = 0;
        continueFlag = 0;
        _sIsJpBuild = -1;
        RootFName = null;
        m_isPadMode = false;
        _dbgTest = 0;
        tpArray = new _TPPointInfo[4];
        gmPadValue = 0;
        s_FoxEvtHanderList = new Vector<>();
        s_remapKey = new int[]{19, 0, 20, 1, 21, 2, 22, 3, 66, 15, 4, 14, 111, 14, 51, 0, 29, 2, 32, 3, 47, 1, 37, 4, 38, 6, 40, 7, 39, 5, 11, 4, 10, 6, 9, 7, 8, 5, 12, 8, 13, 9, 16, 10, 14, 11, 15, 12, 7, 13, 96, 5, 97, 7, 99, 6, 100, 4, 108, 15, 109, 14, 102, 8, 104, 9, 106, 10, 103, 11, 105, 12, 107, 13, 191, 5, DownloaderService.STATUS_PENDING, 7, 188, 6, 189, 4, DownloaderService.STATUS_WAITING_TO_RETRY, 8, DownloaderService.STATUS_WAITING_FOR_NETWORK, 11};
        m_nativePlaySeName = null;
        is_game_running = true;
        stateGameProcess = 1;
        m_GameThread = new Thread(new Runnable() { // from class: com.mineloader.fox.foxJniLib.3
            @Override // java.lang.Runnable
            public void run() {
                foxJniLib.SetGamePath(255, foxJniLib.RootFName, 0);
                foxJniLib.SetGamePath(254, foxJniLib.sFoxJniLib.foxact.getFilesDir().getAbsolutePath() + "/", 0);
                foxJniLib.SetPadData(foxJniLib.IsShieldDevice() ? -5 : -4);
                foxJniLib.init(FoxActivity_Core.DrawWidth, FoxActivity_Core.DrawHeight);
                foxJniLib.SetGameInited();
                AudioHelper.getInstance().Initialise();
                new Thread(new Runnable() { // from class: com.mineloader.fox.foxJniLib.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        foxJniLib.FileProcess();
                    }
                }, "foxFile").start();
                synchronized (foxJniLib.sFoxJniLib) {
                    while (!foxJniLib.sFoxJniLib.m_GameDrawInited) {
                        if (!foxJniLib.sFoxJniLib.onSyncWait()) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                while (true) {
                    synchronized (foxJniLib.sFoxJniLib) {
                        boolean unused = foxJniLib.is_game_running = false;
                        if (foxJniLib.sFoxJniLib.mPaused != foxJniLib.sFoxJniLib.mRequestPaused) {
                            foxJniLib.sFoxJniLib.mPaused = foxJniLib.sFoxJniLib.mRequestPaused;
                            if (foxJniLib.sFoxJniLib.mPaused) {
                                foxJniLib.pauseEvent();
                                AudioHelper.getInstance().SysLockPaused();
                            } else {
                                foxJniLib.resumeEvent();
                                AudioHelper.getInstance().SysLockResumed();
                            }
                            foxJniLib.sFoxJniLib.onSyncNotifyAll();
                        }
                        if (foxJniLib.sFoxJniLib.mExited != foxJniLib.sFoxJniLib.mShouldExit) {
                            foxJniLib.Release();
                            foxJniLib.sFoxJniLib.onSyncNotifyAll();
                            foxJniLib.sFoxJniLib.mExited = foxJniLib.sFoxJniLib.mShouldExit;
                        }
                        if (foxJniLib.sFoxJniLib.mExited) {
                            return;
                        }
                        if (foxJniLib.m_nativePlaySeName != null) {
                            foxJniLib.nativePlaySe(foxJniLib.m_nativePlaySeName);
                            String unused2 = foxJniLib.m_nativePlaySeName = null;
                        }
                        if (!foxJniLib.sFoxJniLib.mPaused || !foxJniLib.sFoxJniLib.onSyncWait()) {
                            boolean unused3 = foxJniLib.is_game_running = true;
                            if (foxJniLib.sFoxJniLib.foxact.isBackGesture) {
                                foxJniLib.sFoxJniLib.foxact.onKeyDown(4, new KeyEvent(0, 4));
                                foxJniLib.isProcessingBackKey = true;
                            }
                            foxJniLib.gameProcess();
                            if (foxJniLib.isProcessingBackKey) {
                                foxJniLib.sFoxJniLib.foxact.onKeyUp(4, new KeyEvent(1, 4));
                                foxJniLib.sFoxJniLib.foxact.isBackGesture = false;
                                foxJniLib.isProcessingBackKey = false;
                            }
                        }
                    }
                }
            }
        }, "foxGame");
        isProcessingBackKey = false;
        sFoxJniLib = new foxJniLib();
    }

    public static boolean IsFujisModel() {
        String str = Build.MODEL;
        String str2 = Build.DEVICE;
        if (str == null || str2 == null) {
            return false;
        }
        if (str.equals("F-10D") && str2.equals("F-10D")) {
            return true;
        }
        return str.equals("ISW13F") && str2.equals("FJI13");
    }

    public static boolean IsShieldDevice() {
        String str = Build.MODEL;
        return (str != null && str.startsWith("SHIELD")) || FoxActivity_Core.GetInstance().getPreferences(0).getInt("dbgshield", 0) == 1;
    }

    public static boolean IsJpBuild() {
        if (_sIsJpBuild < 0) {
            String str = FoxActivity_Core.PackageName;
            _sIsJpBuild = (str == null || !str.startsWith("jp.")) ? 0 : 1;
        }
        return _sIsJpBuild == 1;
    }

    public static void SetRootPath(Context context, int r1, String str) {
        if (r1 == 255) {
            File file = new File(str);
            if (file.exists()) {
                RootFName = file.getAbsolutePath();
            } else {
                RootFName = str;
            }
            if (RootFName != null) {
                Log.i(TAG, "RootFD:" + RootFName);
                return;
            }
            return;
        }
        SetGamePath(r1, str, 0);
    }

    public class LPK_FileInfo {
        public int length;
        public int offset;

        public LPK_FileInfo() {
        }
    }

    public static LPK_FileInfo GetLPKFileInfo(String str) {
        Log.d(TAG, "GetLPKFileInfo: " + str);
        foxJniLib foxjnilib = sFoxJniLib;
        Objects.requireNonNull(foxjnilib);
        LPK_FileInfo lPK_FileInfo = foxjnilib.new LPK_FileInfo();
        long jCoreGetLPKFileInfo = coreGetLPKFileInfo(str);
        lPK_FileInfo.offset = (int) (jCoreGetLPKFileInfo >> 32);
        lPK_FileInfo.length = (int) jCoreGetLPKFileInfo;
        return lPK_FileInfo;
    }

    private final class _TPPointInfo {
        int PointerId;
        int posX;
        int posY;
        int sta;

        private _TPPointInfo() {
            this.sta = 0;
            this.PointerId = -1;
        }

        public int GetData() {
            return (this.sta << 30) | (this.posX << 15) | this.posY;
        }
    }

    private static int _findTPPointId(int r2) {
        for (int r0 = 0; r0 < 4; r0++) {
            if (tpArray[r0].PointerId == r2) {
                return r0;
            }
        }
        return -1;
    }

    public static boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (actionMasked == 5) {
            if (pointerCount == 4) {
                _dbgTest = 1;
            }
            for (int r1 = 0; r1 < 4; r1++) {
                if (tpArray[r1].PointerId < 0) {
                    tpArray[r1].PointerId = pointerId;
                    tpArray[r1].sta = 1;
                    tpArray[r1].posX = 0;
                    tpArray[r1].posY = 0;
                    break;
                }
            }
            has_controller = 0;
        } else if (actionMasked == 6) {
            int r2 = _findTPPointId(pointerId);
            if (r2 >= 0) {
                tpArray[r2].sta = 0;
                tpArray[r2].PointerId = -1;
            }
        } else if (action == 0) {
            tpArray[0].sta = 1;
            tpArray[0].PointerId = pointerId;
        } else if (action == 1) {
            for (int r3 = 0; r3 < 4; r3++) {
                tpArray[r3].sta = 0;
                tpArray[r3].PointerId = -1;
                tpArray[r3].posX = 0;
                tpArray[r3].posY = 0;
            }
        }
        float f = (FoxActivity_Core.DisplayWidth - FoxActivity_Core.DrawWidth) / 2;
        float f2 = (FoxActivity_Core.DisplayHeight - FoxActivity_Core.DrawHeight) / 2;
        for (int r4 = 0; r4 < pointerCount; r4++) {
            int r5 = _findTPPointId(motionEvent.getPointerId(r4));
            if (r5 >= 0) {
                float x = motionEvent.getX(r4) - f;
                float y = motionEvent.getY(r4) - f2;
                float fMax = Math.max(Math.min(x, FoxActivity_Core.DrawWidth), 0.0f);
                float fMax2 = Math.max(Math.min(y, FoxActivity_Core.DrawHeight), 0.0f);
                if (f2 != 0.0f && f == 0.0f) {
                    tpArray[r5].posX = (short) (s_opt_TP_ScaleX * fMax);
                    tpArray[r5].posY = (short) (s_opt_TP_ScaleX * fMax2);
                } else if (f != 0.0f && f2 == 0.0f) {
                    tpArray[r5].posX = (short) (s_opt_TP_ScaleY * fMax);
                    tpArray[r5].posY = (short) (s_opt_TP_ScaleY * fMax2);
                } else {
                    tpArray[r5].posX = (short) (s_opt_TP_ScaleX * fMax);
                    tpArray[r5].posY = (short) (s_opt_TP_ScaleY * fMax2);
                }
            }
        }
        m_isPadMode = false;
        return true;
    }

    public static boolean isPadConfirmButton(int r1) {
        return r1 == 66 || r1 == 108 || isPadButtonA(r1);
    }

    public static boolean isPadCancelButton(int r2) {
        return r2 == 4 || r2 == 109 || r2 == 4 || r2 == 111 || isPadButtonB(r2);
    }

    public static void RegistfoxEventHandler(foxEventHandler foxeventhandler) {
        if (s_FoxEvtHanderList.contains(foxeventhandler)) {
            return;
        }
        s_FoxEvtHanderList.add(foxeventhandler);
    }

    public static void RemovefoxEventHandler(foxEventHandler foxeventhandler) {
        s_FoxEvtHanderList.remove(foxeventhandler);
    }

    public static boolean onKeyEvnet(int r7, int r8) {
        int r0;
        int length = s_remapKey.length / 2;
        int r2 = 0;
        while (true) {
            if (r2 >= length) {
                r0 = -1;
                break;
            }
            int[] r4 = s_remapKey;
            int r5 = r2 * 2;
            if (r4[r5] == r7) {
                r0 = r4[r5 + 1];
                if (r7 < 7) {
                    break;
                }
                has_controller = 1;
                m_isPadMode = true;
                break;
            }
            r2++;
        }
        if (r0 < 0) {
            return r7 > 90;
        }
        if (!s_FoxEvtHanderList.isEmpty()) {
            Iterator<foxEventHandler> it = s_FoxEvtHanderList.iterator();
            while (it.hasNext()) {
                if (it.next().OnKeyEvent(r8, r0)) {
                    return true;
                }
            }
        }
        if (r8 == 0) {
            gmPadValue |= 1 << r0;
        } else {
            gmPadValue &= ~(1 << r0);
        }
        return true;
    }

    public static void SafeInit(FoxActivity_Core foxActivity_Core) {
        _TPPointInfo[] r0 = tpArray;
        foxJniLib foxjnilib = sFoxJniLib;
        Objects.requireNonNull(foxjnilib);
        r0[0] = foxjnilib.new _TPPointInfo();
        _TPPointInfo[] r1 = tpArray;
        Objects.requireNonNull(foxjnilib);
        r1[1] = foxjnilib.new _TPPointInfo();
        _TPPointInfo[] r2 = tpArray;
        Objects.requireNonNull(foxjnilib);
        r2[2] = foxjnilib.new _TPPointInfo();
        _TPPointInfo[] r3 = tpArray;
        Objects.requireNonNull(foxjnilib);
        r3[3] = foxjnilib.new _TPPointInfo();
        s_opt_TP_ScaleX = FoxActivity_Core.DrawWidth / FoxActivity_Core.ScreenWidth;
        s_opt_TP_ScaleY = FoxActivity_Core.DrawHeight / FoxActivity_Core.ScreenHeight;
        SetGamePath(0, ResLoc, 0);
        SetLanguage();
        m_GameThread.start();
        foxjnilib.foxact = foxActivity_Core;
        synchronized (foxjnilib) {
            while (true) {
                foxJniLib foxjnilib2 = sFoxJniLib;
                if (!foxjnilib2.m_GameInited) {
                    if (!foxjnilib2.onSyncWait()) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public static void safeStartGameThread() {
        Log.e(TAG, "current state game thread is : " + m_GameThread.getState());
        Thread thread = m_GameThread;
        if (thread == null || thread.getState() == Thread.State.RUNNABLE || m_GameThread.getState() != Thread.State.WAITING) {
            return;
        }
        foxJniLib foxjnilib = sFoxJniLib;
        synchronized (foxjnilib) {
            try {
                foxjnilib.notifyAll();
            } catch (IllegalMonitorStateException e) {
                Log.e(TAG, e.getMessage());
            }
        }
    }

    public static void RequestPause() {
        foxJniLib foxjnilib = sFoxJniLib;
        synchronized (foxjnilib) {
            foxjnilib.setRequestPause(true);
            foxjnilib.onSyncNotifyAll();
        }
    }

    public static void SafePause() {
        if ((Android_Utils.NO_ADS || !F2FAndroidJNI.isInterstitialDisplay()) && !sFoxJniLib.mRequestPaused) {
            new Thread(new Runnable() { // from class: com.mineloader.fox.foxJniLib.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (foxJniLib.sFoxJniLib) {
                        Log.d(foxJniLib.TAG, "run: SAFE PAUSE");
                        foxJniLib.sFoxJniLib.setRequestPause(true);
                        foxJniLib.sFoxJniLib.onSyncNotifyAll();
                        while (foxJniLib.sFoxJniLib.m_GameDrawInited && !foxJniLib.sFoxJniLib.mExited && !foxJniLib.sFoxJniLib.mPaused) {
                            if (!foxJniLib.sFoxJniLib.onSyncWait()) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            }).start();
            Log.d(TAG, "SafePause: ");
        }
    }

    public static void SafeResume() {
        Log.d(TAG, "SafeResume: ");
        boolean z = sFoxJniLib.mRequestPaused;
        new Thread(new Runnable() { // from class: com.mineloader.fox.foxJniLib.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (foxJniLib.sFoxJniLib) {
                    Log.d(foxJniLib.TAG, "run: SAFE RESUME");
                    foxJniLib.sFoxJniLib.setRequestPause(false);
                    foxJniLib.sFoxJniLib.onSyncNotifyAll();
                    while (foxJniLib.sFoxJniLib.m_GameDrawInited && !foxJniLib.sFoxJniLib.mExited && foxJniLib.sFoxJniLib.mPaused) {
                        if (!foxJniLib.sFoxJniLib.onSyncWait()) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        }).start();
    }

    public static void SafeExit() {
        foxJniLib foxjnilib = sFoxJniLib;
        synchronized (foxjnilib) {
            foxjnilib.mShouldExit = true;
            foxjnilib.onSyncNotifyAll();
            while (true) {
                foxJniLib foxjnilib2 = sFoxJniLib;
                if (!foxjnilib2.mExited) {
                    if (!foxjnilib2.onSyncWait()) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void SetGameInited() {
        foxJniLib foxjnilib = sFoxJniLib;
        synchronized (foxjnilib) {
            foxjnilib.m_GameInited = true;
            foxjnilib.notify();
        }
    }

    public static void SetGameDrawInited() {
        foxJniLib foxjnilib = sFoxJniLib;
        synchronized (foxjnilib) {
            foxjnilib.m_GameDrawInited = true;
            foxjnilib.notify();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    private static void SetLanguage() {
        int r0;
        String string = Locale.getDefault().toString();
        if (string.contains("ja")) {
            r0 = 0;
        } else if (string.contains("en")) {
            r0 = 1;
        } else if (string.contains("fr")) {
            r0 = 2;
        } else if (string.contains("it")) {
            r0 = 3;
        } else if (string.contains("de")) {
            r0 = 4;
        } else if (string.contains("es")) {
            r0 = 5;
        } else if (string.contains("ko")) {
            r0 = 6;
        } else if (string.contains("zh")) {
            r0 = string.contains("zh_CN") ? 7 : 8;
        } else {
            r0 = 1;
        }
        SetLanguageId(r0);
    }

    public static void PlaySE(String str) {
        foxJniLib foxjnilib = sFoxJniLib;
        synchronized (foxjnilib) {
            m_nativePlaySeName = str;
            foxjnilib.notify();
        }
    }

    public void setRequestPause(boolean z) {
        this.mRequestPaused = z;
    }

    public boolean isRequestPause() {
        return this.mRequestPaused;
    }

    public boolean onSyncWait() {
        Log.d(TAG, "onSyncWait " + Thread.currentThread().getName() + " is running");
        try {
            wait();
            Log.v(TAG, "onSyncWait succeed");
            Log.d(TAG, "onSyncWait " + Thread.currentThread().getName() + " is waken up");
            return true;
        } catch (InterruptedException e) {
            Log.e(TAG, "onSyncWait exception with " + e.getMessage());
            Log.d(TAG, "onSyncWait " + Thread.currentThread().getName() + " is waken up");
            return false;
        }
    }

    public boolean onSyncNotifyAll() {
        try {
            Log.d(TAG, "onSyncNotifyAll " + Thread.currentThread().getName() + " is is running");
            notifyAll();
            Log.v(TAG, "onSyncNotifyAll succeed");
            Log.d(TAG, "onSyncNotifyAll " + Thread.currentThread().getName() + " notifying");
            return true;
        } catch (IllegalMonitorStateException e) {
            Log.e(TAG, "onSyncNotifyAll exception with " + e.getMessage());
            return false;
        }
    }

    public static void gameProcess() {
        if (is_game_running) {
            SetPadData(m_isPadMode ? -2 : -3);
            SetTPData(tpArray[0].GetData(), tpArray[1].GetData(), tpArray[2].GetData(), tpArray[3].GetData());
            SetPadData(gmPadValue);
            HasController(has_controller);
            AudioHelper.getInstance().SndInnerUpdate();
            stateGameProcess = GameProcess();
            if (_dbgTest > 0) {
                _dbgTest = 0;
            }
        }
    }
}
