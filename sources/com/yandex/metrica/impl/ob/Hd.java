package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import defpackage.p12;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Hd {
    public final long a;
    public final boolean b;

    @Nullable
    public final List<Qc> c;

    public Hd(long j, boolean z, @Nullable List<Qc> list) {
        this.a = j;
        this.b = z;
        this.c = list;
    }

    public String toString() {
        StringBuilder sbA = p12.a("WakeupConfig{collectionDuration=");
        sbA.append(this.a);
        sbA.append(", aggressiveRelaunch=");
        sbA.append(this.b);
        sbA.append(", collectionIntervalRanges=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
