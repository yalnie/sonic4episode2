package com.amazon.a.b;

import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LicenseFailurePromptContentMapper.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends com.amazon.a.a.d.b>, c<? extends com.amazon.a.a.d.b>> f122a = new HashMap();

    /* JADX INFO: compiled from: LicenseFailurePromptContentMapper.java */
    private interface c<T extends com.amazon.a.a.d.b> {
        com.amazon.a.a.i.c a(T t);
    }

    /* JADX INFO: compiled from: LicenseFailurePromptContentMapper.java */
    private static final class a implements c<com.amazon.a.a.n.a.a.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<String, com.amazon.a.a.i.c> f124a;

        private a() {
            this.f124a = new HashMap<String, com.amazon.a.a.i.c>() { // from class: com.amazon.a.b.f.a.1
                {
                    put("NO_INTERNET", e.d);
                    put("INVALID_CONTENT_ID", e.e);
                    put("INTERNAL_SERVICE_ERROR", e.f);
                }
            };
        }

        @Override // com.amazon.a.b.f.c
        public com.amazon.a.a.i.c a(com.amazon.a.a.n.a.a.f fVar) {
            com.amazon.a.a.i.c cVar = this.f124a.get(fVar.b());
            return cVar != null ? cVar : e.e;
        }
    }

    /* JADX INFO: compiled from: LicenseFailurePromptContentMapper.java */
    private static final class b implements c<com.amazon.a.b.a.a> {
        private b() {
        }

        @Override // com.amazon.a.b.f.c
        public com.amazon.a.a.i.c a(com.amazon.a.b.a.a aVar) {
            if (aVar.d().a(h.EXPIRATION)) {
                return e.d;
            }
            return e.e;
        }
    }

    public f() {
        if ("Amazon".equals(Build.MANUFACTURER)) {
            a(com.amazon.a.a.n.a.a.c.class, e.b);
        } else {
            a(com.amazon.a.a.n.a.a.c.class, e.f121a);
        }
        a(com.amazon.a.a.n.a.a.b.class, e.b);
        a(com.amazon.a.a.n.a.a.d.class, e.b);
        a(com.amazon.a.a.n.a.a.a.class, e.c);
        a(com.amazon.a.a.n.a.a.f.class, new a());
        a(com.amazon.a.a.n.a.a.g.class, e.e);
        a(com.amazon.a.a.n.a.a.h.class, e.e);
        a(com.amazon.a.b.a.a.class, new b());
        a(com.amazon.a.a.o.b.a.a.class, e.g);
        a(com.amazon.a.a.o.b.a.b.class, e.e);
        a(com.amazon.a.a.o.b.a.c.class, e.e);
    }

    private void a(Class<? extends com.amazon.a.a.d.b> cls, final com.amazon.a.a.i.c cVar) {
        a(cls, new c<com.amazon.a.a.d.b>() { // from class: com.amazon.a.b.f.1
            @Override // com.amazon.a.b.f.c
            public com.amazon.a.a.i.c a(com.amazon.a.a.d.b bVar) {
                return cVar;
            }
        });
    }

    private void a(Class<? extends com.amazon.a.a.d.b> cls, c<? extends com.amazon.a.a.d.b> cVar) {
        com.amazon.a.a.o.a.a.b(this.f122a.containsKey(cls), "mapping exists for type: " + cls);
        this.f122a.put(cls, cVar);
    }

    public com.amazon.a.a.i.c a(com.amazon.a.a.d.b bVar) {
        c<? extends com.amazon.a.a.d.b> cVar = this.f122a.get(bVar.getClass());
        if (cVar == null) {
            return null;
        }
        return cVar.a(bVar);
    }
}
