package defpackage;

import defpackage.a51;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class g11<T> extends u<T, T> {
    public final int c;
    public final boolean d;
    public final boolean e;
    public final i1 f;

    public static final class a<T> extends zk<T> implements m11<T> {
        public final sg3<? super T> a;
        public final lb3<T> b;
        public final boolean c;
        public final i1 d;
        public yg3 e;
        public volatile boolean f;
        public volatile boolean g;
        public Throwable h;
        public final AtomicLong i = new AtomicLong();

        public a(sg3<? super T> sg3Var, int i, boolean z, boolean z2, i1 i1Var) {
            this.a = sg3Var;
            this.d = i1Var;
            this.c = z2;
            this.b = z ? new ce3<>(i) : new be3<>(i);
        }

        @Override // defpackage.m11, defpackage.sg3
        public final void a(yg3 yg3Var) {
            if (eh3.b(this.e, yg3Var)) {
                this.e = yg3Var;
                this.a.a(this);
                yg3Var.c(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.sg3
        public final void b(T t) {
            if (this.b.offer(t)) {
                i();
                return;
            }
            this.e.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.d.getClass();
            } catch (Throwable th) {
                ic.m(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        }

        @Override // defpackage.yg3
        public final void c(long j) {
            if (eh3.a(j)) {
                y53.a(this.i, j);
                i();
            }
        }

        @Override // defpackage.yg3
        public final void cancel() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.e.cancel();
            if (getAndIncrement() == 0) {
                this.b.clear();
            }
        }

        @Override // defpackage.mb3
        public final void clear() {
            this.b.clear();
        }

        @Override // defpackage.mb3
        public final T d() {
            return this.b.d();
        }

        public final boolean g(boolean z, boolean z2, sg3<? super T> sg3Var) {
            if (this.f) {
                this.b.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.c) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.h;
                if (th != null) {
                    sg3Var.onError(th);
                } else {
                    sg3Var.onComplete();
                }
                return true;
            }
            Throwable th2 = this.h;
            if (th2 != null) {
                this.b.clear();
                sg3Var.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            sg3Var.onComplete();
            return true;
        }

        public final void i() {
            if (getAndIncrement() == 0) {
                lb3<T> lb3Var = this.b;
                sg3<? super T> sg3Var = this.a;
                int iAddAndGet = 1;
                while (!g(this.g, lb3Var.isEmpty(), sg3Var)) {
                    long j = this.i.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.g;
                        T tD = lb3Var.d();
                        boolean z2 = tD == null;
                        if (g(z, z2, sg3Var)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        sg3Var.b(tD);
                        j2++;
                    }
                    if (j2 == j && g(this.g, lb3Var.isEmpty(), sg3Var)) {
                        return;
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.i.addAndGet(-j2);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.mb3
        public final boolean isEmpty() {
            return this.b.isEmpty();
        }

        @Override // defpackage.sg3
        public final void onComplete() {
            this.g = true;
            i();
        }

        @Override // defpackage.sg3
        public final void onError(Throwable th) {
            this.h = th;
            this.g = true;
            i();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g11(a11 a11Var, int i) {
        super(a11Var);
        a51.a aVar = a51.b;
        this.c = i;
        this.d = true;
        this.e = false;
        this.f = aVar;
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        this.b.d(new a(sg3Var, this.c, this.d, this.e, this.f));
    }
}
