package com.google.android.vending.expansion.downloader.impl;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Messenger;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.vending.expansion.downloader.DownloadProgressInfo;
import com.google.android.vending.expansion.downloader.DownloaderClientMarshaller;
import com.google.android.vending.expansion.downloader.Helpers;
import com.google.android.vending.expansion.downloader.IDownloaderClient;
import com.mineloader.fox.AudioHelper$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes.dex */
public class DownloadNotification implements IDownloaderClient {
    static final String LOGTAG = "DownloadNotification";
    static int NOTIFICATION_ID = -908767821;
    private IDownloaderClient mClientProxy;
    private PendingIntent mContentIntent;
    private final Context mContext;
    private String mCurrentText;
    private String mCurrentTitle;
    final ICustomNotification mCustomNotification;
    private CharSequence mLabel;
    private final NotificationManagerCompat mNotificationManager;
    private DownloadProgressInfo mProgressInfo;
    private int mState;

    public interface ICustomNotification {
        int getFlag();

        void setCurrentBytes(long j);

        void setFlag(int r1);

        void setIcon(int r1);

        void setPendingIntent(PendingIntent pendingIntent);

        void setTicker(CharSequence charSequence);

        void setTimeRemaining(long j);

        void setTitle(CharSequence charSequence);

        void setTotalBytes(long j);

        Notification updateNotification(Context context);
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onServiceConnected(Messenger messenger) {
    }

    public PendingIntent getClientIntent() {
        return this.mContentIntent;
    }

    public void setClientIntent(PendingIntent pendingIntent) {
        this.mContentIntent = pendingIntent;
    }

