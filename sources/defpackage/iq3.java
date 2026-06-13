package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class iq3<T> extends l11<T> {
    public final ce3<T> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public Throwable f;
    public final AtomicReference<sg3<? super T>> g;
    public volatile boolean h;
    public final AtomicBoolean i;
    public final zk<T> j;
    public final AtomicLong k;

    public final class a extends zk<T> {
        public a() {
        }

        @Override // defpackage.yg3
        public final void c(long j) {
            if (eh3.a(j)) {
                y53.a(iq3.this.k, j);
                iq3.this.h();
            }
        }

        @Override // defpackage.yg3
        public final void cancel() {
            if (iq3.this.h) {
                return;
            }
            iq3.this.h = true;
            iq3.this.g();
            iq3.this.g.lazySet(null);
            if (iq3.this.j.getAndIncrement() == 0) {
                iq3.this.g.lazySet(null);
                iq3.this.getClass();
                iq3.this.b.clear();
            }
        }

        @Override // defpackage.mb3
        public final void clear() {
            iq3.this.b.clear();
        }

        @Override // defpackage.mb3
        public final T d() {
            return iq3.this.b.d();
        }

        @Override // defpackage.mb3
        public final boolean isEmpty() {
            return iq3.this.b.isEmpty();
        }
    }

    public iq3(int i) {
        jk2.s(i, "capacityHint");
        this.b = new ce3<>(i);
        this.c = new AtomicReference<>(null);
        this.d = true;
        this.g = new AtomicReference<>();
        this.i = new AtomicBoolean();
        this.j = new a();
        this.k = new AtomicLong();
    }

    @Override // defpackage.sg3
    public final void a(yg3 yg3Var) {
        if (this.e || this.h) {
            yg3Var.cancel();
        } else {
            yg3Var.c(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.sg3
    public final void b(T t) {
        if (t == null) {
            throw new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if (this.e || this.h) {
            return;
        }
        this.b.offer(t);
        h();
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        if (this.i.get() || !this.i.compareAndSet(false, true)) {
            IllegalStateException illegalStateException = new IllegalStateException("This processor allows only a single Subscriber");
            sg3Var.a(gq0.a);
            sg3Var.onError(illegalStateException);
        } else {
            sg3Var.a(this.j);
            this.g.set(sg3Var);
            if (this.h) {
                this.g.lazySet(null);
            } else {
                h();
            }
        }
    }

    public final boolean f(boolean z, boolean z2, boolean z3, sg3<? super T> sg3Var, ce3<T> ce3Var) {
        if (this.h) {
            ce3Var.clear();
            this.g.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.f != null) {
            ce3Var.clear();
            this.g.lazySet(null);
            sg3Var.onError(this.f);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.f;
        this.g.lazySet(null);
        if (th != null) {
            sg3Var.onError(th);
        } else {
            sg3Var.onComplete();
        }
        return true;
    }

    public final void g() {
        Runnable andSet = this.c.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    public final void h() {
        long j;
        if (this.j.getAndIncrement() != 0) {
            return;
        }
        sg3<? super T> sg3Var = this.g.get();
        int iAddAndGet = 1;
        while (sg3Var == null) {
            iAddAndGet = this.j.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                sg3Var = this.g.get();
            }
        }
        ce3<T> ce3Var = this.b;
        boolean z = !this.d;
        int iAddAndGet2 = 1;
        do {
            long j2 = this.k.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = j3;
                    break;
                }
                boolean z2 = this.e;
                T tD = ce3Var.d();
                boolean z3 = tD == null;
                j = j3;
                if (f(z, z2, z3, sg3Var, ce3Var)) {
                    return;
                }
                if (z3) {
                    break;
                }
                sg3Var.b(tD);
                j3 = j + 1;
            }
            if (j2 == j && f(z, this.e, ce3Var.isEmpty(), sg3Var, ce3Var)) {
                return;
            }
            if (j != 0 && j2 != Long.MAX_VALUE) {
                this.k.addAndGet(-j);
            }
            iAddAndGet2 = this.j.addAndGet(-iAddAndGet2);
        } while (iAddAndGet2 != 0);
    }

    @Override // defpackage.sg3
    public final void onComplete() {
        if (this.e || this.h) {
            return;
        }
        this.e = true;
        g();
        h();
    }

    @Override // defpackage.sg3
    public final void onError(Throwable th) {
        if (th == null) {
            throw new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if (this.e || this.h) {
            j03.b(th);
            return;
        }
        this.f = th;
        this.e = true;
        g();
        h();
    }
}
