package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class sc4 extends pd4 {
    public final /* synthetic */ String e;
    public final /* synthetic */ zzbz f;
    public final /* synthetic */ zzee g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc4(zzee zzeeVar, String str, zzbz zzbzVar) {
        super(zzeeVar, true);
        this.g = zzeeVar;
        this.e = str;
        this.f = zzbzVar;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.g.h)).getMaxUserProperties(this.e, this.f);
    }

    @Override // defpackage.pd4
    public final void b() {
        this.f.zzd(null);
    }
}
