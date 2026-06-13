package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0744u6 {

    @NonNull
    private final J8 a;

    public C0744u6(@NonNull J8 j8) {
        this.a = j8;
    }

    public long a() {
        long jH = this.a.h();
        long j = jH >= 10000000000L ? 1 + jH : 10000000000L;
        this.a.a(j);
        return j;
    }
}
