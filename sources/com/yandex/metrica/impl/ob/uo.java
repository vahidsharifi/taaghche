package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.ValidationException;

/* JADX INFO: loaded from: classes2.dex */
public class uo<T> implements xo<T> {

    @NonNull
    private final xo<T> a;

    public uo(@NonNull xo<T> xoVar) {
        this.a = xoVar;
    }

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable T t) {
        vo voVarA = this.a.a(t);
        if (voVarA.b()) {
            return voVarA;
        }
        throw new ValidationException(voVarA.a());
    }
}
