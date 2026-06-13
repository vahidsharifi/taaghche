package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {156}, m = "catchImpl")
public final class f01<T> extends z90 {
    public zs2 a;
    public /* synthetic */ Object b;
    public int c;

    public f01(x90<? super f01> x90Var) {
        super(x90Var);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return jk2.c(null, null, this);
    }
}
