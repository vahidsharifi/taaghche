package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.rxjava2.PagingRx__RxPagingDataKt$insertSeparatorsAsync$1", f = "RxPagingData.kt", l = {77}, m = "invokeSuspend")
public final class oe2 extends xh3 implements o41<Object, Object, x90<Object>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ m41<Object, Object, k12<Object>> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public oe2(m41<Object, Object, ? extends k12<Object>> m41Var, x90<? super oe2> x90Var) {
        super(3, x90Var);
        this.d = m41Var;
    }

    @Override // defpackage.o41
    public final Object invoke(Object obj, Object obj2, x90<Object> x90Var) {
        oe2 oe2Var = new oe2(this.d, x90Var);
        oe2Var.b = obj;
        oe2Var.c = obj2;
        return oe2Var.invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            k12<Object> k12VarMo4invoke = this.d.mo4invoke(this.b, this.c);
            this.b = null;
            this.a = 1;
            uu uuVar = new uu(je0.t(this), 1);
            uuVar.u();
            k12VarMo4invoke.a(new d03(uuVar));
            obj = uuVar.t();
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
