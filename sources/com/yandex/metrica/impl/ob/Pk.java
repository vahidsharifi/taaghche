package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
class Pk {

    @NonNull
    private final I9 a;
    private long b;

    public Pk(@NonNull I9 i9) {
        this.a = i9;
        this.b = i9.c(-1L);
    }

    public long a() {
        I9 i9 = this.a;
        long j = this.b + 1;
        this.b = j;
        i9.f(j);
        return this.b;
    }
}
