package defpackage;

import defpackage.v13;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ru0 extends v13 {
    public static final v13 c = c23.a;
    public final boolean a = false;
    public final Executor b;

    public final class a implements Runnable {
        public final b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.a;
            vl0.c(bVar.b, ru0.this.scheduleDirect(bVar));
        }
    }

    public static final class b extends AtomicReference<Runnable> implements Runnable, sl0 {
        public final h83 a;
        public final h83 b;

        public b(Runnable runnable) {
            super(runnable);
            this.a = new h83();
            this.b = new h83();
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (getAndSet(null) != null) {
                vl0.a(this.a);
                vl0.a(this.b);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            vl0 vl0Var = vl0.a;
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    lazySet(null);
                    this.a.lazySet(vl0Var);
                    this.b.lazySet(vl0Var);
                }
            }
        }
    }

    public static final class c extends v13.c implements Runnable {
        public final boolean a;
        public final Executor b;
        public volatile boolean d;
        public final AtomicInteger e = new AtomicInteger();
        public final m70 f = new m70();
        public final i42<Runnable> c = new i42<>();

        public static final class a extends AtomicBoolean implements Runnable, sl0 {
            public final Runnable a;

            public a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // defpackage.sl0
            public final void dispose() {
                lazySet(true);
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get()) {
                    return;
                }
                try {
                    this.a.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        public static final class b extends AtomicInteger implements Runnable, sl0 {
            public final Runnable a;
            public final tl0 b;
            public volatile Thread c;

            public b(Runnable runnable, tl0 tl0Var) {
                this.a = runnable;
                this.b = tl0Var;
            }

            public final void a() {
                tl0 tl0Var = this.b;
                if (tl0Var != null) {
                    tl0Var.c(this);
                }
            }

            @Override // defpackage.sl0
            public final void dispose() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.c;
                        if (thread != null) {
                            thread.interrupt();
                            this.c = null;
                        }
                        set(4);
                        a();
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get() == 0) {
                    this.c = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.c = null;
                        return;
                    }
                    try {
                        this.a.run();
                        this.c = null;
                        if (compareAndSet(1, 2)) {
                            a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        this.c = null;
                        if (compareAndSet(1, 2)) {
                            a();
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ru0$c$c, reason: collision with other inner class name */
        public final class RunnableC0189c implements Runnable {
            public final h83 a;
            public final Runnable b;

            public RunnableC0189c(h83 h83Var, Runnable runnable) {
                this.a = h83Var;
                this.b = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                vl0.c(this.a, c.this.a(this.b));
            }
        }

        public c(Executor executor, boolean z) {
            this.b = executor;
            this.a = z;
        }

        @Override // v13.c
        public final sl0 a(Runnable runnable) {
            sl0 aVar;
            zp0 zp0Var = zp0.INSTANCE;
            if (this.d) {
                return zp0Var;
            }
            j03.c(runnable);
            if (this.a) {
                aVar = new b(runnable, this.f);
                this.f.a(aVar);
            } else {
                aVar = new a(runnable);
            }
            this.c.offer(aVar);
            if (this.e.getAndIncrement() == 0) {
                try {
                    this.b.execute(this);
                } catch (RejectedExecutionException e) {
                    this.d = true;
                    this.c.clear();
                    j03.b(e);
                    return zp0Var;
                }
            }
            return aVar;
        }

        @Override // v13.c
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            zp0 zp0Var = zp0.INSTANCE;
            if (j <= 0) {
                return a(runnable);
            }
            if (this.d) {
                return zp0Var;
            }
            h83 h83Var = new h83();
            h83 h83Var2 = new h83(h83Var);
            j03.c(runnable);
            u13 u13Var = new u13(new RunnableC0189c(h83Var2, runnable), this.f);
            this.f.a(u13Var);
            Executor executor = this.b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    u13Var.a(((ScheduledExecutorService) executor).schedule((Callable) u13Var, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.d = true;
                    j03.b(e);
                    return zp0Var;
                }
            } else {
                u13Var.a(new xl0(ru0.c.scheduleDirect(u13Var, j, timeUnit)));
            }
            vl0.c(h83Var, u13Var);
            return h83Var2;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.f.dispose();
            if (this.e.getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            i42<Runnable> i42Var = this.c;
            int iAddAndGet = 1;
            while (!this.d) {
                do {
                    Runnable runnableD = i42Var.d();
                    if (runnableD != null) {
                        runnableD.run();
                    } else if (this.d) {
                        i42Var.clear();
                        return;
                    } else {
                        iAddAndGet = this.e.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.d);
                i42Var.clear();
                return;
            }
            i42Var.clear();
        }
    }

    public ru0(Executor executor) {
        this.b = executor;
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new c(this.b, this.a);
    }

    @Override // defpackage.v13
    public final sl0 scheduleDirect(Runnable runnable) {
        j03.c(runnable);
        try {
            if (this.b instanceof ExecutorService) {
                t13 t13Var = new t13(runnable);
                t13Var.a(((ExecutorService) this.b).submit(t13Var));
                return t13Var;
            }
            if (this.a) {
                c.b bVar = new c.b(runnable, null);
                this.b.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnable);
            this.b.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e) {
            j03.b(e);
            return zp0.INSTANCE;
        }
    }

    @Override // defpackage.v13
    public final sl0 schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.b instanceof ScheduledExecutorService)) {
            return super.schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
        }
        j03.c(runnable);
        try {
            s13 s13Var = new s13(runnable);
            s13Var.a(((ScheduledExecutorService) this.b).scheduleAtFixedRate(s13Var, j, j2, timeUnit));
            return s13Var;
        } catch (RejectedExecutionException e) {
            j03.b(e);
            return zp0.INSTANCE;
        }
    }

    @Override // defpackage.v13
    public final sl0 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        j03.c(runnable);
        if (this.b instanceof ScheduledExecutorService) {
            try {
                t13 t13Var = new t13(runnable);
                t13Var.a(((ScheduledExecutorService) this.b).schedule(t13Var, j, timeUnit));
                return t13Var;
            } catch (RejectedExecutionException e) {
                j03.b(e);
                return zp0.INSTANCE;
            }
        }
        b bVar = new b(runnable);
        vl0.c(bVar.a, c.scheduleDirect(new a(bVar), j, timeUnit));
        return bVar;
    }
}
