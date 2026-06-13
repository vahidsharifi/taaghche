package defpackage;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.readingtime.ui.viewcontroller.ReadingReportViewController$subscribeBookEndedEvent$1$1", f = "ReadingReportViewController.kt", l = {}, m = "invokeSuspend")
public final class bq2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ yp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq2(yp2 yp2Var, x90<? super bq2> x90Var) {
        super(1, x90Var);
        this.a = yp2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new bq2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        bq2 bq2Var = (bq2) create(x90Var);
        jq3 jq3Var = jq3.a;
        bq2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        this.a.e();
        return jq3.a;
    }
}
