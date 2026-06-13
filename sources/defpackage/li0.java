package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.search.DefaultSearchBookHistoryLocalDataSource$getBookHistoryItems$2", f = "DefaultSearchBookHistoryLocalDataSource.kt", l = {23}, m = "invokeSuspend")
public final class li0 extends xh3 implements m41<xa0, x90<? super List<? extends u23>>, Object> {
    public int a;
    public final /* synthetic */ mi0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li0(mi0 mi0Var, x90<? super li0> x90Var) {
        super(2, x90Var);
        this.b = mi0Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new li0(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super List<? extends u23>> x90Var) {
        return ((li0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            cj cjVar = this.b.b;
            this.a = 1;
            obj = cjVar.f(this);
            if (obj == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        return obj;
    }
}
