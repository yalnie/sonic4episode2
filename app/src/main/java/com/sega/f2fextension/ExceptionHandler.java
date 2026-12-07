package com.sega.f2fextension;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionHandler {
    private static ExceptionHandler instance;

    private ExceptionHandler() {
    }

    public static synchronized ExceptionHandler getInstance() {
        if (instance == null) {
            instance = new ExceptionHandler();
        }
        return instance;
    }

    public void logException(Exception exc, @Nullable String str) {
        Android_Tracking.logException(exc);
    }
}
