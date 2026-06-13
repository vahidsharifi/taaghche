package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class wa4 extends pd4 {
    public final /* synthetic */ zzee e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa4(zzee zzeeVar) {
        super(zzeeVar, true);
        this.e = zzeeVar;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.e.h)).resetAnalyticsData(this.a);
    }
}
