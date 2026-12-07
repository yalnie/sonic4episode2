package com.sega.f2fextension;

import android.util.Log;
import com.loopj.android.http.BinaryHttpResponseHandler;
import cz.msebera.android.httpclient.Header;

/* JADX INFO: compiled from: netlibDownloader.java */
/* JADX INFO: loaded from: classes.dex */
class DataTaskHandler extends BinaryHttpResponseHandler {
    private netlibDownloader _downloader;
    int _id;
    private long _lastBytesWritten;

    void LogD(String str) {
        Log.d("netlibDownloader", str);
    }

    public DataTaskHandler(netlibDownloader netlibdownloader, int r3) {
        super(new String[]{".*"});
        this._downloader = netlibdownloader;
        this._id = r3;
        this._lastBytesWritten = 0L;
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onProgress(long j, long j2) {
        this._downloader.onProgress(this._id, j - this._lastBytesWritten, j, j2);
        this._lastBytesWritten = j;
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onStart() {
        this._downloader.onStart(this._id);
    }

    @Override // com.loopj.android.http.BinaryHttpResponseHandler, com.loopj.android.http.AsyncHttpResponseHandler
    public void onFailure(int r2, Header[] headerArr, byte[] bArr, Throwable th) {
        String string;
        LogD("onFailure(i:" + r2 + " headers:" + headerArr + " throwable:" + th);
        if (th == null) {
            string = "";
        } else {
            string = th.toString();
        }
        this._downloader.onFinish(this._id, r2, string, null);
    }

    @Override // com.loopj.android.http.BinaryHttpResponseHandler, com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(int r3, Header[] headerArr, byte[] bArr) {
        LogD("onSuccess(i:" + r3 + " headers:" + headerArr);
        this._downloader.onFinish(this._id, 0, null, bArr);
    }
}
