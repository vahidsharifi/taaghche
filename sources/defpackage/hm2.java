package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hm2 implements ac2 {
    public final /* synthetic */ im2 a;
    public final /* synthetic */ uc2 b;
    public final /* synthetic */ tc2 c;

    public hm2(im2 im2Var, uc2 uc2Var, tc2 tc2Var) {
        this.a = im2Var;
        this.b = uc2Var;
        this.c = tc2Var;
    }

    @Override // defpackage.ac2
    public final void a() {
        im2 im2Var = this.a;
        da.g("Audio", im2Var.h().getId(), im2Var.g.e(), im2Var.h().getCurrentPrice(im2Var.h.e()), im2Var.h().getCurrentBeforeOffPrice(im2Var.h.e()), im2Var.g.d().subscriptionRemainingTime > 0);
        this.a.p(this.b, this.c);
    }
}
