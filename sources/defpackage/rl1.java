package defpackage;

import defpackage.v13;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class rl1 extends v13 {
    public static final l03 c;
    public static final l03 d;
    public static final c g;
    public static boolean h;
    public static final a i;
    public final ThreadFactory a = c;
    public final AtomicReference<a> b = new AtomicReference<>(i);
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final long e = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    public static final class a implements Runnable {
        public final long a;
        public final ConcurrentLinkedQueue<c> b;
        public final m70 c;
        public final ScheduledExecutorService d;
        public final Future<?> e;
        public final ThreadFactory f;

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.a = nanos;
            this.b = new ConcurrentLinkedQueue<>();
            this.c = new m70();
            this.f = threadFactory;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = null;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, rl1.d);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.d = scheduledExecutorServiceNewScheduledThreadPool;
            this.e = scheduledFutureScheduleWithFixedDelay;
        }

        public final void a() {
            this.c.dispose();
            Future<?> future = this.e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (c cVar : this.b) {
                if (cVar.c > jNanoTime) {
                    return;
                }
                if (this.b.remove(cVar) && this.c.c(cVar)) {
                    cVar.dispose();
                }
            }
        }
    }

    public static final class b extends v13.c implements Runnable {
        public final a b;
        public final c c;
        public final AtomicBoolean d = new AtomicBoolean();
        public final m70 a = new m70();

        public b(a aVar) {
            c cVar;
            c cVar2;
            this.b = aVar;
            if (aVar.c.b) {
                cVar2 = rl1.g;
            } else {
                while (true) {
                    if (aVar.b.isEmpty()) {
                        cVar = new c(aVar.f);
                        aVar.c.a(cVar);
                        break;
                    } else {
                        cVar = aVar.b.poll();
                        if (cVar != null) {
                            break;
                        }
                    }
                }
                cVar2 = cVar;
            }
            this.c = cVar2;
        }

        @Override // v13.c
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.b ? zp0.INSTANCE : this.c.c(runnable, j, timeUnit, this.a);
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                if (rl1.h) {
                    this.c.c(this, 0L, TimeUnit.NANOSECONDS, null);
                    return;
                }
                a aVar = this.b;
                c cVar = this.c;
                aVar.getClass();
                cVar.c = System.nanoTime() + aVar.a;
                aVar.b.offer(cVar);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = this.b;
            c cVar = this.c;
            aVar.getClass();
            cVar.c = System.nanoTime() + aVar.a;
            aVar.b.offer(cVar);
        }
    }

    public static final class c extends j92 {
        public long c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.c = 0L;
        }
    }

    static {
        c cVar = new c(new l03("RxCachedThreadSchedulerShutdown"));
        g = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        l03 l03Var = new l03("RxCachedThreadScheduler", iMax, false);
        c = l03Var;
        d = new l03("RxCachedWorkerPoolEvictor", iMax, false);
        h = Boolean.getBoolean("rx2.io-scheduled-release");
        a aVar = new a(0L, null, l03Var);
        i = aVar;
        aVar.a();
    }

    public rl1() {
        start();
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new b(this.b.get());
    }

    @Override // defpackage.v13
    public final void shutdown() {
        a aVar;
        a aVar2;
        do {
            aVar = this.b.get();
            aVar2 = i;
            if (aVar == aVar2) {
                return;
            }
        } while (!this.b.compareAndSet(aVar, aVar2));
        aVar.a();
    }

    @Override // defpackage.v13
    public final void start() {
        a aVar = new a(e, f, this.a);
        if (this.b.compareAndSet(i, aVar)) {
            return;
        }
        aVar.a();
    }
}
