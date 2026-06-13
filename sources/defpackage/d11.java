package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d11<T> extends a11<T> {
    public final xa2<T> b;

    public static final class a<T> implements lb2<T>, yg3 {
        public final sg3<? super T> a;
        public sl0 b;

        public a(sg3<? super T> sg3Var) {
            this.a = sg3Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            this.b = sl0Var;
            this.a.a(this);
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            this.a.b(t);
        }

        @Override // defpackage.yg3
        public final void c(long j) {
        }

        @Override // defpackage.yg3
        public final void cancel() {
            this.b.dispose();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            this.a.onError(th);
        }
    }

    public d11(xa2<T> xa2Var) {
        this.b = xa2Var;
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        this.b.f(new a(sg3Var));
    }
}
