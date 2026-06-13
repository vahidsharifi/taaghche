package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ub3<T, R> extends ob3<R> {
    public final ac3<? extends T> a;
    public final i41<? super T, ? extends R> b;

    public static final class a<T, R> implements wb3<T> {
        public final wb3<? super R> a;
        public final i41<? super T, ? extends R> b;

        public a(wb3<? super R> wb3Var, i41<? super T, ? extends R> i41Var) {
            this.a = wb3Var;
            this.b = i41Var;
        }

        @Override // defpackage.wb3
        public final void a(sl0 sl0Var) {
            this.a.a(sl0Var);
        }

        @Override // defpackage.wb3
        public final void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.wb3
        public final void onSuccess(T t) {
            try {
                R rApply = this.b.apply(t);
                jk2.o(rApply, "The mapper function returned a null value.");
                this.a.onSuccess(rApply);
            } catch (Throwable th) {
                ic.m(th);
                onError(th);
            }
        }
    }

    public ub3(ac3<? extends T> ac3Var, i41<? super T, ? extends R> i41Var) {
        this.a = ac3Var;
        this.b = i41Var;
    }

    @Override // defpackage.ob3
    public final void b(wb3<? super R> wb3Var) {
        this.a.a(new a(wb3Var, this.b));
    }
}
