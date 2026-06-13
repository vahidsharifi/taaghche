package defpackage;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.readingtime.ui.viewcontroller.ReadingDeskViewController$subscribeDeskResponseObserver$1$1", f = "ReadingDeskViewController.kt", l = {}, m = "invokeSuspend")
public final class qp2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp2(jp2 jp2Var, x90<? super qp2> x90Var) {
        super(1, x90Var);
        this.a = jp2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new qp2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        qp2 qp2Var = (qp2) create(x90Var);
        jq3 jq3Var = jq3.a;
        qp2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        jp2 jp2Var = this.a;
        nk0 nk0Var = jp2Var.j;
        if (nk0Var != null && nk0Var.h) {
            jp2Var.h = jp2Var.j();
            jp2Var.m();
            this.a.i();
            this.a.u();
            this.a.f();
        } else {
            jp2Var.h = jp2Var.j();
            this.a.i();
            this.a.t();
        }
        return jq3.a;
    }
}
