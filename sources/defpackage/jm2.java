package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jm2 implements ac2 {
    public final /* synthetic */ km2 a;
    public final /* synthetic */ uc2 b;
    public final /* synthetic */ tc2 c;

    public jm2(km2 km2Var, uc2 uc2Var, tc2 tc2Var) {
        this.a = km2Var;
        this.b = uc2Var;
        this.c = tc2Var;
    }

    @Override // defpackage.ac2
    public final void a() {
        km2 km2Var = this.a;
        da.g("Audio", km2Var.h().getId(), km2Var.g.e(), km2Var.h().getCurrentPrice(km2Var.h.e()), km2Var.h().getCurrentBeforeOffPrice(km2Var.h.e()), km2Var.g.d().subscriptionRemainingTime > 0);
        this.a.p(this.b, this.c);
    }
}
