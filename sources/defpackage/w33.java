package defpackage;

import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$isNetworkAvailable$1$1$1", f = "SearchFragment.kt", l = {778}, m = "invokeSuspend")
public final class w33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ NoConnectionLayoutBinding b;
    public final /* synthetic */ o33 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w33(NoConnectionLayoutBinding noConnectionLayoutBinding, o33 o33Var, x90<? super w33> x90Var) {
        super(2, x90Var);
        this.b = noConnectionLayoutBinding;
        this.c = o33Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new w33(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((w33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            this.b.retry.c();
            this.a = 1;
            if (fp0.p(200L, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        if (!wv2.m()) {
            this.b.retry.a();
            return jq3.a;
        }
        o33 o33Var = this.c;
        int i2 = o33.B;
        if (o33Var.U2().f.length() > 0) {
            o33 o33Var2 = this.c;
            o33Var2.c3(o33Var2.U2().f);
        } else {
            this.c.S2(2);
        }
        this.b.retry.a();
        return jq3.a;
    }
}
