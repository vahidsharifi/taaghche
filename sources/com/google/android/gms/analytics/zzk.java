package com.google.android.gms.analytics;

import com.google.android.gms.analytics.zzk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class zzk<T extends zzk> {
    public final zzr a;
    public final zzh b;
    public final List<zzi> c;

    @VisibleForTesting
    public zzk(zzr zzrVar, Clock clock) {
        Preconditions.checkNotNull(zzrVar);
        this.a = zzrVar;
        this.c = new ArrayList();
        zzh zzhVar = new zzh(this, clock);
        zzhVar.f = true;
        this.b = zzhVar;
    }

    public void a(zzh zzhVar) {
        throw null;
    }
}
