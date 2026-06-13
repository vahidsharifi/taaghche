package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v73<T> implements vz0<T> {
    public final w63<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public v73(w63<? super T> w63Var) {
        this.a = w63Var;
    }

    @Override // defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        Object objSend = this.a.send(t, x90Var);
        return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
    }
}
