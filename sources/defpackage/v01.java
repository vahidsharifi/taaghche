package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v01<T> implements vz0 {
    public final /* synthetic */ z01<T> a;

    public v01(z01<T> z01Var) {
        this.a = z01Var;
    }

    @Override // defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        this.a.d.b(t);
        if (z01.e.decrementAndGet(this.a) > 0) {
            l.e(this.a.b);
            return jq3.a;
        }
        z01<T> z01Var = this.a;
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        z01Var.producer = uuVar;
        Object objT = uuVar.t();
        return objT == ya0.COROUTINE_SUSPENDED ? objT : jq3.a;
    }
}
