package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class yb4 extends pd4 {
    public final /* synthetic */ zzbz e;
    public final /* synthetic */ zzee f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb4(zzee zzeeVar, zzbz zzbzVar) {
        super(zzeeVar, true);
        this.f = zzeeVar;
        this.e = zzbzVar;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.f.h)).generateEventId(this.e);
    }

    @Override // defpackage.pd4
    public final void b() {
        this.e.zzd(null);
    }
}
