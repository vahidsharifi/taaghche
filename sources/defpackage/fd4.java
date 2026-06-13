package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class fd4 extends pd4 {
    public final /* synthetic */ qd4 e;
    public final /* synthetic */ zzee f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd4(zzee zzeeVar, qd4 qd4Var) {
        super(zzeeVar, true);
        this.f = zzeeVar;
        this.e = qd4Var;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.f.h)).setEventInterceptor(this.e);
    }
}
