package defpackage;

import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public final class hq3 implements qa0.a, qa0.b<hq3> {
    public static final hq3 a = new hq3();

    @Override // defpackage.qa0
    public final <R> R fold(R r, m41<? super R, ? super qa0.a, ? extends R> m41Var) {
        kb.f(m41Var, "operation");
        return m41Var.mo4invoke(r, this);
    }

    @Override // qa0.a, defpackage.qa0
    public final <E extends qa0.a> E get(qa0.b<E> bVar) {
        return (E) qa0.a.C0171a.a(this, bVar);
    }

    @Override // qa0.a
    public final qa0.b<?> getKey() {
        return this;
    }

    @Override // defpackage.qa0
    public final qa0 minusKey(qa0.b<?> bVar) {
        return qa0.a.C0171a.b(this, bVar);
    }

    @Override // defpackage.qa0
    public final qa0 plus(qa0 qa0Var) {
        return qa0.a.C0171a.c(this, qa0Var);
    }
}
