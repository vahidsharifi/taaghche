package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class db2<T, U> extends f0<T, U> {
    public final i41<? super T, ? extends U> b;

    public static final class a<T, U> extends wk<T, U> {
        public final i41<? super T, ? extends U> f;

        public a(lb2<? super U> lb2Var, i41<? super T, ? extends U> i41Var) {
            super(lb2Var);
            this.f = i41Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.lb2
        public final void b(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.b(null);
                return;
            }
            try {
                U uApply = this.f.apply(t);
                jk2.o(uApply, "The mapper function returned a null value.");
                this.a.b((Object) uApply);
            } catch (Throwable th) {
                ic.m(th);
                this.b.dispose();
                onError(th);
            }
        }

        @Override // defpackage.mb3
        public final U d() {
            T tD = this.c.d();
            if (tD == null) {
                return null;
            }
            U uApply = this.f.apply(tD);
            jk2.o(uApply, "The mapper function returned a null value.");
            return uApply;
        }

        @Override // defpackage.bn2
        public final int h() {
            return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db2(ib2 ib2Var) {
        super(ib2Var);
        dr drVar = dr.f;
        this.b = drVar;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super U> lb2Var) {
        ((xa2) this.a).f(new a(lb2Var, this.b));
    }
}
