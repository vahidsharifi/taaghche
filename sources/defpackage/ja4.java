package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class ja4 extends pd4 {
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Bundle g;
    public final /* synthetic */ zzee h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja4(zzee zzeeVar, String str, String str2, Bundle bundle) {
        super(zzeeVar, true);
        this.h = zzeeVar;
        this.e = str;
        this.f = str2;
        this.g = bundle;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.h.h)).clearConditionalUserProperty(this.e, this.f, this.g);
    }
}
