package defpackage;

import defpackage.v13;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zb3 extends v13 {
    public static final l03 c;
    public static final ScheduledExecutorService d;
    public final ThreadFactory a;
    public final AtomicReference<ScheduledExecutorService> b;

    public static final class a extends v13.c {
        public final ScheduledExecutorService a;
        public final m70 b = new m70();
        public volatile boolean c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }

        @Override // v13.c
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            zp0 zp0Var = zp0.INSTANCE;
            if (this.c) {
                return zp0Var;
            }
            j03.c(runnable);
            u13 u13Var = new u13(runnable, this.b);
            this.b.a(u13Var);
            try {
                u13Var.a(j <= 0 ? this.a.submit((Callable) u13Var) : this.a.schedule((Callable) u13Var, j, timeUnit));
                return u13Var;
            } catch (RejectedExecutionException e) {
                dispose();
                j03.b(e);
                return zp0Var;
            }
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        d = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        c = new l03("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public zb3() {
        l03 l03Var = c;
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.b = atomicReference;
        this.a = l03Var;
        atomicReference.lazySet(a23.a(l03Var));
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new a(this.b.get());
    }

    @Override // defpackage.v13
    public final sl0 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        j03.c(runnable);
        t13 t13Var = new t13(runnable);
        try {
            t13Var.a(j <= 0 ? this.b.get().submit(t13Var) : this.b.get().schedule(t13Var, j, timeUnit));
            return t13Var;
        } catch (RejectedExecutionException e) {
            j03.b(e);
            return zp0.INSTANCE;
        }
    }

    @Override // defpackage.v13
    public final sl0 schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zp0 zp0Var = zp0.INSTANCE;
        j03.c(runnable);
        if (j2 > 0) {
            s13 s13Var = new s13(runnable);
            try {
                s13Var.a(this.b.get().scheduleAtFixedRate(s13Var, j, j2, timeUnit));
                return s13Var;
            } catch (RejectedExecutionException e) {
                j03.b(e);
                return zp0Var;
            }
        }
        ScheduledExecutorService scheduledExecutorService = this.b.get();
        zi1 zi1Var = new zi1(runnable, scheduledExecutorService);
        try {
            zi1Var.a(j <= 0 ? scheduledExecutorService.submit(zi1Var) : scheduledExecutorService.schedule(zi1Var, j, timeUnit));
            return zi1Var;
        } catch (RejectedExecutionException e2) {
            j03.b(e2);
            return zp0Var;
        }
    }

    @Override // defpackage.v13
    public final void shutdown() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.b.get();
        ScheduledExecutorService scheduledExecutorService2 = d;
        if (scheduledExecutorService == scheduledExecutorService2 || (andSet = this.b.getAndSet(scheduledExecutorService2)) == scheduledExecutorService2) {
            return;
        }
        andSet.shutdownNow();
    }

    @Override // defpackage.v13
    public final void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceA = null;
        do {
            scheduledExecutorService = this.b.get();
            if (scheduledExecutorService != d) {
                if (scheduledExecutorServiceA != null) {
                    scheduledExecutorServiceA.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceA == null) {
                scheduledExecutorServiceA = a23.a(this.a);
            }
        } while (!this.b.compareAndSet(scheduledExecutorService, scheduledExecutorServiceA));
    }
}
