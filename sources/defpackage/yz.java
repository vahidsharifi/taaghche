package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yz<T> extends xz<T, T> {
    public yz(tz0 tz0Var, int i, gs gsVar) {
        super(tz0Var, yp0.a, i, gsVar);
    }

    @Override // defpackage.uz
    public final uz<T> f(qa0 qa0Var, int i, gs gsVar) {
        return new yz(this.d, qa0Var, i, gsVar);
    }

    @Override // defpackage.uz
    public final tz0<T> h() {
        return (tz0<T>) this.d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.xz
    public final Object j(vz0<? super T> vz0Var, x90<? super jq3> x90Var) {
        Object objCollect = this.d.collect((vz0<? super S>) vz0Var, x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }

    public yz(tz0<? extends T> tz0Var, qa0 qa0Var, int i, gs gsVar) {
        super(tz0Var, qa0Var, i, gsVar);
    }
}
