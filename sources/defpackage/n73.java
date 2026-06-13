package defpackage;

import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class n73<E> extends m73<E> {
    public final y31<E, jq3> f;

    /* JADX WARN: Multi-variable type inference failed */
    public n73(E e, tu<? super jq3> tuVar, y31<? super E, jq3> y31Var) {
        super(e, tuVar);
        this.f = y31Var;
    }

    @Override // defpackage.av1
    public final boolean o() {
        if (!super.o()) {
            return false;
        }
        v();
        return true;
    }

    @Override // defpackage.s63
    public final void v() {
        y31<E, jq3> y31Var = this.f;
        E e = this.d;
        qa0 context = this.e.getContext();
        UndeliveredElementException undeliveredElementExceptionA = b50.a(y31Var, e, null);
        if (undeliveredElementExceptionA != null) {
            y53.g(context, undeliveredElementExceptionA);
        }
    }
}
