package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.search.DefaultSearchBookHistoryLocalDataSource$addBookHistoryItem$2", f = "DefaultSearchBookHistoryLocalDataSource.kt", l = {17}, m = "invokeSuspend")
public final class ji0 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ mi0 b;
    public final /* synthetic */ jp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji0(mi0 mi0Var, jp jpVar, x90<? super ji0> x90Var) {
        super(2, x90Var);
        this.b = mi0Var;
        this.c = jpVar;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new ji0(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((ji0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            cj cjVar = this.b.b;
            jp jpVar = this.c;
            this.a = 1;
            if (cjVar.a(jpVar, this) == ya0Var) {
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
