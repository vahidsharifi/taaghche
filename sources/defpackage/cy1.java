package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cy1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                cf3 cf3Var = (cf3) obj;
                int i = MainActivity.s0;
                mainActivity.getClass();
                try {
                    int i2 = Integer.parseInt(cf3Var.a);
                    jp jpVarP = ((he0) mainActivity.a.c).p(i2);
                    if (jpVarP != null && jpVarP.getPresentFileFilter() == 1) {
                        mainActivity.d.g(i2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                sm smVar = (sm) this.b;
                smVar.getClass();
                if (((rm) obj).a.getId() == smVar.i.getId()) {
                    smVar.a();
                }
                break;
            default:
                dk3 dk3Var = (dk3) this.b;
                int i3 = dk3.s;
                dk3Var.getClass();
                if (((go) obj).a == dk3Var.k.getId()) {
                    dk3Var.f();
                }
                break;
        }
        return null;
        return null;
    }
}
