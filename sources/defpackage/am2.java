package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.reactive.PublisherAsFlow$collectSlowPath$2", f = "ReactiveFlow.kt", l = {87}, m = "invokeSuspend")
public final class am2 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ vz0<Object> c;
    public final /* synthetic */ zl2<Object> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am2(vz0<Object> vz0Var, zl2<Object> zl2Var, x90<? super am2> x90Var) {
        super(2, x90Var);
        this.c = vz0Var;
        this.d = zl2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        am2 am2Var = new am2(this.c, this.d, x90Var);
        am2Var.b = obj;
        return am2Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((am2) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            xa0 xa0Var = (xa0) this.b;
            vz0<Object> vz0Var = this.c;
            zl2<Object> zl2Var = this.d;
            cs2<Object> cs2VarI = zl2Var.i(new w90(xa0Var.getCoroutineContext().plus(zl2Var.a)));
            this.a = 1;
            Object objA = yz0.a(vz0Var, cs2VarI, true, this);
            if (objA != obj2) {
                objA = jq3.a;
            }
            if (objA == obj2) {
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
