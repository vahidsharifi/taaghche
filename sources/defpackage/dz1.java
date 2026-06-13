package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dz1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dz1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.e.p(g1.LoggedOutState());
                break;
            case 1:
                je jeVar = (je) this.b;
                int i2 = je.r;
                jeVar.k();
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                int i3 = dk3.s;
                dk3Var.getClass();
                if (((t82) obj).a == dk3Var.k.getId()) {
                    dk3Var.f();
                }
                break;
        }
        return null;
    }
}
