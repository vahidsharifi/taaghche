package com.yandex.metrica.impl.ob;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class Pm {

    @NonNull
    private final Qm a;

    public Pm() {
        this(new Qm());
    }

    public long a(long j, @NonNull TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long millis = timeUnit.toMillis(j);
        this.a.getClass();
        return timeUnit2.toSeconds(SystemClock.elapsedRealtime() - millis);
    }

    public long b(long j, @NonNull TimeUnit timeUnit) {
        if (j == 0) {
            return 0L;
        }
        return this.a.b() - timeUnit.toSeconds(j);
    }

    public long c(long j, @NonNull TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        this.a.getClass();
        return timeUnit2.toSeconds(System.nanoTime() - timeUnit.toNanos(j));
    }

    @VisibleForTesting
    public Pm(@NonNull Qm qm) {
        this.a = qm;
    }
}
