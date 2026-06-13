package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class hb2<T> extends ob3<T> {
    public final ib2<? extends T> a;

    public static final class a<T> implements lb2<T>, sl0 {
        public final wb3<? super T> a;
        public sl0 b;
        public T c;
        public boolean d;

        public a(wb3 wb3Var) {
            this.a = wb3Var;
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
                t = null;
            }
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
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

    public hb2(ib2 ib2Var) {
        this.a = ib2Var;
    }

    @Override // defpackage.ob3
    public final void b(wb3<? super T> wb3Var) {
        ((xa2) this.a).f(new a(wb3Var));
    }
}
