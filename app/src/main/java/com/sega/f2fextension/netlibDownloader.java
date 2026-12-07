package com.sega.f2fextension;

import com.google.android.vending.expansion.downloader.Constants;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.RequestParams;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.message.BasicHeader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public class netlibDownloader {
    private static HashMap<String, Boolean> _resumingSupport = new HashMap<>();
    private int _countOfMaxProcessingTasks;
    private int _id;
    private String _tempFileNameSufix;
    private AsyncHttpClient _httpClient = new AsyncHttpClient();
    private HashMap _taskMap = new HashMap();
    private Queue<Runnable> _taskQueue = new LinkedList();
    private int _runningTaskCount = 0;

    native void nativeOnFinish(int r1, int r2, int r3, String str, byte[] bArr);

    native void nativeOnProgress(int r1, int r2, long j, long j2, long j3);

    void onProgress(final int r12, final long j, final long j2, final long j3) {
        DownloadTask downloadTask = (DownloadTask) this._taskMap.get(Integer.valueOf(r12));
        if (downloadTask != null) {
            downloadTask.bytesReceived = j;
            downloadTask.totalBytesReceived = j2;
            downloadTask.totalBytesExpected = j3;
        }
        Android_Utils.runOnGLThread(new Runnable() { // from class: com.sega.f2fextension.netlibDownloader.1
            @Override // java.lang.Runnable
            public void run() {
                netlibDownloader netlibdownloader = netlibDownloader.this;
                netlibdownloader.nativeOnProgress(netlibdownloader._id, r12, j, j2, j3);
            }
        });
    }

    public void onStart(int r2) {
        DownloadTask downloadTask = (DownloadTask) this._taskMap.get(Integer.valueOf(r2));
        if (downloadTask != null) {
            downloadTask.resetStatus();
        }
    }

    public void onFinish(final int r9, final int r10, final String str, final byte[] bArr) {
        if (((DownloadTask) this._taskMap.get(Integer.valueOf(r9))) == null) {
            return;
        }
        this._taskMap.remove(Integer.valueOf(r9));
        Android_Utils.runOnGLThread(new Runnable() { // from class: com.sega.f2fextension.netlibDownloader.2
            @Override // java.lang.Runnable
            public void run() {
                netlibDownloader netlibdownloader = netlibDownloader.this;
                netlibdownloader.nativeOnFinish(netlibdownloader._id, r9, r10, str, bArr);
            }
        });
    }

    public static void setResumingSupport(String str, Boolean bool) {
        _resumingSupport.put(str, bool);
    }

    public static netlibDownloader createDownloader(int r2, int r3, String str, int r5) {
        netlibDownloader netlibdownloader = new netlibDownloader();
        netlibdownloader._id = r2;
        netlibdownloader._httpClient.setEnableRedirects(true);
        if (r3 > 0) {
            netlibdownloader._httpClient.setTimeout(r3 * 1000);
        }
        AsyncHttpClient.allowRetryExceptionClass(SSLException.class);
        netlibdownloader._tempFileNameSufix = str;
        netlibdownloader._countOfMaxProcessingTasks = r5;
        return netlibdownloader;
    }

    public static void createTask(final netlibDownloader netlibdownloader, final int r2, final String str, final String str2) {
        netlibdownloader.enqueueTask(new Runnable() { // from class: com.sega.f2fextension.netlibDownloader.3
            @Override // java.lang.Runnable
            public void run() {
                Header[] headerArr;
                DownloadTask downloadTask = new DownloadTask();
                if (str2.length() == 0) {
                    downloadTask.handler = new DataTaskHandler(netlibdownloader, r2);
                    downloadTask.handle = netlibdownloader._httpClient.get(Android_Utils.getActivity(), str, downloadTask.handler);
                }
                if (str2.length() != 0) {
                    try {
                        String host = new URI(str).getHost();
                        if (host.startsWith("www.")) {
                            host = host.substring(4);
                        }
                        String str3 = host;
                        Boolean bool = false;
                        Boolean bool2 = true;
                        if (netlibDownloader._resumingSupport.containsKey(str3)) {
                            bool = (Boolean) netlibDownloader._resumingSupport.get(str3);
                            bool2 = false;
                        }
                        if (!bool2.booleanValue()) {
                            File file = new File(str2 + netlibdownloader._tempFileNameSufix);
                            if (!file.isDirectory()) {
                                File parentFile = file.getParentFile();
                                if (parentFile.isDirectory() || parentFile.mkdirs()) {
                                    File file2 = new File(str2);
                                    if (!file.isDirectory()) {
                                        downloadTask.handler = new FileTaskHandler(netlibdownloader, r2, file, file2);
                                        long length = file.length();
                                        if (!bool.booleanValue() || length <= 0) {
                                            if (length > 0) {
                                                try {
                                                    PrintWriter printWriter = new PrintWriter(file);
                                                    printWriter.print("");
                                                    printWriter.close();
                                                } catch (FileNotFoundException unused) {
                                                }
                                            }
                                            headerArr = null;
                                        } else {
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(new BasicHeader("Range", "bytes=" + length + Constants.FILENAME_SEQUENCE_SEPARATOR));
                                            headerArr = (Header[]) arrayList.toArray(new Header[arrayList.size()]);
                                        }
                                        downloadTask.handle = netlibdownloader._httpClient.get(Android_Utils.getActivity(), str, headerArr, (RequestParams) null, downloadTask.handler);
                                    }
                                }
                            }
                        } else {
                            downloadTask.handler = new HeadTaskHandler(netlibdownloader, r2, str3, str, str2);
                            downloadTask.handle = netlibdownloader._httpClient.head(Android_Utils.getActivity(), str, null, null, downloadTask.handler);
                        }
                    } catch (URISyntaxException unused2) {
                    }
                }
                if (downloadTask.handle != null) {
                    netlibdownloader._taskMap.put(Integer.valueOf(r2), downloadTask);
                    return;
                }
                final String str4 = "Can't create DownloadTask for " + str;
                Android_Utils.runOnGLThread(new Runnable() { // from class: com.sega.f2fextension.netlibDownloader.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        netlibdownloader.nativeOnFinish(netlibdownloader._id, r2, 0, str4, null);
                    }
                });
            }
        });
    }

    public static void cancelAllRequests(netlibDownloader netlibdownloader) {
        Android_Utils.getActivity().runOnUiThread(new Runnable() { // from class: com.sega.f2fextension.netlibDownloader.4
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = netlibDownloader.this._taskMap.entrySet().iterator();
                while (it.hasNext()) {
                    DownloadTask downloadTask = (DownloadTask) ((Map.Entry) it.next()).getValue();
                    if (downloadTask.handle != null) {
                        downloadTask.handle.cancel(true);
                    }
                }
            }
        });
    }

    public void enqueueTask(Runnable runnable) {
        synchronized (this._taskQueue) {
            if (this._runningTaskCount < this._countOfMaxProcessingTasks) {
                Android_Utils.getActivity().runOnUiThread(runnable);
                this._runningTaskCount++;
            } else {
                this._taskQueue.add(runnable);
            }
        }
    }

    public void runNextTaskIfExists() {
        synchronized (this._taskQueue) {
            Runnable runnablePoll = this._taskQueue.poll();
            if (runnablePoll != null) {
                Android_Utils.getActivity().runOnUiThread(runnablePoll);
            } else {
                this._runningTaskCount--;
            }
        }
    }
}
