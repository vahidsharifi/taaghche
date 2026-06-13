package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
public final class wa0 implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    public final int a;
    public final int b;
    public final long c;
    public volatile /* synthetic */ long controlState;
    public final String d;
    public final u61 e;
    public final u61 f;
    public final vw2<a> g;
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final di3 k = new di3("NOT_IN_STACK");
    public static final /* synthetic */ AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(wa0.class, "parkedWorkersStack");
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(wa0.class, "controlState");
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(wa0.class, "_isTerminated");

    public final class a extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
        public final ix3 a;
        public int b;
        public long c;
        public long d;
        public int e;
        public boolean f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        public volatile /* synthetic */ int workerCtl;

        public a(int i) {
            setDaemon(true);
            this.a = new ix3();
            this.b = 4;
            this.workerCtl = 0;
            this.nextParkedWorker = wa0.k;
            this.e = ko2.a.a();
            f(i);
        }

        public final oj3 a(boolean z) {
            boolean z2;
            oj3 oj3VarD;
            oj3 oj3VarE;
            oj3 oj3VarE2;
            boolean z3;
            if (this.b == 1) {
                z2 = true;
            } else {
                wa0 wa0Var = wa0.this;
                while (true) {
                    long j = wa0Var.controlState;
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        z3 = false;
                        break;
                    }
                    if (wa0.i.compareAndSet(wa0Var, j, j - 4398046511104L)) {
                        z3 = true;
                        break;
                    }
                }
                if (z3) {
                    this.b = 1;
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (!z2) {
                if (!z || (oj3VarD = this.a.d()) == null) {
                    oj3VarD = wa0.this.f.d();
                }
                return oj3VarD == null ? i(true) : oj3VarD;
            }
            if (z) {
                boolean z4 = d(wa0.this.a * 2) == 0;
                if (z4 && (oj3VarE2 = e()) != null) {
                    return oj3VarE2;
                }
                oj3 oj3VarD2 = this.a.d();
                if (oj3VarD2 != null) {
                    return oj3VarD2;
                }
                if (!z4 && (oj3VarE = e()) != null) {
                    return oj3VarE;
                }
            } else {
                oj3 oj3VarE3 = e();
                if (oj3VarE3 != null) {
                    return oj3VarE3;
                }
            }
            return i(false);
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i) {
            int i2 = this.e;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.e = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final oj3 e() {
            if (d(2) == 0) {
                oj3 oj3VarD = wa0.this.e.d();
                return oj3VarD != null ? oj3VarD : wa0.this.f.d();
            }
            oj3 oj3VarD2 = wa0.this.f.d();
            return oj3VarD2 != null ? oj3VarD2 : wa0.this.e.d();
        }

        public final void f(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(wa0.this.d);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(int i) {
            int i2 = this.b;
            boolean z = i2 == 1;
            if (z) {
                wa0.i.addAndGet(wa0.this, 4398046511104L);
            }
            if (i2 != i) {
                this.b = i;
            }
            return z;
        }

        public final oj3 i(boolean z) {
            long jG;
            int i = (int) (wa0.this.controlState & 2097151);
            if (i < 2) {
                return null;
            }
            int iD = d(i);
            wa0 wa0Var = wa0.this;
            long jMin = Long.MAX_VALUE;
            for (int i2 = 0; i2 < i; i2++) {
                iD++;
                if (iD > i) {
                    iD = 1;
                }
                a aVarB = wa0Var.g.b(iD);
                if (aVarB != null && aVarB != this) {
                    if (z) {
                        jG = this.a.f(aVarB.a);
                    } else {
                        ix3 ix3Var = this.a;
                        ix3 ix3Var2 = aVarB.a;
                        ix3Var.getClass();
                        oj3 oj3VarE = ix3Var2.e();
                        if (oj3VarE != null) {
                            ix3Var.a(oj3VarE, false);
                            jG = -1;
                        } else {
                            jG = ix3Var.g(ix3Var2, false);
                        }
                    }
                    if (jG == -1) {
                        return this.a.d();
                    }
                    if (jG > 0) {
                        jMin = Math.min(jMin, jG);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.d = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            loop0: while (true) {
                boolean z = false;
                while (!wa0.this.isTerminated() && this.b != 5) {
                    oj3 oj3VarA = a(this.f);
                    if (oj3VarA != null) {
                        this.d = 0L;
                        int iB = oj3VarA.b.b();
                        this.c = 0L;
                        if (this.b == 3) {
                            this.b = 2;
                        }
                        if (iB != 0 && h(2)) {
                            wa0 wa0Var = wa0.this;
                            if (!wa0Var.R() && !wa0Var.N(wa0Var.controlState)) {
                                wa0Var.R();
                            }
                        }
                        wa0.this.getClass();
                        try {
                            oj3VarA.run();
                        } finally {
                        }
                        if (iB != 0) {
                            wa0.i.addAndGet(wa0.this, -2097152L);
                            if (this.b != 5) {
                                this.b = 4;
                            }
                        }
                    } else {
                        this.f = false;
                        if (this.d == 0) {
                            if (this.nextParkedWorker != wa0.k) {
                                this.workerCtl = -1;
                                while (true) {
                                    if (!(this.nextParkedWorker != wa0.k) || this.workerCtl != -1 || wa0.this.isTerminated() || this.b == 5) {
                                        break;
                                    }
                                    h(3);
                                    Thread.interrupted();
                                    if (this.c == 0) {
                                        this.c = System.nanoTime() + wa0.this.c;
                                    }
                                    LockSupport.parkNanos(wa0.this.c);
                                    if (System.nanoTime() - this.c >= 0) {
                                        this.c = 0L;
                                        wa0 wa0Var2 = wa0.this;
                                        synchronized (wa0Var2.g) {
                                            if (!wa0Var2.isTerminated()) {
                                                if (((int) (wa0Var2.controlState & 2097151)) > wa0Var2.a) {
                                                    if (h.compareAndSet(this, -1, 1)) {
                                                        int i = this.indexInArray;
                                                        f(0);
                                                        wa0Var2.I(this, i, 0);
                                                        int andDecrement = (int) (2097151 & wa0.i.getAndDecrement(wa0Var2));
                                                        if (andDecrement != i) {
                                                            a aVarB = wa0Var2.g.b(andDecrement);
                                                            kb.c(aVarB);
                                                            a aVar = aVarB;
                                                            wa0Var2.g.c(i, aVar);
                                                            aVar.f(i);
                                                            wa0Var2.I(aVar, andDecrement, i);
                                                        }
                                                        wa0Var2.g.c(andDecrement, null);
                                                        this.b = 5;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                wa0.this.E(this);
                            }
                        } else if (z) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.d);
                            this.d = 0L;
                        } else {
                            z = true;
                        }
                    }
                }
                break loop0;
            }
            h(5);
        }
    }

    public wa0(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException(it1.a("Core pool size ", i2, " should be at least 1").toString());
        }
        if (!(i3 >= i2)) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        }
        if (!(i3 <= 2097150)) {
            throw new IllegalArgumentException(it1.a("Max pool size ", i3, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j2 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.e = new u61();
        this.f = new u61();
        this.parkedWorkersStack = 0L;
        this.g = new vw2<>(i2 + 1);
        this.controlState = ((long) i2) << 42;
        this._isTerminated = 0;
    }

    public static /* synthetic */ void x(wa0 wa0Var, Runnable runnable, boolean z, int i2) {
        qj3 qj3Var = (i2 & 2) != 0 ? sj3.f : null;
        if ((i2 & 4) != 0) {
            z = false;
        }
        wa0Var.g(runnable, qj3Var, z);
    }

    public final boolean E(a aVar) {
        long j2;
        int iB;
        if (aVar.c() != k) {
            return false;
        }
        do {
            j2 = this.parkedWorkersStack;
            iB = aVar.b();
            aVar.g(this.g.b((int) (2097151 & j2)));
        } while (!h.compareAndSet(this, j2, ((2097152 + j2) & (-2097152)) | ((long) iB)));
        return true;
    }

    public final void I(a aVar, int i2, int i3) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int iY = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iY == i2) {
                iY = i3 == 0 ? y(aVar) : i3;
            }
            if (iY >= 0 && h.compareAndSet(this, j2, j3 | ((long) iY))) {
                return;
            }
        }
    }

    public final boolean N(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 < this.a) {
            int iA = a();
            if (iA == 1 && this.a > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R() {
        while (true) {
            long j2 = this.parkedWorkersStack;
            a aVarB = this.g.b((int) (2097151 & j2));
            if (aVarB == null) {
                aVarB = null;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                int iY = y(aVarB);
                if (iY >= 0 && h.compareAndSet(this, j2, ((long) iY) | j3)) {
                    aVarB.g(k);
                }
            }
            if (aVarB == null) {
                return false;
            }
            if (a.h.compareAndSet(aVarB, -1, 0)) {
                LockSupport.unpark(aVarB);
                return true;
            }
        }
    }

    public final int a() {
        synchronized (this.g) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i2 = (int) (j2 & 2097151);
            int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 >= this.a) {
                return 0;
            }
            if (i2 >= this.b) {
                return 0;
            }
            int i4 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i4 > 0 && this.g.b(i4) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            a aVar = new a(i4);
            this.g.c(i4, aVar);
            if (!(i4 == ((int) (2097151 & i.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            aVar.start();
            return i3 + 1;
        }
    }

    public final a b() {
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !kb.a(wa0.this, this)) {
            return null;
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.wa0.j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r9, r1, r2)
            if (r0 != 0) goto Lc
            goto L94
        Lc:
            wa0$a r0 = r9.b()
            vw2<wa0$a> r3 = r9.g
            monitor-enter(r3)
            long r4 = r9.controlState     // Catch: java.lang.Throwable -> La8
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r3)
            if (r2 > r5) goto L62
            r3 = 1
        L1e:
            vw2<wa0$a> r4 = r9.g
            java.lang.Object r4 = r4.b(r3)
            defpackage.kb.c(r4)
            wa0$a r4 = (wa0.a) r4
            if (r4 == r0) goto L5d
        L2b:
            boolean r6 = r4.isAlive()
            if (r6 == 0) goto L3a
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r6 = 10000(0x2710, double:4.9407E-320)
            r4.join(r6)
            goto L2b
        L3a:
            ix3 r4 = r4.a
            u61 r6 = r9.f
            r4.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.ix3.b
            r8 = 0
            java.lang.Object r7 = r7.getAndSet(r4, r8)
            oj3 r7 = (defpackage.oj3) r7
            if (r7 == 0) goto L4f
            r6.a(r7)
        L4f:
            oj3 r7 = r4.e()
            if (r7 != 0) goto L57
            r7 = 0
            goto L5b
        L57:
            r6.a(r7)
            r7 = 1
        L5b:
            if (r7 != 0) goto L4f
        L5d:
            if (r3 == r5) goto L62
            int r3 = r3 + 1
            goto L1e
        L62:
            u61 r1 = r9.f
            r1.b()
            u61 r1 = r9.e
            r1.b()
        L6c:
            if (r0 == 0) goto L74
            oj3 r1 = r0.a(r2)
            if (r1 != 0) goto L95
        L74:
            u61 r1 = r9.e
            java.lang.Object r1 = r1.d()
            oj3 r1 = (defpackage.oj3) r1
            if (r1 != 0) goto L95
            u61 r1 = r9.f
            java.lang.Object r1 = r1.d()
            oj3 r1 = (defpackage.oj3) r1
            if (r1 != 0) goto L95
            if (r0 == 0) goto L8e
            r1 = 5
            r0.h(r1)
        L8e:
            r0 = 0
            r9.parkedWorkersStack = r0
            r9.controlState = r0
        L94:
            return
        L95:
            r1.run()     // Catch: java.lang.Throwable -> L99
            goto L6c
        L99:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> La6
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()     // Catch: java.lang.Throwable -> La6
            r4.uncaughtException(r3, r1)     // Catch: java.lang.Throwable -> La6
            goto L6c
        La6:
            r0 = move-exception
            throw r0
        La8:
            r0 = move-exception
            monitor-exit(r3)
            goto Lac
        Lab:
            throw r0
        Lac:
            goto Lab
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa0.close():void");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        x(this, runnable, false, 6);
    }

    public final void g(Runnable runnable, pj3 pj3Var, boolean z) {
        oj3 rj3Var;
        oj3 oj3VarA;
        sj3.e.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof oj3) {
            rj3Var = (oj3) runnable;
            rj3Var.a = jNanoTime;
            rj3Var.b = pj3Var;
        } else {
            rj3Var = new rj3(runnable, jNanoTime, pj3Var);
        }
        a aVarB = b();
        if (aVarB == null || aVarB.b == 5 || (rj3Var.b.b() == 0 && aVarB.b == 2)) {
            oj3VarA = rj3Var;
        } else {
            aVarB.f = true;
            oj3VarA = aVarB.a.a(rj3Var, z);
        }
        if (oj3VarA != null) {
            if (!(oj3VarA.b.b() == 1 ? this.f.a(oj3VarA) : this.e.a(oj3VarA))) {
                throw new RejectedExecutionException(h0.a(new StringBuilder(), this.d, " was terminated"));
            }
        }
        boolean z2 = z && aVarB != null;
        if (rj3Var.b.b() == 0) {
            if (z2 || R() || N(this.controlState)) {
                return;
            }
            R();
            return;
        }
        long jAddAndGet = i.addAndGet(this, 2097152L);
        if (z2 || R() || N(jAddAndGet)) {
            return;
        }
        R();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.g.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            a aVarB = this.g.b(i7);
            if (aVarB != null) {
                int iC = aVarB.a.c();
                int iB = t6.b(aVarB.b);
                if (iB == 0) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iC);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iB == 1) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iC);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iB == 2) {
                    i4++;
                } else if (iB == 3) {
                    i5++;
                    if (iC > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iC);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iB == 4) {
                    i6++;
                }
            }
        }
        long j2 = this.controlState;
        return this.d + '@' + je0.s(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final int y(a aVar) {
        Object objC = aVar.c();
        while (objC != k) {
            if (objC == null) {
                return 0;
            }
            a aVar2 = (a) objC;
            int iB = aVar2.b();
            if (iB != 0) {
                return iB;
            }
            objC = aVar2.c();
        }
        return -1;
    }
}
