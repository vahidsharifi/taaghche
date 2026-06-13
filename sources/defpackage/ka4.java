package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class ka4 extends pd4 {
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ zzbz g;
    public final /* synthetic */ zzee h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(zzee zzeeVar, String str, String str2, zzbz zzbzVar) {
        super(zzeeVar, true);
        this.h = zzeeVar;
        this.e = str;
        this.f = str2;
        this.g = zzbzVar;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.h.h)).getConditionalUserProperties(this.e, this.f, this.g);
    }

    @Override // defpackage.pd4
    public final void b() {
        this.g.zzd(null);
    }
}
