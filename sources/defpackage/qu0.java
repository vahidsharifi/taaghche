package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class qu0 extends pu0 implements hj0 {
    public final Executor a;

    public qu0(Executor executor) {
        Method method;
        this.a = executor;
        Method method2 = u70.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = u70.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.hj0
    public final void b(long j, tu<? super jq3> tuVar) {
        Executor executor = this.a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            ep4 ep4Var = new ep4(this, tuVar);
            qa0 qa0Var = ((uu) tuVar).e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(ep4Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                l.c(qa0Var, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            ((uu) tuVar).i(new ou(scheduledFutureSchedule));
        } else {
            dh0.g.b(j, tuVar);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.a;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            l.c(qa0Var, cancellationException);
            ql0.c.dispatch(qa0Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qu0) && ((qu0) obj).a == this.a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override // defpackage.ta0
    public final String toString() {
        return this.a.toString();
    }
}
