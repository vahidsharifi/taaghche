package defpackage;

import androidx.paging.CombinedLoadStates;
import androidx.paging.LoadState;
import ir.mservices.mybook.databinding.FragmentTransactionsBinding;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.transaction.TransactionFragment$initView$3", f = "TransactionFragment.kt", l = {108}, m = "invokeSuspend")
public final class jn3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ ln3 b;

    @ie0(c = "ir.mservices.mybook.transaction.TransactionFragment$initView$3$1", f = "TransactionFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<CombinedLoadStates, x90<? super jq3>, Object> {
        public /* synthetic */ Object a;
        public final /* synthetic */ ln3 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ln3 ln3Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = ln3Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.b, x90Var);
            aVar.a = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(CombinedLoadStates combinedLoadStates, x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(combinedLoadStates, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            CombinedLoadStates combinedLoadStates = (CombinedLoadStates) this.a;
            FragmentTransactionsBinding fragmentTransactionsBinding = this.b.q;
            kb.c(fragmentTransactionsBinding);
            fragmentTransactionsBinding.swipeRefreshTransaction.setRefreshing(combinedLoadStates.getRefresh() instanceof LoadState.Loading);
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn3(ln3 ln3Var, x90<? super jn3> x90Var) {
        super(2, x90Var);
        this.b = ln3Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new jn3(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((jn3) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            tz0<CombinedLoadStates> loadStateFlow = this.b.r.getLoadStateFlow();
            a aVar = new a(this.b, null);
            this.a = 1;
            if (jk2.g(loadStateFlow, aVar, this) == ya0Var) {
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
