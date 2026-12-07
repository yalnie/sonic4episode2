package com.amazon.a.a.o;

import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: WeakHashSet.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<T, Object> f116a = new WeakHashMap<>();

    public void a(T t) {
        this.f116a.put(t, null);
    }

    public boolean a() {
        return this.f116a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.f116a.keySet().iterator();
    }

    public void b(T t) {
        this.f116a.remove(t);
    }

    public int b() {
        return this.f116a.size();
    }

    public String toString() {
        return this.f116a.keySet().toString();
    }
}
