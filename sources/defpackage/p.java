package defpackage;

import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p implements qa0.a {
    private final qa0.b<?> key;

    public p(qa0.b<?> bVar) {
        kb.f(bVar, "key");
        this.key = bVar;
    }

    @Override // defpackage.qa0
    public <R> R fold(R r, m41<? super R, ? super qa0.a, ? extends R> m41Var) {
        kb.f(m41Var, "operation");
        return m41Var.mo4invoke(r, this);
    }

    @Override // qa0.a, defpackage.qa0
    public <E extends qa0.a> E get(qa0.b<E> bVar) {
        return (E) qa0.a.C0171a.a(this, bVar);
    }

    @Override // qa0.a
    public qa0.b<?> getKey() {
        return this.key;
    }

    @Override // defpackage.qa0
    public qa0 minusKey(qa0.b<?> bVar) {
        return qa0.a.C0171a.b(this, bVar);
    }

    @Override // defpackage.qa0
    public qa0 plus(qa0 qa0Var) {
        return qa0.a.C0171a.c(this, qa0Var);
    }
}
