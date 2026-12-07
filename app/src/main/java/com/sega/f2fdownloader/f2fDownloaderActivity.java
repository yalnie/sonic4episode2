package com.sega.f2fdownloader;

import com.sega.sonic4episode2.R;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.vending.expansion.downloader.DownloadProgressInfo;
import com.google.android.vending.expansion.downloader.DownloaderClientMarshaller;
import com.google.android.vending.expansion.downloader.DownloaderServiceMarshaller;
import com.google.android.vending.expansion.downloader.Helpers;
import com.google.android.vending.expansion.downloader.IDownloaderClient;
import com.google.android.vending.expansion.downloader.IDownloaderService;
import com.google.android.vending.expansion.downloader.IStub;
import java.io.IOException;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class f2fDownloaderActivity extends ComponentActivity implements IDownloaderClient, ActivityCompat.OnRequestPermissionsResultCallback {
    static final int CODE_OPEN_APP_INFO = 203;
    static final int CODE_PERMISSION_REQUEST = 202;
    private static final String LOG_TAG = "f2f-Downloader";
    private static final String LOG_TAG_PERMISSION = "F2F_PERMISSION";
    public static final String MAIN_OBB_NAME = "MAIN_OBB_NAME";
    public static final String PATH_OBB_NAME = "PATH_OBB_NAME";
    static final String PERMISSION_STATUS_KEY = "permission_status";
    private static final float SMOOTHING_FACTOR = 0.005f;
    public static Class<?> nextActivityClass;
    private static Vector<XAPKFile> xAPKS;
    private String PERMISSION_STORAGE_DISABLED_MESSAGE;
    private String PERMISSION_STORAGE_DISABLED_MESSAGE_DENY_ALL;
    private String PERMISSION_STORAGE_DISABLED_TITLE;
    private String PERMISSION_STORAGE_INITIAL_TEXT;
    private String PERMISSION_STORAGE_INITIAL_TITLE;
    private String TEXT_CANCEL;
    private String TEXT_OK;
    private String TEXT_RETRY;
    private String TEXT_SETTINGS;
    private boolean hasDownloadComplete;
    private TextView mAverageSpeed;
    private boolean mCancelValidation;
    private View mCellMessage;
    private View mDashboard;
    private IStub mDownloaderClientStub;
    private View mDownloaderProcess;
    private ViewGroup mGeneralLayout;
    private ProgressBar mPB;
    private Button mPauseButton;
    private TextView mProgressFraction;
    private IDownloaderService mRemoteService;
    private View mRootLayout;
    private int mState;
    private boolean mStatePaused;
    private TextView mStatusText;
    private TextView mTimeRemaining;
    private Button mWiFiSettingsButton;
    SharedPreferences permissionStatus;
    private ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity$$ExternalSyntheticLambda1
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            f2fDownloaderActivity.this.m241lambda$new$0$comsegaf2fdownloaderf2fDownloaderActivity((Boolean) obj);
        }
    });
    Activity mActivityRef = null;
    private String[] permissions = {"android.permission.WRITE_EXTERNAL_STORAGE"};

    private void setState(int r2) {
        if (this.mState != r2) {
            this.mState = r2;
            this.mStatusText.setText(Helpers.getDownloaderStringResourceIDFromState(r2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonPausedState(boolean z) {
        int r2;
        this.mStatePaused = z;
        if (z) {
            r2 = R.string.text_button_resume;
        } else {
            r2 = R.string.text_button_pause;
        }
        this.mPauseButton.setText(r2);
    }

    public static class XAPKFile {
        public final long mFileSize;
        public final int mFileVersion;
        public final boolean mIsMain;

        public XAPKFile(boolean z, int r2, long j) {
            this.mIsMain = z;
            this.mFileVersion = r2;
            this.mFileSize = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Vector<XAPKFile> getxAPKS() {
        if (xAPKS == null) {
            xAPKS = new Vector<>();
            Log.e(LOG_TAG, "BUILD CONFIG OOB_VERSION = 71");
            xAPKS.add(new XAPKFile(true, 71, 0L));
            Log.w(LOG_TAG, "WARNING : BUILD CONFIG PATCH_VERSION = 0 , DONT USE PATH OBB IN APP ");
        }
        return xAPKS;
    }

    boolean xAPKFilesDelivered() {
        for (XAPKFile xAPKFile : getxAPKS()) {
            if (!Helpers.doesFileExist(this, Helpers.getExpansionAPKFileName(this, xAPKFile.mIsMain, xAPKFile.mFileVersion), xAPKFile.mFileSize, false)) {
                return false;
            }
        }
        return true;
    }

    boolean xAPKFilesReadable() {
        for (XAPKFile xAPKFile : getxAPKS()) {
            if (Helpers.getFileStatus(this, Helpers.getExpansionAPKFileName(this, xAPKFile.mIsMain, xAPKFile.mFileVersion)) == 2) {
                return false;
            }
        }
        return true;
    }

    void validateXAPKZipFiles() {
        new AsyncTask<Object, DownloadProgressInfo, Boolean>() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.1
            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                super.onPreExecute();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public Boolean doInBackground(Object... objArr) {
                for (XAPKFile xAPKFile : f2fDownloaderActivity.getxAPKS()) {
                    if (!Helpers.doesFileExist(f2fDownloaderActivity.this, Helpers.getExpansionAPKFileName(f2fDownloaderActivity.this, xAPKFile.mIsMain, xAPKFile.mFileVersion), xAPKFile.mFileSize, false)) {
                        return false;
                    }
                }
                return true;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onProgressUpdate(DownloadProgressInfo... downloadProgressInfoArr) {
                super.onProgressUpdate(downloadProgressInfoArr);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Boolean bool) {
                if (bool.booleanValue()) {
                    f2fDownloaderActivity.this.startGame();
                }
                super.onPostExecute(bool);
            }
        }.execute(new Object());
    }

    private void initializeDownloadUI() {
        this.mDownloaderClientStub = DownloaderClientMarshaller.CreateStub(this, f2fDownloaderService.class);
        this.mRootLayout.setBackgroundColor(-9868951);
        this.mGeneralLayout.setVisibility(0);
        this.mPB = (ProgressBar) findViewById(R.id.progressBar);
        this.mStatusText = (TextView) findViewById(R.id.statusText);
        this.mProgressFraction = (TextView) findViewById(R.id.progressAsFraction);
        this.mAverageSpeed = (TextView) findViewById(R.id.progressAverageSpeed);
        this.mTimeRemaining = (TextView) findViewById(R.id.progressTimeRemaining);
        this.mDashboard = findViewById(R.id.downloaderDashboard);
        this.mPauseButton = (Button) findViewById(R.id.pauseButton);
        this.mWiFiSettingsButton = (Button) findViewById(R.id.wifiSettingsButton);
        this.mPauseButton.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (f2fDownloaderActivity.this.mStatePaused) {
                    if (f2fDownloaderActivity.this.mRemoteService != null) {
                        f2fDownloaderActivity.this.mRemoteService.requestContinueDownload();
                    }
                } else if (f2fDownloaderActivity.this.mRemoteService != null) {
                    f2fDownloaderActivity.this.mRemoteService.requestPauseDownload();
                }
                f2fDownloaderActivity f2fdownloaderactivity = f2fDownloaderActivity.this;
                f2fdownloaderactivity.setButtonPausedState(!f2fdownloaderactivity.mStatePaused);
            }
        });
        this.mWiFiSettingsButton.setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                f2fDownloaderActivity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        });
        ((Button) findViewById(R.id.resumeOverCellular)).setOnClickListener(new View.OnClickListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (f2fDownloaderActivity.this.mRemoteService != null) {
                    f2fDownloaderActivity.this.mRemoteService.setDownloadFlags(1);
                    f2fDownloaderActivity.this.mRemoteService.requestContinueDownload();
                }
                f2fDownloaderActivity.this.mCellMessage.setVisibility(8);
                f2fDownloaderActivity.this.mDownloaderProcess.setVisibility(0);
            }
        });
    }

    private void launchDownloader() {
        try {
            Intent intent = getIntent();
            Intent intent2 = new Intent(this, getClass());
            intent2.setFlags(335544320);
            intent2.setAction(intent.getAction());
            if (intent.getCategories() != null) {
                Iterator<String> it = intent.getCategories().iterator();
                while (it.hasNext()) {
                    intent2.addCategory(it.next());
                }
            }
            if (DownloaderClientMarshaller.startDownloadServiceIfRequired(this, PendingIntent.getActivity(this, 0, intent2, 67108864), (Class<?>) f2fDownloaderService.class) != 0) {
                initializeDownloadUI();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(LOG_TAG, "Cannot find own package! MAYDAY!");
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: lambda$new$0$com-sega-f2fdownloader-f2fDownloaderActivity, reason: not valid java name */
    /* synthetic */ void m241lambda$new$0$comsegaf2fdownloaderf2fDownloaderActivity(Boolean bool) {
        if (bool.booleanValue()) {
            validateXAPKZipFiles();
        } else {
            showSettingDialog();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mActivityRef = this;
        setContentView(R.layout.downloader);
        this.mRootLayout = findViewById(R.id.rootLayout);
        this.mGeneralLayout = (ViewGroup) findViewById(R.id.general_layout);
        this.mCellMessage = findViewById(R.id.approveCellular);
        this.mDownloaderProcess = findViewById(R.id.downloaderProcess);
        this.mGeneralLayout.setVisibility(4);
        this.mRootLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        startGame();
    }

    @Override // android.app.Activity
    protected void onStart() {
        IStub iStub = this.mDownloaderClientStub;
        if (iStub != null) {
            iStub.connect(this);
        }
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onStop() {
        IStub iStub = this.mDownloaderClientStub;
        if (iStub != null) {
            iStub.disconnect(this);
        }
        super.onStop();
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onServiceConnected(Messenger messenger) {
        IDownloaderService iDownloaderServiceCreateProxy = DownloaderServiceMarshaller.CreateProxy(messenger);
        this.mRemoteService = iDownloaderServiceCreateProxy;
        if (iDownloaderServiceCreateProxy != null) {
            iDownloaderServiceCreateProxy.onClientUpdated(this.mDownloaderClientStub.getMessenger());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002a  */
    /* JADX WARN: Code duplicated, block: B:22:0x002c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0036  */
    /* JADX WARN: Code duplicated, block: B:27:0x003d  */
    /* JADX WARN: Code duplicated, block: B:28:0x003f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0049  */
    /* JADX WARN: Code duplicated, block: B:33:0x0052  */
    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadStateChanged(int r7) {
        boolean z;
        boolean z2;
        boolean z3;
        int r0;
        int r1;
        setState(r7);
        boolean z4 = true;
        switch (r7) {
            case 1:
            case 2:
            case 3:
                z = false;
                z2 = false;
                z3 = true;
                if (z4) {
                    r0 = 0;
                } else {
                    r0 = 8;
                }
                if (this.mDashboard.getVisibility() != r0) {
                    this.mDashboard.setVisibility(r0);
                }
                if (z) {
                    r1 = 0;
                } else {
                    r1 = 8;
                }
                if (this.mCellMessage.getVisibility() != r1) {
                    this.mCellMessage.setVisibility(r1);
                    this.mDownloaderProcess.setVisibility(z ? 8 : 0);
                }
                this.mPB.setIndeterminate(z3);
                setButtonPausedState(z2);
                break;
            case 4:
                this.hasDownloadComplete = false;
                z = false;
                z2 = false;
                z3 = false;
                if (z4) {
                    r0 = 0;
                } else {
                    r0 = 8;
                }
                if (this.mDashboard.getVisibility() != r0) {
                    this.mDashboard.setVisibility(r0);
                }
                if (z) {
                    r1 = 0;
                } else {
                    r1 = 8;
                }
                if (this.mCellMessage.getVisibility() != r1) {
                    this.mCellMessage.setVisibility(r1);
                    this.mDownloaderProcess.setVisibility(z ? 8 : 0);
                }
                this.mPB.setIndeterminate(z3);
                setButtonPausedState(z2);
                break;
            case 5:
                if (!this.hasDownloadComplete) {
                    validateXAPKZipFiles();
                }
                this.hasDownloadComplete = true;
                break;
            case 6:
            case 13:
            case 17:
            default:
                z = false;
                z2 = true;
                z3 = true;
                if (z4) {
                    r0 = 0;
                } else {
                    r0 = 8;
                }
                if (this.mDashboard.getVisibility() != r0) {
                    this.mDashboard.setVisibility(r0);
                }
                if (z) {
                    r1 = 0;
                } else {
                    r1 = 8;
                }
                if (this.mCellMessage.getVisibility() != r1) {
                    this.mCellMessage.setVisibility(r1);
                    this.mDownloaderProcess.setVisibility(z ? 8 : 0);
                }
                this.mPB.setIndeterminate(z3);
                setButtonPausedState(z2);
                break;
            case 7:
            case 12:
            case 14:
                z = false;
                z2 = true;
                z3 = false;
                if (z4) {
                    r0 = 0;
                } else {
                    r0 = 8;
                }
                if (this.mDashboard.getVisibility() != r0) {
                    this.mDashboard.setVisibility(r0);
                }
                if (z) {
                    r1 = 0;
                } else {
                    r1 = 8;
                }
                if (this.mCellMessage.getVisibility() != r1) {
                    this.mCellMessage.setVisibility(r1);
                    this.mDownloaderProcess.setVisibility(z ? 8 : 0);
                }
                this.mPB.setIndeterminate(z3);
                setButtonPausedState(z2);
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                z = true;
                z4 = false;
                z2 = true;
                z3 = false;
                if (z4) {
                    r0 = 0;
                } else {
                    r0 = 8;
                }
                if (this.mDashboard.getVisibility() != r0) {
                    this.mDashboard.setVisibility(r0);
                }
                if (z) {
                    r1 = 0;
                } else {
                    r1 = 8;
                }
                if (this.mCellMessage.getVisibility() != r1) {
                    this.mCellMessage.setVisibility(r1);
                    this.mDownloaderProcess.setVisibility(z ? 8 : 0);
                }
                this.mPB.setIndeterminate(z3);
                setButtonPausedState(z2);
                break;
            case 15:
            case 16:
            case 18:
            case 19:
                z = false;
                z4 = false;
                z2 = true;
                z3 = false;
                if (z4) {
                    r0 = 0;
                } else {
                    r0 = 8;
                }
                if (this.mDashboard.getVisibility() != r0) {
                    this.mDashboard.setVisibility(r0);
                }
                if (z) {
                    r1 = 0;
                } else {
                    r1 = 8;
                }
                if (this.mCellMessage.getVisibility() != r1) {
                    this.mCellMessage.setVisibility(r1);
                    this.mDownloaderProcess.setVisibility(z ? 8 : 0);
                }
                this.mPB.setIndeterminate(z3);
                setButtonPausedState(z2);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGame() {
        Intent intent = new Intent();
        if (nextActivityClass == null) {
            try {
                nextActivityClass = Class.forName("com.mineloader.fox.FoxActivity_Core");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        for (XAPKFile xAPKFile : getxAPKS()) {
            String expansionAPKFileName = Helpers.getExpansionAPKFileName(this, xAPKFile.mIsMain, xAPKFile.mFileVersion);
            if (xAPKFile.mIsMain) {
                intent.putExtra(MAIN_OBB_NAME, expansionAPKFileName);
            } else {
                intent.putExtra(PATH_OBB_NAME, expansionAPKFileName);
            }
        }
        intent.setClass(this, nextActivityClass);
        startActivity(intent);
        finish();
    }

    public static void setNextActivity(Class<?> cls) {
        nextActivityClass = cls;
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadProgress(DownloadProgressInfo downloadProgressInfo) {
        this.mAverageSpeed.setText(" " + getString(R.string.kilobytes_per_second, new Object[]{Helpers.getSpeedString(downloadProgressInfo.mCurrentSpeed)}));
        this.mTimeRemaining.setText(" " + Helpers.getTimeRemaining(downloadProgressInfo.mTimeRemaining));
        downloadProgressInfo.mOverallTotal = downloadProgressInfo.mOverallTotal;
        this.mPB.setMax((int) (downloadProgressInfo.mOverallTotal >> 8));
        this.mPB.setProgress((int) (downloadProgressInfo.mOverallProgress >> 8));
        this.mProgressFraction.setText(" " + Helpers.getDownloadProgressString(downloadProgressInfo.mOverallProgress, downloadProgressInfo.mOverallTotal) + " ( " + Long.toString((downloadProgressInfo.mOverallProgress * 100) / downloadProgressInfo.mOverallTotal) + "% )");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.mCancelValidation = true;
        super.onDestroy();
    }

    void showSettingDialog() {
        Log.d(LOG_TAG_PERMISSION, "permission denied, go to settings!");
        showMessageOKCancel(this.PERMISSION_STORAGE_DISABLED_TITLE, this.PERMISSION_STORAGE_DISABLED_MESSAGE_DENY_ALL, this.TEXT_SETTINGS, this.TEXT_CANCEL, new DialogInterface.OnClickListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int r2) {
                f2fDownloaderActivity.this.gotoAppInfo();
            }
        }, new DialogInterface.OnClickListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int r2) {
                f2fDownloaderActivity.this.finish();
            }
        }, new DialogInterface.OnDismissListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.7
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                f2fDownloaderActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoAppInfo() {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
            intent2.addCategory("android.intent.category.DEFAULT");
            startActivity(intent2);
        }
    }

    private void showMessageOKCancel(String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle(str).setMessage(str2).setPositiveButton(str3, onClickListener).setNegativeButton(str4, onClickListener2).setOnDismissListener(onDismissListener).create();
        if (Build.VERSION.SDK_INT >= 33) {
            alertDialogCreate.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, new OnBackInvokedCallback() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity$$ExternalSyntheticLambda2
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    f2fDownloaderActivity.lambda$showMessageOKCancel$1(alertDialogCreate);
                }
            });
        }
        alertDialogCreate.show();
    }

    static /* synthetic */ void lambda$showMessageOKCancel$1(Dialog dialog) {
        Log.d("SSEGA", "AlerDialog Android T OnBackInvoke");
        dialog.cancel();
    }

    private void showMessageOK(String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle(str).setMessage(str2).setPositiveButton(str3, onClickListener).setCancelable(false).create();
        if (Build.VERSION.SDK_INT >= 33) {
            alertDialogCreate.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, new OnBackInvokedCallback() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity$$ExternalSyntheticLambda0
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    f2fDownloaderActivity.lambda$showMessageOK$2(alertDialogCreate);
                }
            });
        }
        alertDialogCreate.show();
    }

    static /* synthetic */ void lambda$showMessageOK$2(Dialog dialog) {
        Log.d("SSEGA", "AlerDialog Android T OnBackInvoke");
        dialog.cancel();
    }

    private boolean checkPermission() {
        Log.d(LOG_TAG_PERMISSION, "Should we show an explanation? 0");
        if (Build.VERSION.SDK_INT >= 29 || ActivityCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        Log.d(LOG_TAG_PERMISSION, "Should we show an explanation?");
        if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            Log.d(LOG_TAG_PERMISSION, "Show an explanation to the user *asynchronously*");
            showMessageOK(this.PERMISSION_STORAGE_INITIAL_TITLE, this.PERMISSION_STORAGE_INITIAL_TEXT, this.TEXT_OK, new DialogInterface.OnClickListener() { // from class: com.sega.f2fdownloader.f2fDownloaderActivity.8
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r2) {
                    f2fDownloaderActivity.this.requestPermissionLauncher.launch("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            });
            return false;
        }
        Log.d(LOG_TAG_PERMISSION, "No explanation needed, we can request the permission.");
        this.requestPermissionLauncher.launch("android.permission.WRITE_EXTERNAL_STORAGE");
        return false;
    }

    public static String getNameObb(Context context) {
        if (getxAPKS().size() <= 0) {
            return "";
        }
        return Helpers.getExpansionAPKFileName(context, getxAPKS().elementAt(0).mIsMain, getxAPKS().elementAt(0).mFileVersion);
    }

    public static String getSavePathObb(Context context) {
        return Helpers.getSaveFilePath(context) + "/";
    }

    public static String getFullPathObb(Context context, int r3) {
        if (r3 >= getxAPKS().size() || getxAPKS().size() <= 0) {
            return "";
        }
        return Helpers.generateSaveFileName(context, Helpers.getExpansionAPKFileName(context, getxAPKS().elementAt(r3).mIsMain, getxAPKS().elementAt(r3).mFileVersion));
    }

    private boolean haveOBBfileInRawDir() {
        try {
            getPackageManager().getApplicationInfo(getPackageName(), 0);
            int size = getxAPKS().size();
            int r3 = 0;
            for (XAPKFile xAPKFile : getxAPKS()) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenFd = getAssets().openFd(Helpers.getExpansionAPKFileName(this, xAPKFile.mIsMain, xAPKFile.mFileVersion));
                    assetFileDescriptorOpenFd.getStartOffset();
                    assetFileDescriptorOpenFd.getLength();
                    assetFileDescriptorOpenFd.close();
                    r3++;
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return r3 == size;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            throw new RuntimeException("Unable to locate assets, aborting...");
        }
    }
}
