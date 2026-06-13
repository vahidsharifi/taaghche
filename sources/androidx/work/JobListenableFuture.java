package androidx.work;

import androidx.work.impl.utils.futures.SettableFuture;
import defpackage.ah0;
import defpackage.fp1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.um1;
import defpackage.xt1;
import defpackage.y31;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class JobListenableFuture<R> implements xt1<R> {
    private final um1 job;
    private final SettableFuture<R> underlying;

    public static final class a extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ JobListenableFuture<R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JobListenableFuture<R> jobListenableFuture) {
            super(1);
            this.a = jobListenableFuture;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            Throwable th2 = th;
            if (th2 == null) {
                if (!((JobListenableFuture) this.a).underlying.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            } else if (th2 instanceof CancellationException) {
                ((JobListenableFuture) this.a).underlying.cancel(true);
            } else {
                SettableFuture settableFuture = ((JobListenableFuture) this.a).underlying;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                settableFuture.setException(th2);
            }
            return jq3.a;
        }
    }

    public JobListenableFuture(um1 um1Var, SettableFuture<R> settableFuture) {
        kb.f(um1Var, "job");
        kb.f(settableFuture, "underlying");
        this.job = um1Var;
        this.underlying = settableFuture;
        um1Var.n0(new a(this));
    }

    @Override // defpackage.xt1
    public void addListener(Runnable runnable, Executor executor) {
        this.underlying.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.underlying.cancel(z);
    }

    public final void complete(R r) {
        this.underlying.set(r);
    }

    @Override // java.util.concurrent.Future
    public R get() {
        return this.underlying.get();
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) {
        return this.underlying.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.underlying.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.underlying.isDone();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ JobListenableFuture(um1 um1Var, SettableFuture settableFuture, int i, ah0 ah0Var) {
        if ((i & 2) != 0) {
            settableFuture = SettableFuture.create();
            kb.e(settableFuture, "create()");
        }
        this(um1Var, settableFuture);
    }
}
