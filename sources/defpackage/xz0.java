package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xz0 implements tz0<Object> {
    public final /* synthetic */ Object a;

    public xz0(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.tz0
    public final Object collect(vz0<? super Object> vz0Var, x90<? super jq3> x90Var) {
        Object objEmit = vz0Var.emit(this.a, x90Var);
        return objEmit == ya0.COROUTINE_SUSPENDED ? objEmit : jq3.a;
    }
}
