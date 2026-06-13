package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class ga4 extends pd4 {
    public final /* synthetic */ int e;
    public final /* synthetic */ zzee f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ga4(zzee zzeeVar, Object obj, int i) {
        super(zzeeVar, true);
        this.e = i;
        this.f = zzeeVar;
        this.g = obj;
    }

    @Override // defpackage.pd4
    public final void a() {
        switch (this.e) {
            case 0:
                ((zzcc) Preconditions.checkNotNull(this.f.h)).setConditionalUserProperty((Bundle) this.g, this.a);
                break;
            default:
                ((zzcc) Preconditions.checkNotNull(this.f.h)).getAppInstanceId((zzbz) this.g);
                break;
        }
    }

    @Override // defpackage.pd4
    public final void b() {
        switch (this.e) {
            case 1:
                ((zzbz) this.g).zzd(null);
                break;
        }
    }
}
