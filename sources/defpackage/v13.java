package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v13 {
    public static boolean IS_DRIFT_USE_NANOTIME = Boolean.getBoolean("rx2.scheduler.use-nanotime");
    public static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public static final class a implements sl0, Runnable {
        public final Runnable a;
        public final c b;
        public Thread c;

        public a(Runnable runnable, c cVar) {
            this.a = runnable;
            this.b = cVar;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.c == Thread.currentThread()) {
                c cVar = this.b;
                if (cVar instanceof j92) {
                    j92 j92Var = (j92) cVar;
                    if (j92Var.b) {
                        return;
                    }
                    j92Var.b = true;
                    j92Var.a.shutdown();
                    return;
                }
            }
            this.b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c = Thread.currentThread();
            try {
                this.a.run();
            } finally {
                dispose();
                this.c = null;
            }
        }
    }

    public static final class b implements sl0, Runnable {
        public final Runnable a;
        public final c b;
        public volatile boolean c;

        public b(Runnable runnable, c cVar) {
            this.a = runnable;
            this.b = cVar;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.c = true;
            this.b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c) {
                return;
            }
            try {
                this.a.run();
            } catch (Throwable th) {
                ic.m(th);
                this.b.dispose();
                throw ku0.a(th);
            }
        }
    }

    public static abstract class c implements sl0 {

        public final class a implements Runnable {
            public final Runnable a;
            public final h83 b;
            public final long c;
            public long d;
            public long e;
            public long f;

            public a(long j, Runnable runnable, long j2, h83 h83Var, long j3) {
                this.a = runnable;
                this.b = h83Var;
                this.c = j3;
                this.e = j2;
                this.f = j;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    r12 = this;
                    java.lang.Runnable r0 = r12.a
                    r0.run()
                    h83 r0 = r12.b
                    boolean r0 = r0.a()
                    if (r0 != 0) goto L55
                    v13$c r0 = v13.c.this
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    r0.getClass()
                    long r2 = defpackage.v13.computeNow(r1)
                    long r4 = defpackage.v13.CLOCK_DRIFT_TOLERANCE_NANOSECONDS
                    long r6 = r2 + r4
                    long r8 = r12.e
                    r10 = 1
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r0 < 0) goto L38
                    long r6 = r12.c
                    long r8 = r8 + r6
                    long r8 = r8 + r4
                    int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                    if (r0 < 0) goto L2d
                    goto L38
                L2d:
                    long r4 = r12.f
                    long r8 = r12.d
                    long r8 = r8 + r10
                    r12.d = r8
                    long r8 = r8 * r6
                    long r8 = r8 + r4
                    goto L47
                L38:
                    long r4 = r12.c
                    long r8 = r2 + r4
                    long r6 = r12.d
                    long r6 = r6 + r10
                    r12.d = r6
                    long r4 = r4 * r6
                    long r4 = r8 - r4
                    r12.f = r4
                L47:
                    r12.e = r2
                    long r8 = r8 - r2
                    h83 r0 = r12.b
                    v13$c r2 = v13.c.this
                    sl0 r1 = r2.b(r12, r8, r1)
                    defpackage.vl0.c(r0, r1)
                L55:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: v13.c.a.run():void");
            }
        }

        public sl0 a(Runnable runnable) {
            return b(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract sl0 b(Runnable runnable, long j, TimeUnit timeUnit);
    }

    public static long clockDriftTolerance() {
        return CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }

    public static long computeNow(TimeUnit timeUnit) {
        return !IS_DRIFT_USE_NANOTIME ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract c createWorker();

    public long now(TimeUnit timeUnit) {
        return computeNow(timeUnit);
    }

    public sl0 scheduleDirect(Runnable runnable) {
        return scheduleDirect(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public sl0 schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c cVarCreateWorker = createWorker();
        j03.c(runnable);
        b bVar = new b(runnable, cVarCreateWorker);
        cVarCreateWorker.getClass();
        h83 h83Var = new h83();
        h83 h83Var2 = new h83(h83Var);
        long nanos = timeUnit.toNanos(j2);
        long jComputeNow = computeNow(TimeUnit.NANOSECONDS);
        sl0 sl0VarB = cVarCreateWorker.b(cVarCreateWorker.new a(timeUnit.toNanos(j) + jComputeNow, bVar, jComputeNow, h83Var2, nanos), j, timeUnit);
        zp0 zp0Var = zp0.INSTANCE;
        if (sl0VarB != zp0Var) {
            vl0.c(h83Var, sl0VarB);
            sl0VarB = h83Var2;
        }
        return sl0VarB == zp0Var ? sl0VarB : bVar;
    }

    public void shutdown() {
    }

    public void start() {
    }

    public <S extends v13 & sl0> S when(i41<a11<a11<m60>>, m60> i41Var) {
        return new b23(i41Var, this);
    }

    public sl0 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVarCreateWorker = createWorker();
        j03.c(runnable);
        a aVar = new a(runnable, cVarCreateWorker);
        cVarCreateWorker.b(aVar, j, timeUnit);
        return aVar;
    }
}
