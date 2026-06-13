package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
public abstract class go<T> {
    public final T a;

    public go(T t) {
        this.a = t;
    }

    public abstract boolean a(go<T> goVar);

    public boolean equals(Object obj) {
        if (obj instanceof go) {
            try {
                return a((go) obj);
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }
}
