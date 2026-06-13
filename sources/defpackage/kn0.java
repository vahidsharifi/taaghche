package defpackage;

import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public final class kn0 implements qa0 {
    public final Throwable a;
    public final /* synthetic */ qa0 b;

    public kn0(Throwable th, qa0 qa0Var) {
        this.a = th;
        this.b = qa0Var;
    }

    @Override // defpackage.qa0
    public final <R> R fold(R r, m41<? super R, ? super qa0.a, ? extends R> m41Var) {
        return (R) this.b.fold(r, m41Var);
    }

    @Override // defpackage.qa0
    public final <E extends qa0.a> E get(qa0.b<E> bVar) {
        return (E) this.b.get(bVar);
    }

    @Override // defpackage.qa0
    public final qa0 minusKey(qa0.b<?> bVar) {
        return this.b.minusKey(bVar);
    }

    @Override // defpackage.qa0
    public final qa0 plus(qa0 qa0Var) {
        return this.b.plus(qa0Var);
    }
}
