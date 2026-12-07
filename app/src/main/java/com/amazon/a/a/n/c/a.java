package com.amazon.a.a.n.c;

/* JADX INFO: compiled from: AbstractTaskWorkflowAwareTask.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f92a;

    @Override // com.amazon.a.a.n.c.c
    public final void a(b bVar) {
        com.amazon.a.a.o.a.a.a((Object) bVar, "workflow");
        com.amazon.a.a.o.a.a.c(this.f92a, "workflow instance can only be set once");
        this.f92a = bVar;
    }

    protected final boolean m() {
        return this.f92a != null;
    }

    protected final void n() {
        com.amazon.a.a.o.a.a.a(m(), "task is no a workflow child");
        this.f92a.d();
    }
}
