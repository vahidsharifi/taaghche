package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class G9 extends K9 {
    private static final Be c = new Be("LAST_SATELLITE_CLIDS_DIAGNOSTICS_SENT_TIME", null);
    private static final Be d = new Be("LAST_PRELOAD_INFO_DIAGNOSTICS_SENT_TIME", null);

    public G9(@NonNull A8 a8) {
        super(a8);
    }

    public long b(long j) {
        return a(c.a(), j);
    }

    public long c(long j) {
        return a(d.a(), j);
    }

    public G9 d(long j) {
        return (G9) b(c.a(), j);
    }

    public G9 e(long j) {
        return (G9) b(d.a(), j);
    }
}
