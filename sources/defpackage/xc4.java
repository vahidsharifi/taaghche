package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class xc4 extends pd4 {
    public final /* synthetic */ zzbz e;
    public final /* synthetic */ int f;
    public final /* synthetic */ zzee g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc4(zzee zzeeVar, zzbz zzbzVar, int i) {
        super(zzeeVar, true);
        this.g = zzeeVar;
        this.e = zzbzVar;
        this.f = i;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.g.h)).getTestFlag(this.e, this.f);
    }

    @Override // defpackage.pd4
    public final void b() {
        this.e.zzd(null);
    }
}
