package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q00 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ q00(t42 t42Var, int i) {
        this.a = i;
        this.b = t42Var;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                w00 w00Var = (w00) this.b;
                t83 t83Var = (t83) obj;
                int i = w00.a0;
                if (w00Var.isAdded() && t83Var.a == 1116) {
                    boolean z = !ma0.m(t83Var.b) && t83Var.b.equals("gps");
                    w00Var.F = z;
                    if (!z) {
                        w00Var.h.onBackPressed();
                    } else {
                        w00Var.X2(true);
                    }
                }
                break;
            default:
                ((a92) this.b).p.c();
                break;
        }
        return null;
    }
}
