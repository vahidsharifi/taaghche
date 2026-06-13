package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class oa4 extends pd4 {
    public final /* synthetic */ int e;
    public final /* synthetic */ zzee f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa4(zzee zzeeVar, Object obj, int i) {
        super(zzeeVar, true);
        this.e = i;
        this.f = zzeeVar;
        this.g = obj;
    }

    @Override // defpackage.pd4
    public final void a() {
        switch (this.e) {
            case 0:
                if (((Boolean) this.g) == null) {
                    ((zzcc) Preconditions.checkNotNull(this.f.h)).clearMeasurementEnabled(this.a);
                } else {
                    ((zzcc) Preconditions.checkNotNull(this.f.h)).setMeasurementEnabled(((Boolean) this.g).booleanValue(), this.a);
                }
                break;
            default:
                ((zzcc) Preconditions.checkNotNull(this.f.h)).registerOnMeasurementEventListener((ud4) this.g);
                break;
        }
    }
}
