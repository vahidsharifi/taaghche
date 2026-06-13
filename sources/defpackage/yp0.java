package defpackage;

import defpackage.qa0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class yp0 implements qa0, Serializable {
    public static final yp0 a = new yp0();

    private final Object readResolve() {
        return a;
    }

    @Override // defpackage.qa0
    public final <R> R fold(R r, m41<? super R, ? super qa0.a, ? extends R> m41Var) {
        kb.f(m41Var, "operation");
        return r;
    }

    @Override // defpackage.qa0
    public final <E extends qa0.a> E get(qa0.b<E> bVar) {
        kb.f(bVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // defpackage.qa0
    public final qa0 minusKey(qa0.b<?> bVar) {
        kb.f(bVar, "key");
        return this;
    }

    @Override // defpackage.qa0
    public final qa0 plus(qa0 qa0Var) {
        kb.f(qa0Var, "context");
        return qa0Var;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
