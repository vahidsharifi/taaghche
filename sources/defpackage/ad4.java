package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class ad4 extends pd4 {
    public final /* synthetic */ boolean e;
    public final /* synthetic */ zzee f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad4(zzee zzeeVar, boolean z) {
        super(zzeeVar, true);
        this.f = zzeeVar;
        this.e = z;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.f.h)).setDataCollectionEnabled(this.e);
    }
}
