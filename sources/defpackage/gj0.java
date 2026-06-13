package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.mservices.presentation.utils.Delay$apply$1", f = "Delay.kt", l = {9, 10}, m = "invokeSuspend")
public final class gj0 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ y31<x90<? super jq3>, Object> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gj0(long j, y31<? super x90<? super jq3>, ? extends Object> y31Var, x90<? super gj0> x90Var) {
        super(2, x90Var);
        this.c = j;
        this.d = y31Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        gj0 gj0Var = new gj0(this.c, this.d, x90Var);
        gj0Var.b = obj;
        return gj0Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((gj0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        xa0 xa0Var;
        xa0 xa0Var2;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            xa0Var = (xa0) this.b;
            long j = this.c;
            this.b = xa0Var;
            this.a = 1;
            if (fp0.p(j, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xa0Var2 = (xa0) this.b;
                jk2.r(obj);
                ic.c(xa0Var2);
                return jq3.a;
            }
            xa0 xa0Var3 = (xa0) this.b;
            jk2.r(obj);
            xa0Var = xa0Var3;
        }
        y31<x90<? super jq3>, Object> y31Var = this.d;
        this.b = xa0Var;
        this.a = 2;
        if (y31Var.invoke(this) == ya0Var) {
            return ya0Var;
        }
        xa0Var2 = xa0Var;
        ic.c(xa0Var2);
        return jq3.a;
    }
}
