package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class h11<T> extends u<T, T> implements r80<T> {
    public final r80<? super T> c;

    public static final class a<T> extends AtomicLong implements m11<T>, yg3 {
        public final sg3<? super T> a;
        public final r80<? super T> b;
        public yg3 c;
        public boolean d;

        public a(sg3<? super T> sg3Var, r80<? super T> r80Var) {
            this.a = sg3Var;
            this.b = r80Var;
        }

        @Override // defpackage.m11, defpackage.sg3
        public final void a(yg3 yg3Var) {
            if (eh3.b(this.c, yg3Var)) {
                this.c = yg3Var;
                this.a.a(this);
                yg3Var.c(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.sg3
        public final void b(T t) {
            if (this.d) {
                return;
            }
            if (get() != 0) {
                this.a.b(t);
                y53.j(this, 1L);
                return;
            }
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                ic.m(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.yg3
        public final void c(long j) {
            if (eh3.a(j)) {
                y53.a(this, j);
            }
        }

        @Override // defpackage.yg3
        public final void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.sg3
        public final void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.sg3
        public final void onError(Throwable th) {
            if (this.d) {
                j03.b(th);
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }
    }

    public h11(a11<T> a11Var) {
        super(a11Var);
        this.c = this;
    }

    @Override // defpackage.r80
    public final void accept(T t) {
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        this.b.d(new a(sg3Var, this.c));
    }
}
