package com.google.android.vending.expansion.downloader.impl;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.vending.expansion.downloader.Helpers;
import com.sega.sonic4episode2.R;

/* JADX INFO: loaded from: classes.dex */
public class V14CustomNotification implements DownloadNotification.ICustomNotification {
    public int flags;
    int mIcon;
    PendingIntent mPendingIntent;
    CharSequence mTicker;
    long mTimeRemaining;
    CharSequence mTitle;
    long mTotalKB = -1;
    long mCurrentKB = -1;

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setFlag(int r1) {
    }

    void setProgress(Notification.Builder builder) {
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setIcon(int r1) {
        this.mIcon = r1;
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public int getFlag() {
        return this.flags;
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setTotalBytes(long j) {
        this.mTotalKB = j;
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setCurrentBytes(long j) {
        this.mCurrentKB = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public Notification updateNotification(Context context) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "Download");
        builder.setContentTitle(this.mTitle);
        long j = this.mTotalKB;
        if (j > 0) {
            long j2 = this.mCurrentKB;
            if (-1 != j2) {
                builder.setProgress((int) (j >> 8), (int) (j2 >> 8), false);
            } else {
                builder.setProgress(0, 0, true);
            }
        } else {
            builder.setProgress(0, 0, true);
        }
        builder.setContentText(Helpers.getDownloadProgressString(this.mCurrentKB, this.mTotalKB));
        builder.setContentInfo(context.getString(R.string.time_remaining_notification, Helpers.getTimeRemaining(this.mTimeRemaining)));
        int r11 = this.mIcon;
        if (r11 != 0) {
            builder.setSmallIcon(r11);
        } else {
            builder.setSmallIcon(android.R.drawable.stat_sys_download);
        }
        builder.setOngoing(true);
        builder.setTicker(this.mTicker);
        builder.setContentIntent(this.mPendingIntent);
        builder.setOnlyAlertOnce(true);
        return builder.build();
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setPendingIntent(PendingIntent pendingIntent) {
        this.mPendingIntent = pendingIntent;
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setTicker(CharSequence charSequence) {
        this.mTicker = charSequence;
    }

    @Override // com.google.android.vending.expansion.downloader.impl.DownloadNotification.ICustomNotification
    public void setTimeRemaining(long j) {
        this.mTimeRemaining = j;
    }
}
