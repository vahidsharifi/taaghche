package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.search.DefaultSearchInputHistoryLocalDataSource$addInputHistoryItem$2", f = "DefaultSearchInputHistoryLocalDataSource.kt", l = {16}, m = "invokeSuspend")
public final class oi0 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ ri0 b;
    public final /* synthetic */ h43 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi0(ri0 ri0Var, h43 h43Var, x90<? super oi0> x90Var) {
        super(2, x90Var);
        this.b = ri0Var;
        this.c = h43Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new oi0(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((oi0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            cj cjVar = this.b.b;
            h43 h43Var = this.c;
            this.a = 1;
            if (cjVar.b(h43Var, this) == ya0Var) {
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
