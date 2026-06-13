package defpackage;

import defpackage.v0;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class by1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ by1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                mw1 mw1Var = (mw1) obj;
                if (!mainActivity.c0) {
                    mainActivity.w(mw1Var.a);
                }
                break;
            default:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.getClass();
                v0Var.F = false;
                if (v0Var.isAdded()) {
                    v0Var.R2();
                    v0Var.h.M();
                    v0Var.A = 0;
                    v0Var.s.appbar.scrollTo(0, 0);
                }
                break;
        }
        return null;
    }
}
