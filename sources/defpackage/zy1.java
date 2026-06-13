package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.t0();
                break;
            case 1:
                pp ppVar = (pp) this.b;
                int i2 = pp.R;
                ppVar.getClass();
                jp jpVar = ((dp) obj).a;
                if (jpVar != null) {
                    ppVar.k3(jpVar);
                    ppVar.g3();
                }
                break;
            case 2:
                je jeVar = (je) this.b;
                int i3 = je.r;
                jeVar.getClass();
                if (((q82) obj).a == jeVar.j.getId()) {
                    jeVar.k();
                }
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                int i4 = dk3.s;
                dk3Var.getClass();
                if (((q82) obj).a == dk3Var.k.getId()) {
                    dk3Var.f();
                }
                break;
        }
        return null;
    }
}
