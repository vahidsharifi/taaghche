package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Rn<T> implements Sn<T> {

    @NonNull
    private final Sn<T> a;

    public Rn(@NonNull Sn<T> sn, @Nullable T t) {
        this.a = sn;
    }

    @Override // com.yandex.metrica.impl.ob.Sn
    @Nullable
    public T a(@Nullable T t) {
        return t != this.a.a(t) ? "<truncated data was not sent, see METRIKALIB-4568>" : t;
    }
}
