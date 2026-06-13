package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.libdiff.DefaultLibDiffLocalDataSource$updateLibDiffItem$2", f = "DefaultLibDiffLocalDataSource.kt", l = {17}, m = "invokeSuspend")
public final class ph0 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ qh0 b;
    public final /* synthetic */ ur1 c;
    public final /* synthetic */ rt0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph0(qh0 qh0Var, ur1 ur1Var, rt0 rt0Var, x90<? super ph0> x90Var) {
        super(2, x90Var);
        this.b = qh0Var;
        this.c = ur1Var;
        this.d = rt0Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new ph0(this.b, this.c, this.d, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((ph0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            kq1 kq1Var = this.b.b;
            ur1 ur1Var = this.c;
            rt0 rt0Var = this.d;
            this.a = 1;
            if (((oh0) kq1Var).c(ur1Var, rt0Var, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        return jq3.a;
    }
}
