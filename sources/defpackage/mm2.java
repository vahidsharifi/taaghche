package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class mm2 {
    public final MservicesActivity a;
    public final oi3 b;

    public mm2(MservicesActivity mservicesActivity, oi3 oi3Var) {
        kb.f(mservicesActivity, "activity");
        kb.f(oi3Var, "repository");
        this.a = mservicesActivity;
        this.b = oi3Var;
    }

    public final void a(nm2 nm2Var, boolean z, b72<xr3> b72Var) {
        MservicesActivity mservicesActivity = this.a;
        if (mservicesActivity instanceof MainActivity) {
            ((MainActivity) mservicesActivity).i0.getClass();
            this.b.b.g0(nm2Var, z, b72Var);
        }
    }
}
