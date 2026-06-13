package defpackage;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzbz;
import com.google.android.gms.internal.measurement.zzcc;

/* JADX INFO: loaded from: classes2.dex */
public final class le4 extends pd4 {
    public final /* synthetic */ Activity e;
    public final /* synthetic */ zzbz f;
    public final /* synthetic */ qe4 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le4(qe4 qe4Var, Activity activity, zzbz zzbzVar) {
        super(qe4Var.a, true);
        this.g = qe4Var;
        this.e = activity;
        this.f = zzbzVar;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.g.a.h)).onActivitySaveInstanceState(ObjectWrapper.wrap(this.e), this.f, this.b);
    }
}
