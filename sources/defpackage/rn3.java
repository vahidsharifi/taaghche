package defpackage;

import defpackage.fn3;
import ir.mservices.mybook.transaction.TransactionViewModel;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.transaction.TransactionViewModel$fragmentCreated$1", f = "TransactionViewModel.kt", l = {32}, m = "invokeSuspend")
public final class rn3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ TransactionViewModel b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn3(TransactionViewModel transactionViewModel, x90<? super rn3> x90Var) {
        super(2, x90Var);
        this.b = transactionViewModel;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new rn3(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((rn3) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            pz<fn3> pzVar = this.b.d;
            fn3.a aVar = fn3.a.a;
            this.a = 1;
            if (pzVar.send(aVar, this) == ya0Var) {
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
