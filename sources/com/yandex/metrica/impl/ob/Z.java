package com.yandex.metrica.impl.ob;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Z {

    @NonNull
    private Qm a;

    public Z() {
        this(new Qm());
    }

    public void a() {
        this.a.getClass();
        SystemClock.elapsedRealtime();
    }

    @VisibleForTesting
    public Z(@NonNull Qm qm) {
        this.a = qm;
    }
}
