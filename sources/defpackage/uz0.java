package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uz0<T> implements yl2<T> {
    public final tz0<T> a;
    public final qa0 b;

    /* JADX WARN: Multi-variable type inference failed */
    public uz0(tz0<? extends T> tz0Var, qa0 qa0Var) {
        this.a = tz0Var;
        this.b = qa0Var;
    }

    @Override // defpackage.yl2
    public final void c(sg3<? super T> sg3Var) {
        sg3Var.a(new z01(this.a, sg3Var, this.b));
    }
}
