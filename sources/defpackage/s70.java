package defpackage;

import defpackage.v13;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class s70 extends v13 {
    public static final b c;
    public static final l03 d;
    public static final int e;
    public static final c f;
    public final ThreadFactory a = d;
    public final AtomicReference<b> b = new AtomicReference<>(c);

    public static final class a extends v13.c {
        public final tt1 a;
        public final m70 b;
        public final tt1 c;
        public final c d;
        public volatile boolean e;

        public a(c cVar) {
            this.d = cVar;
            tt1 tt1Var = new tt1();
            this.a = tt1Var;
            m70 m70Var = new m70();
            this.b = m70Var;
            tt1 tt1Var2 = new tt1();
            this.c = tt1Var2;
            tt1Var2.a(tt1Var);
            tt1Var2.a(m70Var);
        }

        @Override // v13.c
        public final sl0 a(Runnable runnable) {
            return this.e ? zp0.INSTANCE : this.d.c(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
        }

        @Override // v13.c
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.e ? zp0.INSTANCE : this.d.c(runnable, j, timeUnit, this.b);
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.dispose();
        }
    }

    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public final c a() {
            int i = this.a;
            if (i == 0) {
                return s70.f;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public final void b() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    public static final class c extends j92 {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        e = iAvailableProcessors;
        c cVar = new c(new l03("RxComputationShutdown"));
        f = cVar;
        cVar.dispose();
        l03 l03Var = new l03("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        d = l03Var;
        b bVar = new b(0, l03Var);
        c = bVar;
        bVar.b();
    }

    public s70() {
        start();
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new a(this.b.get().a());
    }

    @Override // defpackage.v13
    public final sl0 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVarA = this.b.get().a();
        cVarA.getClass();
        j03.c(runnable);
        t13 t13Var = new t13(runnable);
        try {
            t13Var.a(j <= 0 ? cVarA.a.submit(t13Var) : cVarA.a.schedule(t13Var, j, timeUnit));
            return t13Var;
        } catch (RejectedExecutionException e2) {
            j03.b(e2);
            return zp0.INSTANCE;
        }
    }

    @Override // defpackage.v13
    public final sl0 schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        c cVarA = this.b.get().a();
        cVarA.getClass();
        zp0 zp0Var = zp0.INSTANCE;
        j03.c(runnable);
        if (j2 <= 0) {
            zi1 zi1Var = new zi1(runnable, cVarA.a);
            try {
                zi1Var.a(j <= 0 ? cVarA.a.submit(zi1Var) : cVarA.a.schedule(zi1Var, j, timeUnit));
                return zi1Var;
            } catch (RejectedExecutionException e2) {
                j03.b(e2);
                return zp0Var;
            }
        }
        s13 s13Var = new s13(runnable);
        try {
            s13Var.a(cVarA.a.scheduleAtFixedRate(s13Var, j, j2, timeUnit));
            return s13Var;
        } catch (RejectedExecutionException e3) {
            j03.b(e3);
            return zp0Var;
        }
    }

    @Override // defpackage.v13
    public final void shutdown() {
        b bVar;
        b bVar2;
        do {
            bVar = this.b.get();
            bVar2 = c;
            if (bVar == bVar2) {
                return;
            }
        } while (!this.b.compareAndSet(bVar, bVar2));
        bVar.b();
    }

    @Override // defpackage.v13
    public final void start() {
        b bVar = new b(e, this.a);
        if (this.b.compareAndSet(c, bVar)) {
            return;
        }
        bVar.b();
    }
}
