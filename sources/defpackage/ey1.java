package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ey1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        g1 g1Var;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                df3 df3Var = (df3) obj;
                int i = MainActivity.s0;
                mainActivity.getClass();
                try {
                    g1Var = (g1) new y71().c(df3Var.a, g1.class);
                } catch (Exception e) {
                    e.printStackTrace();
                    g1Var = null;
                }
                if (g1Var != null && wv2.l() && mainActivity.e.d().id == g1Var.id) {
                    mainActivity.e.n(g1Var, true);
                }
                break;
            case 1:
                je jeVar = (je) this.b;
                int i2 = je.r;
                jeVar.getClass();
                if (((go) obj).a == jeVar.j.getId()) {
                    jeVar.k();
                }
                break;
            case 2:
                ((sm) this.b).a();
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                dk3Var.k.getTitle();
                dk3Var.l(dk3Var.k);
                break;
        }
        return null;
    }
}
