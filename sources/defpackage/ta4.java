package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class ta4 extends pd4 {
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ zzee f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta4(zzee zzeeVar, Bundle bundle) {
        super(zzeeVar, true);
        this.f = zzeeVar;
        this.e = bundle;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.f.h)).setConsentThirdParty(this.e, this.a);
    }
}
