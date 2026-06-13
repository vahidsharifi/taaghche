package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class I6 {

    @NonNull
    private final Em a;

    @NonNull
    private final K6 b;

    public I6() {
        this(new Em(), new K6());
    }

    @Nullable
    public Long a(@Nullable List<Qc> list) {
        if (U2.b(list)) {
            return null;
        }
        this.b.getClass();
        Qc qc = list.get(Math.min(1, list.size()) - 1);
        long jA = qc.a;
        long j = qc.b;
        if (jA != j) {
            jA = this.a.a(jA, j);
        }
        return Long.valueOf(jA);
    }

    @VisibleForTesting
    public I6(@NonNull Em em, @NonNull K6 k6) {
        this.a = em;
        this.b = k6;
    }
}
