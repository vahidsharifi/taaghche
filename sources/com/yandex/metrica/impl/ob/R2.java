package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class R2 {

    @NonNull
    private final Rm a;

    public R2() {
        this(new Qm());
    }

    private boolean a(long j, long j2, long j3) {
        return j < j2 || j - j2 >= j3;
    }

    public boolean a(long j, long j2, @NonNull String str) {
        return a(this.a.a(), j, j2);
    }

    public boolean b(long j, long j2, @NonNull String str) {
        return a(this.a.b(), j, j2);
    }

    @VisibleForTesting
    public R2(@NonNull Rm rm) {
        this.a = rm;
    }
}
