package defpackage;

import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchViewModel$addSearchInputHistoryItem$1", f = "SearchViewModel.kt", l = {128}, m = "invokeSuspend")
public final class k53 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ SearchViewModel b;
    public final /* synthetic */ l32 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k53(SearchViewModel searchViewModel, l32 l32Var, x90<? super k53> x90Var) {
        super(2, x90Var);
        this.b = searchViewModel;
        this.c = l32Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new k53(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((k53) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            w43 w43Var = this.b.a;
            h43 map = m32.map(this.c);
            this.a = 1;
            ri0 ri0Var = (ri0) ((ui0) w43Var).c;
            ((fm1) ri0Var.a).getClass();
            Object objK = m80.k(ql0.c, new oi0(ri0Var, map, null), this);
            if (objK != obj2) {
                objK = jq3.a;
            }
            if (objK != obj2) {
                objK = jq3.a;
            }
            if (objK == obj2) {
                return obj2;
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
