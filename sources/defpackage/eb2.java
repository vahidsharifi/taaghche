package defpackage;

import defpackage.v13;

/* JADX INFO: loaded from: classes2.dex */
public final class eb2<T> extends f0<T, T> {
    public final v13 b;
    public final boolean c;
    public final int d;

    public static final class a<T> extends yk<T> implements lb2<T>, Runnable {
        public final lb2<? super T> a;
        public final v13.c b;
        public final boolean c;
        public final int d;
        public mb3<T> e;
        public sl0 f;
        public Throwable g;
        public volatile boolean h;
        public volatile boolean i;
        public int j;
        public boolean k;

        public a(lb2<? super T> lb2Var, v13.c cVar, boolean z, int i) {
            this.a = lb2Var;
            this.b = cVar;
            this.c = z;
            this.d = i;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            if (vl0.i(this.f, sl0Var)) {
                this.f = sl0Var;
                if (sl0Var instanceof an2) {
                    an2 an2Var = (an2) sl0Var;
                    int iH = an2Var.h();
                    if (iH == 1) {
                        this.j = iH;
                        this.e = an2Var;
                        this.h = true;
                        this.a.a(this);
                        g();
                        return;
                    }
                    if (iH == 2) {
                        this.j = iH;
                        this.e = an2Var;
                        this.a.a(this);
                        return;
                    }
                }
                this.e = new ce3(this.d);
                this.a.a(this);
            }
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            if (this.h) {
                return;
            }
            if (this.j != 2) {
                this.e.offer(t);
            }
            g();
        }

        public final boolean c(boolean z, boolean z2, lb2<? super T> lb2Var) {
            if (this.i) {
                this.e.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.g;
            if (this.c) {
                if (!z2) {
                    return false;
                }
                this.i = true;
                if (th != null) {
                    lb2Var.onError(th);
                } else {
                    lb2Var.onComplete();
                }
                this.b.dispose();
                return true;
            }
            if (th != null) {
                this.i = true;
                this.e.clear();
                lb2Var.onError(th);
                this.b.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.i = true;
            lb2Var.onComplete();
            this.b.dispose();
            return true;
        }

        @Override // defpackage.mb3
        public final void clear() {
            this.e.clear();
        }

        @Override // defpackage.mb3
        public final T d() {
            return this.e.d();
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.i) {
                return;
            }
            this.i = true;
            this.f.dispose();
            this.b.dispose();
            if (this.k || getAndIncrement() != 0) {
                return;
            }
            this.e.clear();
        }

        public final void g() {
            if (getAndIncrement() == 0) {
                this.b.a(this);
            }
        }

        @Override // defpackage.bn2
        public final int h() {
            this.k = true;
            return 2;
        }

        @Override // defpackage.mb3
        public final boolean isEmpty() {
            return this.e.isEmpty();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            g();
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (this.h) {
                j03.b(th);
                return;
            }
            this.g = th;
            this.h = true;
            g();
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
        
            if (r3 != 0) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
        
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                r7 = this;
                boolean r0 = r7.k
                r1 = 1
                if (r0 == 0) goto L4f
                r0 = 1
            L6:
                boolean r2 = r7.i
                if (r2 == 0) goto Lc
                goto L97
            Lc:
                boolean r2 = r7.h
                java.lang.Throwable r3 = r7.g
                boolean r4 = r7.c
                if (r4 != 0) goto L28
                if (r2 == 0) goto L28
                if (r3 == 0) goto L28
                r7.i = r1
                lb2<? super T> r0 = r7.a
                java.lang.Throwable r1 = r7.g
                r0.onError(r1)
                v13$c r0 = r7.b
                r0.dispose()
                goto L97
            L28:
                lb2<? super T> r3 = r7.a
                r4 = 0
                r3.b(r4)
                if (r2 == 0) goto L47
                r7.i = r1
                java.lang.Throwable r0 = r7.g
                if (r0 == 0) goto L3c
                lb2<? super T> r1 = r7.a
                r1.onError(r0)
                goto L41
            L3c:
                lb2<? super T> r0 = r7.a
                r0.onComplete()
            L41:
                v13$c r0 = r7.b
                r0.dispose()
                goto L97
            L47:
                int r0 = -r0
                int r0 = r7.addAndGet(r0)
                if (r0 != 0) goto L6
                goto L97
            L4f:
                mb3<T> r0 = r7.e
                lb2<? super T> r2 = r7.a
                r3 = 1
            L54:
                boolean r4 = r7.h
                boolean r5 = r0.isEmpty()
                boolean r4 = r7.c(r4, r5, r2)
                if (r4 == 0) goto L61
                goto L97
            L61:
                boolean r4 = r7.h
                java.lang.Object r5 = r0.d()     // Catch: java.lang.Throwable -> L81
                if (r5 != 0) goto L6b
                r6 = 1
                goto L6c
            L6b:
                r6 = 0
            L6c:
                boolean r4 = r7.c(r4, r6, r2)
                if (r4 == 0) goto L73
                goto L97
            L73:
                if (r6 == 0) goto L7d
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L54
                goto L97
            L7d:
                r2.b(r5)
                goto L61
            L81:
                r3 = move-exception
                defpackage.ic.m(r3)
                r7.i = r1
                sl0 r1 = r7.f
                r1.dispose()
                r0.clear()
                r2.onError(r3)
                v13$c r0 = r7.b
                r0.dispose()
            L97:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: eb2.a.run():void");
        }
    }

    public eb2(ib2 ib2Var, v13 v13Var, int i) {
        super(ib2Var);
        this.b = v13Var;
        this.c = false;
        this.d = i;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        v13 v13Var = this.b;
        if (v13Var instanceof bn3) {
            ((xa2) this.a).f(lb2Var);
            return;
        }
        v13.c cVarCreateWorker = v13Var.createWorker();
        ((xa2) this.a).f(new a(lb2Var, cVarCreateWorker, this.c, this.d));
    }
}
