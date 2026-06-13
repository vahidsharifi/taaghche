package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                xx2 xx2Var = mainActivity.g;
                xx2Var.getClass();
                if (xx2.b == null) {
                    xx2.b = xx2Var.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
                }
                z6.b(xx2.b, "PREF_IS_RESTRICTED_CONFIGED", false);
                mainActivity.a.b.K(new hz1(mainActivity));
                break;
            case 1:
                je jeVar = (je) this.b;
                int i2 = je.r;
                jeVar.getClass();
                if (((rm) obj).a.getId() == jeVar.j.getId()) {
                    jeVar.k();
                }
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                int i3 = dk3.s;
                dk3Var.getClass();
                if (((rm) obj).a.getId() == dk3Var.k.getId()) {
                    dk3Var.f();
                }
                break;
        }
        return null;
    }
}
