package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qq2<T> implements ga3<T>, wu<T>, b51<T> {
    public final um1 a;
    public final /* synthetic */ ga3<T> b;

    /* JADX WARN: Multi-variable type inference failed */
    public qq2(ga3<? extends T> ga3Var, um1 um1Var) {
        this.a = um1Var;
        this.b = ga3Var;
    }

    @Override // defpackage.b51
    public final tz0<T> b(qa0 qa0Var, int i, gs gsVar) {
        return ia3.d(this, qa0Var, i, gsVar);
    }

    @Override // defpackage.ga3, defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<?> x90Var) {
        return this.b.collect(vz0Var, x90Var);
    }
}
