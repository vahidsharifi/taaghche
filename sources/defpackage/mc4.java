package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class mc4 extends pd4 {
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ zzbz f;
    public final /* synthetic */ zzee g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc4(zzee zzeeVar, Bundle bundle, zzbz zzbzVar) {
        super(zzeeVar, true);
        this.g = zzeeVar;
        this.e = bundle;
        this.f = zzbzVar;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.g.h)).performAction(this.e, this.f, this.a);
    }

    @Override // defpackage.pd4
    public final void b() {
        this.f.zzd(null);
    }
}
