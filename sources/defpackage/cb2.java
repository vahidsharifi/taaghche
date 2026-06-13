package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cb2<T> extends m60 {
    public final ib2<T> a;

    public static final class a<T> implements lb2<T>, sl0 {
        public final r60 a;
        public sl0 b;

        public a(r60 r60Var) {
            this.a = r60Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            this.b = sl0Var;
            this.a.a(this);
        }

        @Override // defpackage.lb2
        public final void b(T t) {
        }

        @Override // defpackage.sl0
        public final void dispose() {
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

    public cb2(ib2<T> ib2Var) {
        this.a = ib2Var;
    }

    @Override // defpackage.m60
    public final void a(r60 r60Var) {
        ((xa2) this.a).f(new a(r60Var));
    }
}
