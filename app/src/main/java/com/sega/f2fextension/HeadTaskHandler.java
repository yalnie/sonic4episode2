package com.sega.f2fextension;

import android.util.Log;
import com.loopj.android.http.AsyncHttpResponseHandler;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpHeaders;

/* JADX INFO: compiled from: netlibDownloader.java */
/* JADX INFO: loaded from: classes.dex */
class HeadTaskHandler extends AsyncHttpResponseHandler {
    private netlibDownloader _downloader;
    String _host;
    int _id;
    String _path;
    String _url;

    void LogD(String str) {
        Log.d("netlibDownloader", str);
    }

    public HeadTaskHandler(netlibDownloader netlibdownloader, int r2, String str, String str2, String str3) {
        this._downloader = netlibdownloader;
        this._id = r2;
        this._host = str;
        this._url = str2;
        this._path = str3;
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(int r4, Header[] headerArr, byte[] bArr) {
        boolean zValueOf = false;
        for (Header header : headerArr) {
            if (header.getName().equals(HttpHeaders.ACCEPT_RANGES)) {
                zValueOf = Boolean.valueOf(header.getValue().equals("bytes"));
                break;
            }
        }
        netlibDownloader.setResumingSupport(this._host, zValueOf);
        netlibDownloader.createTask(this._downloader, this._id, this._url, this._path);
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onFailure(int r2, Header[] headerArr, byte[] bArr, Throwable th) {
        String string;
        LogD("onFailure(code:" + r2 + " headers:" + headerArr + " throwable:" + th + " id:" + this._id);
        if (th == null) {
            string = "";
        } else {
            string = th.toString();
        }
        this._downloader.onFinish(this._id, r2, string, null);
    }
}
