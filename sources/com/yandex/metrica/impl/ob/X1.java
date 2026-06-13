package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.InterfaceC0656qh;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X1<T extends InterfaceC0656qh, S> extends T1<T> {

    @NonNull
    private final S1<S> n;

    public X1(@NonNull S1<S> s1, @NonNull T t) {
        super(t);
        this.n = s1;
    }

    @Nullable
    public S B() {
        return this.n.a(h(), i(), this.g);
    }
}
