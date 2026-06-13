package defpackage;

import defpackage.fn3;
import ir.mservices.mybook.transaction.TransactionViewModel;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.transaction.TransactionViewModel$onBookClicked$1", f = "TransactionViewModel.kt", l = {85}, m = "invokeSuspend")
public final class tn3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ TransactionViewModel b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn3(TransactionViewModel transactionViewModel, int i, x90<? super tn3> x90Var) {
        super(2, x90Var);
        this.b = transactionViewModel;
        this.c = i;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new tn3(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((tn3) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            pz<fn3> pzVar = this.b.d;
            fn3.b bVar = new fn3.b(this.c);
            this.a = 1;
            if (pzVar.send(bVar, this) == ya0Var) {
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
