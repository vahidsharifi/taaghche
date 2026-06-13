package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class i11<T> extends u<T, T> {

    public static final class a<T> extends AtomicLong implements m11<T>, yg3 {
        public final sg3<? super T> a;
        public yg3 b;
        public boolean c;

        public a(sg3<? super T> sg3Var) {
            this.a = sg3Var;
        }

        @Override // defpackage.m11, defpackage.sg3
        public final void a(yg3 yg3Var) {
            if (eh3.b(this.b, yg3Var)) {
                this.b = yg3Var;
                this.a.a(this);
                yg3Var.c(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.sg3
        public final void b(T t) {
            if (this.c) {
                return;
            }
            if (get() != 0) {
                this.a.b(t);
                y53.j(this, 1L);
            } else {
                this.b.cancel();
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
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
            this.b.cancel();
        }

        @Override // defpackage.sg3
        public final void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.sg3
        public final void onError(Throwable th) {
            if (this.c) {
                j03.b(th);
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }
    }

    public i11(a11<T> a11Var) {
        super(a11Var);
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        this.b.d(new a(sg3Var));
    }
}
