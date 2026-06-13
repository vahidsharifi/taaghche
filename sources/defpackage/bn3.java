package defpackage;

import defpackage.v13;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class bn3 extends v13 {
    public static final bn3 a = new bn3();

    public static final class a implements Runnable {
        public final Runnable a;
        public final c b;
        public final long c;

        public a(Runnable runnable, c cVar, long j) {
            this.a = runnable;
            this.b = cVar;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b.d) {
                return;
            }
            c cVar = this.b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            cVar.getClass();
            long jComputeNow = v13.computeNow(timeUnit);
            long j = this.c;
            if (j > jComputeNow) {
                try {
                    Thread.sleep(j - jComputeNow);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    j03.b(e);
                    return;
                }
            }
            if (this.b.d) {
                return;
            }
            this.a.run();
        }
    }

    public static final class b implements Comparable<b> {
        public final Runnable a;
        public final long b;
        public final int c;
        public volatile boolean d;

        public b(Runnable runnable, Long l, int i) {
            this.a = runnable;
            this.b = l.longValue();
            this.c = i;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            long j = this.b;
            long j2 = bVar2.b;
            int i = 0;
            int i2 = j < j2 ? -1 : j > j2 ? 1 : 0;
            if (i2 != 0) {
                return i2;
            }
            int i3 = this.c;
            int i4 = bVar2.c;
            if (i3 < i4) {
                i = -1;
            } else if (i3 > i4) {
                i = 1;
            }
            return i;
        }
    }

    public static final class c extends v13.c {
        public final PriorityBlockingQueue<b> a = new PriorityBlockingQueue<>();
        public final AtomicInteger b = new AtomicInteger();
        public final AtomicInteger c = new AtomicInteger();
        public volatile boolean d;

        public final class a implements Runnable {
            public final b a;

            public a(b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d = true;
                c.this.a.remove(this.a);
            }
        }

        @Override // v13.c
        public final sl0 a(Runnable runnable) {
            return c(runnable, v13.computeNow(TimeUnit.MILLISECONDS));
        }

        @Override // v13.c
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j) + v13.computeNow(TimeUnit.MILLISECONDS);
            return c(new a(runnable, this, millis), millis);
        }

        public final sl0 c(Runnable runnable, long j) {
            zp0 zp0Var = zp0.INSTANCE;
            if (this.d) {
                return zp0Var;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.c.incrementAndGet());
            this.a.add(bVar);
            if (this.b.getAndIncrement() != 0) {
                return fp0.s(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.d) {
                b bVarPoll = this.a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return zp0Var;
                    }
                } else if (!bVarPoll.d) {
                    bVarPoll.a.run();
                }
            }
            this.a.clear();
            return zp0Var;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.d = true;
        }
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new c();
    }

    @Override // defpackage.v13
    public final sl0 scheduleDirect(Runnable runnable) {
        j03.c(runnable);
        runnable.run();
        return zp0.INSTANCE;
    }

    @Override // defpackage.v13
    public final sl0 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            j03.c(runnable);
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            j03.b(e);
        }
        return zp0.INSTANCE;
    }
}
