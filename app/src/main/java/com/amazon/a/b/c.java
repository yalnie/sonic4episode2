package com.amazon.a.b;

/* JADX INFO: compiled from: KillUnlicensedApplicationTask.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends com.amazon.a.a.n.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f120a = new com.amazon.a.a.o.c("LicenseKillTask");

    @com.amazon.a.a.k.a
    private com.amazon.a.a.m.c b;

    @com.amazon.a.a.k.a
    private com.amazon.a.a.i.e c;

    @Override // com.amazon.a.a.n.a
    public void a() {
        if (com.amazon.a.a.o.c.f111a) {
            f120a.a("License Kill Task Executing!!!");
        }
        if (b()) {
            f120a.c("license verification succeeded");
            return;
        }
        if (com.amazon.a.a.o.c.f111a) {
            f120a.a("License Kill Task determined app is not licensed, killing app");
        }
        if (m()) {
            n();
        }
        this.c.a((com.amazon.a.a.i.b) new com.amazon.a.a.i.g(c()));
    }

    private boolean b() {
        return this.b.b(com.amazon.a.a.m.c.b);
    }

    private com.amazon.a.a.i.c c() {
        com.amazon.a.a.i.c cVar = (com.amazon.a.a.i.c) this.b.a(com.amazon.a.a.m.c.c);
        if (cVar != null) {
            if (com.amazon.a.a.o.c.f111a) {
                f120a.a("Fetched failure content from store: " + cVar);
            }
            this.b.c(com.amazon.a.a.m.c.c);
            return cVar;
        }
        return e.e;
    }
}
