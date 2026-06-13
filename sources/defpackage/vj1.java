package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vj1 extends z90 {
    public int a;
    public final /* synthetic */ y31 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj1(x90 x90Var, qa0 qa0Var, y31 y31Var) {
        super(x90Var, qa0Var);
        this.b = y31Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.a = 2;
            jk2.r(obj);
            return obj;
        }
        this.a = 1;
        jk2.r(obj);
        kb.d(this.b, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-0>, kotlin.Any?>");
        y31 y31Var = this.b;
        qp3.b(y31Var, 1);
        return y31Var.invoke(this);
    }
}
