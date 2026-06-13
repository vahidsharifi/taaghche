package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.reactive.FlowSubscription", f = "ReactiveFlow.kt", l = {209}, m = "flowProcessing")
public final class y01 extends z90 {
    public z01 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ z01<Object> c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(z01<Object> z01Var, x90<? super y01> x90Var) {
        super(x90Var);
        this.c = z01Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return z01.e0(this.c, this);
    }
}
