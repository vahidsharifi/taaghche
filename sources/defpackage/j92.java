package defpackage;

import defpackage.v13;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j92 extends v13.c {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public j92(ThreadFactory threadFactory) {
        this.a = a23.a(threadFactory);
    }

    @Override // v13.c
    public final sl0 a(Runnable runnable) {
        return b(runnable, 0L, null);
    }

    @Override // v13.c
    public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b ? zp0.INSTANCE : c(runnable, j, timeUnit, null);
    }

    public final u13 c(Runnable runnable, long j, TimeUnit timeUnit, tl0 tl0Var) {
        j03.c(runnable);
        u13 u13Var = new u13(runnable, tl0Var);
        if (tl0Var != null && !tl0Var.a(u13Var)) {
            return u13Var;
        }
        try {
            u13Var.a(j <= 0 ? this.a.submit((Callable) u13Var) : this.a.schedule((Callable) u13Var, j, timeUnit));
        } catch (RejectedExecutionException e) {
            if (tl0Var != null) {
                tl0Var.b(u13Var);
            }
            j03.b(e);
        }
        return u13Var;
    }

    @Override // defpackage.sl0
    public final void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }
}
