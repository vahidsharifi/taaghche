package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class za4 extends pd4 {
    public final /* synthetic */ long e;
    public final /* synthetic */ zzee f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za4(zzee zzeeVar, long j) {
        super(zzeeVar, true);
        this.f = zzeeVar;
        this.e = j;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.f.h)).setSessionTimeoutDuration(this.e);
    }
}
