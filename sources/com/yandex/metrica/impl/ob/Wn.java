package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Wn extends Vn<String> {
    public Wn(int i, int i2) {
        this(i, new Xn(i2));
    }

    @Override // com.yandex.metrica.impl.ob.Vn
    public int b(@Nullable String str) {
        return O2.c(str).length;
    }

    @VisibleForTesting
    public Wn(int i, @NonNull Xn xn) {
        super(i, xn);
    }
}
