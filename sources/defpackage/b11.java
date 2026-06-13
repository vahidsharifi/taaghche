package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class b11<T> extends a11<T> {
    public final k11<T> b;
    public final ai c;

    public static abstract class a<T> extends AtomicLong implements c11<T>, yg3 {
        public final sg3<? super T> a;
        public final h83 b = new h83();

        public a(sg3<? super T> sg3Var) {
            this.a = sg3Var;
        }

        public final void a() {
            if (g()) {
                return;
            }
            try {
                this.a.onComplete();
            } finally {
                vl0.a(this.b);
            }
        }

        @Override // defpackage.yg3
        public final void c(long j) {
            if (eh3.a(j)) {
                y53.a(this, j);
                i();
            }
        }

        @Override // defpackage.yg3
        public final void cancel() {
            vl0.a(this.b);
            j();
        }

        public final boolean d(Throwable th) {
            if (g()) {
                return false;
            }
            try {
                this.a.onError(th);
                vl0.a(this.b);
                return true;
            } catch (Throwable th2) {
                vl0.a(this.b);
                throw th2;
            }
        }

        public final boolean g() {
            return this.b.a();
        }

        public final void h(Throwable th) {
            if (l(th)) {
                return;
            }
            j03.b(th);
        }

        public void i() {
        }

        public void j() {
        }

        public boolean l(Throwable th) {
            return d(th);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public final String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    public static final class b<T> extends a<T> {
        public final ce3<T> c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicInteger f;

        public b(sg3<? super T> sg3Var, int i) {
            super(sg3Var);
            this.c = new ce3<>(i);
            this.f = new AtomicInteger();
        }

        @Override // defpackage.tp0
        public final void b(T t) {
            if (this.e || g()) {
                return;
            }
            if (t == null) {
                h(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.c.offer(t);
                x();
            }
        }

        @Override // b11.a
        public final void i() {
            x();
        }

        @Override // b11.a
        public final void j() {
            if (this.f.getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        @Override // b11.a
        public final boolean l(Throwable th) {
            if (this.e || g()) {
                return false;
            }
            this.d = th;
            this.e = true;
            x();
            return true;
        }

        public final void x() {
            if (this.f.getAndIncrement() != 0) {
                return;
            }
            sg3<? super T> sg3Var = this.a;
            ce3<T> ce3Var = this.c;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (j2 != j) {
                    if (g()) {
                        ce3Var.clear();
                        return;
                    }
                    boolean z = this.e;
                    T tD = ce3Var.d();
                    boolean z2 = tD == null;
                    if (z && z2) {
                        Throwable th = this.d;
                        if (th != null) {
                            d(th);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    sg3Var.b(tD);
                    j2++;
                }
                if (j2 == j) {
                    if (g()) {
                        ce3Var.clear();
                        return;
                    }
                    boolean z3 = this.e;
                    boolean zIsEmpty = ce3Var.isEmpty();
                    if (z3 && zIsEmpty) {
                        Throwable th2 = this.d;
                        if (th2 != null) {
                            d(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    y53.j(this, j2);
                }
                iAddAndGet = this.f.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public static final class c<T> extends g<T> {
        public c(sg3<? super T> sg3Var) {
            super(sg3Var);
        }

        @Override // b11.g
        public final void x() {
        }
    }

    public static final class d<T> extends g<T> {
        public d(sg3<? super T> sg3Var) {
            super(sg3Var);
        }

        @Override // b11.g
        public final void x() {
            h(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    public static final class e<T> extends a<T> {
        public final AtomicReference<T> c;
        public Throwable d;
        public volatile boolean e;
        public final AtomicInteger f;

        public e(sg3<? super T> sg3Var) {
            super(sg3Var);
            this.c = new AtomicReference<>();
            this.f = new AtomicInteger();
        }

        @Override // defpackage.tp0
        public final void b(T t) {
            if (this.e || g()) {
                return;
            }
            if (t == null) {
                h(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.c.set(t);
                x();
            }
        }

        @Override // b11.a
        public final void i() {
            x();
        }

        @Override // b11.a
        public final void j() {
            if (this.f.getAndIncrement() == 0) {
                this.c.lazySet(null);
            }
        }

        @Override // b11.a
        public final boolean l(Throwable th) {
            if (this.e || g()) {
                return false;
            }
            this.d = th;
            this.e = true;
            x();
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
        
            if (r8 != r4) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        
            if (g() == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
        
            r1.lazySet(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0059, code lost:
        
            r4 = r15.e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x005f, code lost:
        
            if (r1.get() != null) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
        
            r10 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0062, code lost:
        
            if (r4 == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
        
            if (r10 == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0066, code lost:
        
            r0 = r15.d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0068, code lost:
        
            if (r0 == null) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
        
            d(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
        
            a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0071, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0074, code lost:
        
            if (r8 == 0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0076, code lost:
        
            defpackage.y53.j(r15, r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0079, code lost:
        
            r3 = r15.f.addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void x() {
            /*
                r15 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r15.f
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                sg3<? super T> r0 = r15.a
                java.util.concurrent.atomic.AtomicReference<T> r1 = r15.c
                r2 = 1
                r3 = 1
            Lf:
                long r4 = r15.get()
                r6 = 0
                r8 = r6
            L16:
                r10 = 0
                r11 = 0
                int r12 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r12 == 0) goto L4b
                boolean r12 = r15.g()
                if (r12 == 0) goto L26
                r1.lazySet(r11)
                return
            L26:
                boolean r12 = r15.e
                java.lang.Object r13 = r1.getAndSet(r11)
                if (r13 != 0) goto L30
                r14 = 1
                goto L31
            L30:
                r14 = 0
            L31:
                if (r12 == 0) goto L41
                if (r14 == 0) goto L41
                java.lang.Throwable r0 = r15.d
                if (r0 == 0) goto L3d
                r15.d(r0)
                goto L40
            L3d:
                r15.a()
            L40:
                return
            L41:
                if (r14 == 0) goto L44
                goto L4b
            L44:
                r0.b(r13)
                r10 = 1
                long r8 = r8 + r10
                goto L16
            L4b:
                int r12 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r12 != 0) goto L72
                boolean r4 = r15.g()
                if (r4 == 0) goto L59
                r1.lazySet(r11)
                return
            L59:
                boolean r4 = r15.e
                java.lang.Object r5 = r1.get()
                if (r5 != 0) goto L62
                r10 = 1
            L62:
                if (r4 == 0) goto L72
                if (r10 == 0) goto L72
                java.lang.Throwable r0 = r15.d
                if (r0 == 0) goto L6e
                r15.d(r0)
                goto L71
            L6e:
                r15.a()
            L71:
                return
            L72:
                int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r4 == 0) goto L79
                defpackage.y53.j(r15, r8)
            L79:
                java.util.concurrent.atomic.AtomicInteger r4 = r15.f
                int r3 = -r3
                int r3 = r4.addAndGet(r3)
                if (r3 != 0) goto Lf
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b11.e.x():void");
        }
    }

    public static final class f<T> extends a<T> {
        public f(sg3<? super T> sg3Var) {
            super(sg3Var);
        }

        @Override // defpackage.tp0
        public final void b(T t) {
            long j;
            if (g()) {
                return;
            }
            if (t == null) {
                h(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            this.a.b(t);
            do {
                j = get();
                if (j == 0) {
                    return;
                }
            } while (!compareAndSet(j, j - 1));
        }
    }

    public static abstract class g<T> extends a<T> {
        public g(sg3<? super T> sg3Var) {
            super(sg3Var);
        }

        @Override // defpackage.tp0
        public final void b(T t) {
            if (g()) {
                return;
            }
            if (t == null) {
                h(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() == 0) {
                x();
            } else {
                this.a.b(t);
                y53.j(this, 1L);
            }
        }

        public abstract void x();
    }

    public b11(k11 k11Var) {
        ai aiVar = ai.LATEST;
        this.b = k11Var;
        this.c = aiVar;
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        int iOrdinal = this.c.ordinal();
        a bVar = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 4 ? new b(sg3Var, a11.a) : new e(sg3Var) : new c(sg3Var) : new d(sg3Var) : new f(sg3Var);
        sg3Var.a(bVar);
        try {
            this.b.a(bVar);
        } catch (Throwable th) {
            ic.m(th);
            bVar.h(th);
        }
    }
}
