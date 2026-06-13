package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class m73<E> extends s63 {
    public final E d;
    public final tu<jq3> e;

    /* JADX WARN: Multi-variable type inference failed */
    public m73(E e, tu<? super jq3> tuVar) {
        this.d = e;
        this.e = tuVar;
    }

    @Override // defpackage.s63
    public final void r() {
        this.e.d();
    }

    @Override // defpackage.s63
    public final E s() {
        return this.d;
    }

    @Override // defpackage.s63
    public final void t(n40<?> n40Var) {
        this.e.resumeWith(jk2.k(n40Var.x()));
    }

    @Override // defpackage.av1
    public final String toString() {
        return getClass().getSimpleName() + '@' + je0.s(this) + '(' + this.d + ')';
    }

    @Override // defpackage.s63
    public final di3 u() {
        if (this.e.b(jq3.a, null) == null) {
            return null;
        }
        return vs3.a;
    }
}
