package com.amazon.a.a.h;

/* JADX INFO: compiled from: MetricsManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f34a = new com.amazon.a.a.o.c("MetricsManagerImpl");
    private b b = new b();

    @Override // com.amazon.a.a.h.c
    public synchronized void a(a aVar) {
        if (com.amazon.a.a.o.c.f111a) {
            f34a.a("Recording Metric: " + aVar);
        }
        this.b.a(aVar);
    }

    @Override // com.amazon.a.a.h.c
    public synchronized b a() {
        if (this.b.a()) {
            return this.b;
        }
        b bVar = this.b;
        this.b = new b();
        return bVar;
    }
}
