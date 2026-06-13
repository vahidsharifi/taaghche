package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {216}, m = "invokeSafely$FlowKt__EmittersKt")
public final class b01<T> extends z90 {
    public Throwable a;
    public /* synthetic */ Object b;
    public int c;

    public b01(x90<? super b01> x90Var) {
        super(x90Var);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return vs3.a(null, null, null, this);
    }
}
