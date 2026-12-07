package com.amazon.a.a.n.a.a;

import android.os.DeadObjectException;
import android.os.RemoteException;

/* JADX INFO: compiled from: CommandServiceRemoteException.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends com.amazon.a.a.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f67a = 1;

    public d(RemoteException remoteException) {
        super(a(remoteException));
    }

    private static String a(RemoteException remoteException) {
        if (remoteException instanceof DeadObjectException) {
            return "COMMAND_SERVICE_DEAD_OBJECT_EXCEPTION";
        }
        return "COMMAND_SERVICE_REMOTE_EXCEPTION";
    }
}