    public void resendState() {
        IDownloaderClient iDownloaderClient = this.mClientProxy;
        if (iDownloaderClient != null) {
            iDownloaderClient.onDownloadStateChanged(this.mState);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x006a, please report this as an issue */
    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadStateChanged(int r7) {
        int downloaderStringResourceIDFromState;
        IDownloaderClient iDownloaderClient = this.mClientProxy;
        if (iDownloaderClient != null) {
            iDownloaderClient.onDownloadStateChanged(r7);
        }
        if (r7 != this.mState) {
            this.mState = r7;
            boolean z = true;
            if (r7 == 1 || this.mContentIntent == null) {
                return;
            }
            int r3 = R.drawable.stat_sys_warning;
            if (r7 == 0) {
                downloaderStringResourceIDFromState = com.google.android.vending.expansion.downloader.R.string.state_unknown;
            } else {
                if (r7 == 7) {
                    downloaderStringResourceIDFromState = Helpers.getDownloaderStringResourceIDFromState(r7);
                    z = false;
                    r3 = R.drawable.stat_sys_download_done;
                } else if (r7 == 2 || r7 == 3) {
                    downloaderStringResourceIDFromState = Helpers.getDownloaderStringResourceIDFromState(r7);
                    r3 = R.drawable.stat_sys_download_done;
                } else if (r7 == 4) {
                    downloaderStringResourceIDFromState = Helpers.getDownloaderStringResourceIDFromState(r7);
                    r3 = R.drawable.stat_sys_download;
                } else if (r7 == 5) {
                    downloaderStringResourceIDFromState = Helpers.getDownloaderStringResourceIDFromState(r7);
                    z = false;
                    r3 = R.drawable.stat_sys_download_done;
                } else {
                    switch (r7) {
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            downloaderStringResourceIDFromState = Helpers.getDownloaderStringResourceIDFromState(r7);
                            break;
                        default:
                            downloaderStringResourceIDFromState = Helpers.getDownloaderStringResourceIDFromState(r7);
                            break;
                    }
                }
                this.mCurrentText = this.mContext.getString(downloaderStringResourceIDFromState);
                this.mCurrentTitle = this.mLabel.toString();
                if (isNotificationEnable()) {
                    this.mCustomNotification.setTicker(((Object) this.mLabel) + ": " + this.mCurrentText);
                    this.mCustomNotification.setIcon(r3);
                    this.mCustomNotification.setTitle(this.mCurrentTitle);
                    if (z) {
                        ICustomNotification iCustomNotification = this.mCustomNotification;
                        iCustomNotification.setFlag(iCustomNotification.getFlag() | 2);
                    } else {
                        ICustomNotification iCustomNotification2 = this.mCustomNotification;
                        iCustomNotification2.setFlag(iCustomNotification2.getFlag() & (-3));
                        ICustomNotification iCustomNotification3 = this.mCustomNotification;
                        iCustomNotification3.setFlag(iCustomNotification3.getFlag() | 16);
                    }
                    this.mNotificationManager.notify(NOTIFICATION_ID, this.mCustomNotification.updateNotification(this.mContext));
                }
            }
            z = false;
            this.mCurrentText = this.mContext.getString(downloaderStringResourceIDFromState);
            this.mCurrentTitle = this.mLabel.toString();
            if (isNotificationEnable()) {
                this.mCustomNotification.setTicker(((Object) this.mLabel) + ": " + this.mCurrentText);
                this.mCustomNotification.setIcon(r3);
                this.mCustomNotification.setTitle(this.mCurrentTitle);
                if (z) {
                    ICustomNotification iCustomNotification4 = this.mCustomNotification;
                    iCustomNotification4.setFlag(iCustomNotification4.getFlag() | 2);
                } else {
                    ICustomNotification iCustomNotification5 = this.mCustomNotification;
                    iCustomNotification5.setFlag(iCustomNotification5.getFlag() & (-3));
                    ICustomNotification iCustomNotification6 = this.mCustomNotification;
                    iCustomNotification6.setFlag(iCustomNotification6.getFlag() | 16);
                }
                this.mNotificationManager.notify(NOTIFICATION_ID, this.mCustomNotification.updateNotification(this.mContext));
            }
        }
    }

    boolean isNotificationEnable() {
        return Build.VERSION.SDK_INT < 24 || this.mNotificationManager.areNotificationsEnabled();
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadProgress(DownloadProgressInfo downloadProgressInfo) {
        this.mProgressInfo = downloadProgressInfo;
        IDownloaderClient iDownloaderClient = this.mClientProxy;
        if (iDownloaderClient != null) {
            iDownloaderClient.onDownloadProgress(downloadProgressInfo);
        }
        if (isNotificationEnable()) {
            if (downloadProgressInfo.mOverallTotal <= 0) {
                this.mCustomNotification.setTicker(this.mCurrentTitle);
                this.mCustomNotification.setIcon(R.drawable.stat_sys_download);
                this.mCustomNotification.setPendingIntent(this.mContentIntent);
            } else {
                this.mCustomNotification.setCurrentBytes(downloadProgressInfo.mOverallProgress);
                this.mCustomNotification.setTotalBytes(downloadProgressInfo.mOverallTotal);
                this.mCustomNotification.setIcon(R.drawable.stat_sys_download);
                this.mCustomNotification.setPendingIntent(this.mContentIntent);
                this.mCustomNotification.setTicker(((Object) this.mLabel) + ": " + this.mCurrentText);
                this.mCustomNotification.setTitle(this.mLabel);
                this.mCustomNotification.setTimeRemaining(downloadProgressInfo.mTimeRemaining);
            }
            this.mNotificationManager.notify(NOTIFICATION_ID, this.mCustomNotification.updateNotification(this.mContext));
        }
    }

    public void setMessenger(Messenger messenger) {
        IDownloaderClient iDownloaderClientCreateProxy = DownloaderClientMarshaller.CreateProxy(messenger);
        this.mClientProxy = iDownloaderClientCreateProxy;
        DownloadProgressInfo downloadProgressInfo = this.mProgressInfo;
        if (downloadProgressInfo != null) {
            iDownloaderClientCreateProxy.onDownloadProgress(downloadProgressInfo);
        }
        int r2 = this.mState;
        if (r2 != -1) {
            this.mClientProxy.onDownloadStateChanged(r2);
        }
    }

    DownloadNotification(Context context, CharSequence charSequence) {
        NOTIFICATION_ID = (context.getPackageName() + LOGTAG).hashCode();
        this.mState = -1;
        this.mContext = context;
        this.mLabel = charSequence;
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
        this.mNotificationManager = notificationManagerCompatFrom;
        this.mCustomNotification = CustomNotificationFactory.createCustomNotification();
        if (Build.VERSION.SDK_INT < 24 || notificationManagerCompatFrom.areNotificationsEnabled()) {
            createNotificationChannel();
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM = AudioHelper$$ExternalSyntheticApiModelOutline0.m("Download", "Download", 3);
            notificationChannelM.setDescription("Download Notification");
            ((NotificationManager) this.mContext.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannelM);
        }
    }
}
