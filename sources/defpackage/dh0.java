package defpackage;

import defpackage.zt0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
public final class dh0 extends zt0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final dh0 g;
    public static final long h;

    static {
        Long l;
        dh0 dh0Var = new dh0();
        g = dh0Var;
        dh0Var.c0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        h = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.au0
    public final Thread g0() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "dh0");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // defpackage.au0
    public final void h0(long j, zt0.b bVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.zt0
    public final void j0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.j0(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean zL0;
        uk3 uk3Var = uk3.a;
        uk3.b.set(this);
        try {
            synchronized (this) {
                if (t0()) {
                    z = false;
                } else {
                    z = true;
                    debugStatus = 1;
                    notifyAll();
                }
            }
            if (!z) {
                if (zL0) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jE0 = e0();
                if (jE0 == Long.MAX_VALUE) {
                    long jNanoTime = System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = h + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        _thread = null;
                        s0();
                        if (l0()) {
                            return;
                        }
                        g0();
                        return;
                    }
                    if (jE0 > j2) {
                        jE0 = j2;
                    }
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jE0 > 0) {
                    if (t0()) {
                        _thread = null;
                        s0();
                        if (l0()) {
                            return;
                        }
                        g0();
                        return;
                    }
                    LockSupport.parkNanos(this, jE0);
                }
            }
        } finally {
            _thread = null;
            s0();
            if (!l0()) {
                g0();
            }
        }
    }

    public final synchronized void s0() {
        if (t0()) {
            debugStatus = 3;
            m0();
            notifyAll();
        }
    }

    @Override // defpackage.zt0, defpackage.yt0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final boolean t0() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }
}
