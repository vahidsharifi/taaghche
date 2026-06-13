package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dq3 extends ta0 {
    public static final dq3 a = new dq3();

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        sx3 sx3Var = (sx3) qa0Var.get(sx3.b);
        if (sx3Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        sx3Var.a = true;
    }

    @Override // defpackage.ta0
    public final boolean isDispatchNeeded(qa0 qa0Var) {
        return false;
    }

    @Override // defpackage.ta0
    public final ta0 limitedParallelism(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.ta0
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
