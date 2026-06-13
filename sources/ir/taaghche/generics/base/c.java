package ir.taaghche.generics.base;

import defpackage.t42;
import defpackage.ub2;
import ir.taaghche.generics.base.b;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements b.a {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ MservicesActivity b;

    public c(MservicesActivity mservicesActivity, Runnable runnable) {
        this.b = mservicesActivity;
        this.a = runnable;
    }

    @Override // ir.taaghche.generics.base.b.a
    public final void a(t42 t42Var, boolean z) {
        this.b.O(t42Var);
        this.b.N(t42Var);
        if (z) {
            this.b.i.d(new ub2());
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ir.taaghche.generics.base.b.a
    public final void b() {
    }
}
