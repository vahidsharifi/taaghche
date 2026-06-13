package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D0<T> {
    private final Im<E0, Integer> a;

    public D0() {
        Im<E0, Integer> im = new Im<>(0);
        im.a(E0.UNDEFINED, 0);
        im.a(E0.APP, 1);
        im.a(E0.SATELLITE, 2);
        im.a(E0.RETAIL, 3);
        this.a = im;
    }

    public final Im<E0, Integer> a() {
        return this.a;
    }

    public abstract boolean a(T t, T t2);
}
