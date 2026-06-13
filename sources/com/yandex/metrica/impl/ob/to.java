package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class to<T> implements xo<T> {

    @NonNull
    private final String a;

    public to(@NonNull String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable T t) {
        if (t != null) {
            return vo.a(this);
        }
        return vo.a(this, this.a + " is null.");
    }
}
