package defpackage;

import defpackage.v0;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                gr3 gr3Var = (gr3) obj;
                if (!mainActivity.c0 && !ma0.m(gr3Var.b)) {
                    mainActivity.U(null, mainActivity.getString(R.string.install_desc), mainActivity.getString(R.string.install_message), new w51(mainActivity, gr3Var, 1));
                }
                break;
            case 1:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.getClass();
                if (v0Var.isAdded()) {
                    v0Var.Q2(false);
                }
                break;
            default:
                es1 es1Var = (es1) this.b;
                if (es1Var.P > 0) {
                    es1Var.o3();
                }
                break;
        }
        return null;
    }
}
