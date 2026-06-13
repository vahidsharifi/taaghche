package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface qa0 {

    public interface a extends qa0 {

        /* JADX INFO: renamed from: qa0$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class C0171a {
            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends a> E a(a aVar, b<E> bVar) {
                kb.f(bVar, "key");
                if (kb.a(aVar.getKey(), bVar)) {
                    return aVar;
                }
                return null;
            }

            public static qa0 b(a aVar, b<?> bVar) {
                kb.f(bVar, "key");
                return kb.a(aVar.getKey(), bVar) ? yp0.a : aVar;
            }

            public static qa0 c(a aVar, qa0 qa0Var) {
                kb.f(qa0Var, "context");
                return qa0Var == yp0.a ? aVar : (qa0) qa0Var.fold(aVar, ra0.a);
            }
        }

        @Override // defpackage.qa0
        <E extends a> E get(b<E> bVar);

        b<?> getKey();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface b<E extends a> {
    }

    <R> R fold(R r, m41<? super R, ? super a, ? extends R> m41Var);

    <E extends a> E get(b<E> bVar);

    qa0 minusKey(b<?> bVar);

    qa0 plus(qa0 qa0Var);
}
