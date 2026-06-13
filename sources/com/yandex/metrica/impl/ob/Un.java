package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Un {
    private final int a;

    public Un(int i) {
        this.a = i;
    }

    @VisibleForTesting(otherwise = 4)
    public int a() {
        return this.a;
    }

    @NonNull
    public abstract Tn<Object, In> a(@Nullable Object obj);
}
