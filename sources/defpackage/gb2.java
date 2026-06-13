package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gb2<T> extends k12<T> {
    public final ib2<T> a;

    public static final class a<T> implements lb2<T>, sl0 {
        public final l12<? super T> a;
        public sl0 b;
        public T c;
        public boolean d;

        public a(l12<? super T> l12Var) {
            this.a = l12Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            if (vl0.i(this.b, sl0Var)) {
                this.b = sl0Var;
                this.a.a(this);
            }
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            if (this.d) {
                return;
            }
            if (this.c == null) {
                this.c = t;
                return;
            }
            this.d = true;
            this.b.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            T t = this.c;
            this.c = null;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (this.d) {
                j03.b(th);
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }
    }

    public gb2(ib2<T> ib2Var) {
        this.a = ib2Var;
    }

    @Override // defpackage.k12
    public final void b(l12<? super T> l12Var) {
        ((xa2) this.a).f(new a(l12Var));
    }
}
