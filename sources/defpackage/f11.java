package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f11<T, U> extends u<T, U> {
    public final i41<? super T, ? extends U> c;

    public static final class a<T, U> extends vk<T, U> {
        public final i41<? super T, ? extends U> e;

        public a(v70<? super U> v70Var, i41<? super T, ? extends U> i41Var) {
            super(v70Var);
            this.e = i41Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.sg3
        public final void b(T t) {
            if (this.d) {
                return;
            }
            try {
                U uApply = this.e.apply(t);
                jk2.o(uApply, "The mapper function returned a null value.");
                this.a.b((Object) uApply);
            } catch (Throwable th) {
                ic.m(th);
                this.b.cancel();
                onError(th);
            }
        }

        @Override // defpackage.mb3
        public final U d() {
            T tD = this.c.d();
            if (tD == null) {
                return null;
            }
            U uApply = this.e.apply(tD);
            jk2.o(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public static final class b<T, U> extends xk<T, U> {
        public final i41<? super T, ? extends U> e;

        public b(sg3<? super U> sg3Var, i41<? super T, ? extends U> i41Var) {
            super(sg3Var);
            this.e = i41Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.sg3
        public final void b(T t) {
            if (this.d) {
                return;
            }
            try {
                U uApply = this.e.apply(t);
                jk2.o(uApply, "The mapper function returned a null value.");
                this.a.b((Object) uApply);
            } catch (Throwable th) {
                ic.m(th);
                this.b.cancel();
                onError(th);
            }
        }

        @Override // defpackage.mb3
        public final U d() {
            T tD = this.c.d();
            if (tD == null) {
                return null;
            }
            U uApply = this.e.apply(tD);
            jk2.o(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public f11(a11<T> a11Var, i41<? super T, ? extends U> i41Var) {
        super(a11Var);
        this.c = i41Var;
    }

    @Override // defpackage.a11
    public final void e(sg3<? super U> sg3Var) {
        if (sg3Var instanceof v70) {
            this.b.d(new a((v70) sg3Var, this.c));
        } else {
            this.b.d(new b(sg3Var, this.c));
        }
    }
}
