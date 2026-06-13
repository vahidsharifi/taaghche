package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h01 implements tz0<Object> {
    public final /* synthetic */ tz0 a;
    public final /* synthetic */ int b;

    public h01(tz0 tz0Var, int i) {
        this.a = tz0Var;
        this.b = i;
    }

    @Override // defpackage.tz0
    public final Object collect(vz0<? super Object> vz0Var, x90<? super jq3> x90Var) {
        Object objCollect = this.a.collect(new i01(new ys2(), this.b, vz0Var), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }
}
