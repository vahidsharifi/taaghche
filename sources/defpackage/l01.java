package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {214, 214}, m = "invokeSuspend")
public final class l01 extends xh3 implements o41<vz0<Object>, Object, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ vz0 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ m41<Object, x90<Object>, Object> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l01(m41<Object, ? super x90<Object>, ? extends Object> m41Var, x90<? super l01> x90Var) {
        super(3, x90Var);
        this.d = m41Var;
    }

    @Override // defpackage.o41
    public final Object invoke(vz0<Object> vz0Var, Object obj, x90<? super jq3> x90Var) {
        l01 l01Var = new l01(this.d, x90Var);
        l01Var.b = vz0Var;
        l01Var.c = obj;
        return l01Var.invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        vz0 vz0Var;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            vz0Var = this.b;
            Object obj2 = this.c;
            m41<Object, x90<Object>, Object> m41Var = this.d;
            this.b = vz0Var;
            this.a = 1;
            obj = m41Var.mo4invoke(obj2, this);
            if (obj == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
                return jq3.a;
            }
            vz0Var = this.b;
            jk2.r(obj);
        }
        this.b = null;
        this.a = 2;
        if (vz0Var.emit(obj, this) == ya0Var) {
            return ya0Var;
        }
        return jq3.a;
    }
}
