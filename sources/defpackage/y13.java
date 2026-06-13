package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class y13 extends pu0 {
    public wa0 a;

    public y13(int i, int i2, long j) {
        this.a = new wa0(i, i2, j, "DefaultDispatcher");
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        wa0.x(this.a, runnable, false, 6);
    }

    @Override // defpackage.ta0
    public final void dispatchYield(qa0 qa0Var, Runnable runnable) {
        wa0.x(this.a, runnable, true, 2);
    }
}
