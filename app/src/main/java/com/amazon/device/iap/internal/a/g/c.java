package com.amazon.device.iap.internal.a.g;

/* JADX INFO: compiled from: ResponseReceivedCommandV2.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public c(com.amazon.device.iap.internal.a.c cVar, boolean z) {
        super(cVar, com.amazon.a.a.o.b.V);
        a(com.amazon.a.a.o.b.R, Boolean.valueOf(z));
    }

    @Override // com.amazon.a.a.n.a.h
    public void l() {
        Object objA = j().a().a(com.amazon.a.a.o.b.ac);
        if (objA == null || !Boolean.TRUE.equals(objA)) {
            a(com.amazon.a.a.o.b.S, (Object) false);
        } else {
            a(com.amazon.a.a.o.b.S, (Object) true);
        }
        super.l();
    }
}
