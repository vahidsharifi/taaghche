package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xj1 extends z90 {
    public int a;
    public final /* synthetic */ m41 b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj1(x90 x90Var, qa0 qa0Var, m41 m41Var, Object obj) {
        super(x90Var, qa0Var);
        this.b = m41Var;
        this.c = obj;
        kb.d(x90Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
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
        kb.d(this.b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda-1>, kotlin.Any?>");
        m41 m41Var = this.b;
        qp3.b(m41Var, 2);
        return m41Var.mo4invoke(this.c, this);
    }
}
