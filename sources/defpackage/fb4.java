package defpackage;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class fb4 extends pd4 {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb4(zzee zzeeVar, String str) {
        super(zzeeVar, true);
        this.g = zzeeVar;
        this.f = str;
    }

    @Override // defpackage.pd4
    public final void a() {
        switch (this.e) {
            case 0:
                ((zzcc) Preconditions.checkNotNull(((zzee) this.g).h)).beginAdUnitExposure((String) this.f, this.b);
                break;
            default:
                ((zzcc) Preconditions.checkNotNull(((qe4) this.g).a.h)).onActivityStarted(ObjectWrapper.wrap((Activity) this.f), this.b);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb4(qe4 qe4Var, Activity activity) {
        super(qe4Var.a, true);
        this.g = qe4Var;
        this.f = activity;
    }
}
