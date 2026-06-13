package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
abstract class Fn<T> implements Sn<T> {
    private final int a;
    private final String b;

    @NonNull
    public final Lm c;

    public Fn(int i, @NonNull String str, @NonNull Lm lm) {
        this.a = i;
        this.b = str;
        this.c = lm;
    }

    @NonNull
    @VisibleForTesting(otherwise = 3)
    public String a() {
        return this.b;
    }

    @VisibleForTesting(otherwise = 3)
    public int b() {
        return this.a;
    }
}
