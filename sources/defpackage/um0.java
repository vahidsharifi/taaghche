package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class um0 implements ac2 {
    public final /* synthetic */ vm0 a;
    public final /* synthetic */ uc2 b;
    public final /* synthetic */ tc2 c;

    public um0(vm0 vm0Var, uc2 uc2Var, tc2 tc2Var) {
        this.a = vm0Var;
        this.b = uc2Var;
        this.c = tc2Var;
    }

    @Override // defpackage.ac2
    public final void a() {
        vm0 vm0Var = this.a;
        int id = vm0Var.h().getId();
        int iE = vm0Var.b.g.e();
        xm xmVar = da.e;
        if (xmVar != null) {
            xmVar.c("bd_purchase_inf_click", xmVar.d(id, iE, "Audio"));
        }
        this.a.p(this.b, this.c);
    }
}
