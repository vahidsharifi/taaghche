package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class z00 extends b72<t10> {
    public final /* synthetic */ a10 a;

    public z00(a10 a10Var) {
        this.a = a10Var;
    }

    @Override // defpackage.b72
    public final void a(String str) {
        if (ma0.m(str)) {
            return;
        }
        w00 w00Var = this.a.b;
        int i = w00.a0;
        MservicesActivity mservicesActivity = w00Var.h;
        mservicesActivity.a(str, mservicesActivity.getResources().getString(R.string.ok));
    }

    @Override // defpackage.b72
    public final void b(t10 t10Var) {
        t10 t10Var2 = t10Var;
        if (this.a.b.isAdded()) {
            if (t10Var2.hasPrize) {
                w00 w00Var = this.a.b;
                int i = w00.a0;
                ((MainActivity) w00Var.h).Q0(t10Var2);
            } else {
                if (ma0.m(t10Var2.message)) {
                    return;
                }
                w00 w00Var2 = this.a.b;
                int i2 = w00.a0;
                MservicesActivity mservicesActivity = w00Var2.h;
                mservicesActivity.U(t10Var2.title, t10Var2.message, mservicesActivity.getResources().getString(R.string.show_corner), new lg3(this, 4));
            }
        }
    }
}
