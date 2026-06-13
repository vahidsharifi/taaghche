package defpackage;

import androidx.lifecycle.ViewModelKt;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import ir.mservices.mybook.transaction.TransactionViewModel;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.transaction.TransactionViewModel$getTransactions$1", f = "TransactionViewModel.kt", l = {79}, m = "invokeSuspend")
public final class sn3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ TransactionViewModel b;

    @ie0(c = "ir.mservices.mybook.transaction.TransactionViewModel$getTransactions$1$1", f = "TransactionViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<PagingData<cn3>, x90<? super jq3>, Object> {
        public /* synthetic */ Object a;
        public final /* synthetic */ TransactionViewModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TransactionViewModel transactionViewModel, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = transactionViewModel;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.b, x90Var);
            aVar.a = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(PagingData<cn3> pagingData, x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(pagingData, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            this.b.f.setValue((PagingData) this.a);
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn3(TransactionViewModel transactionViewModel, x90<? super sn3> x90Var) {
        super(2, x90Var);
        this.b = transactionViewModel;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new sn3(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((sn3) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            bi0 bi0Var = (bi0) ((il2) this.b.c.a);
            bi0Var.getClass();
            tz0 tz0VarCachedIn = CachedPagingDataKt.cachedIn(new Pager(new PagingConfig(5, 0, false, 0, 0, 0, 58, null), null, new ai0(bi0Var), 2, null).getFlow(), ViewModelKt.getViewModelScope(this.b));
            a aVar = new a(this.b, null);
            this.a = 1;
            if (jk2.g(tz0VarCachedIn, aVar, this) == ya0Var) {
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
