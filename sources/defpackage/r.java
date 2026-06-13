package defpackage;

import defpackage.a51;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends AtomicReference<Future<?>> implements sl0 {
    public static final FutureTask<Void> c;
    public static final FutureTask<Void> d;
    public final Runnable a;
    public Thread b;

    static {
        a51.c cVar = a51.a;
        c = new FutureTask<>(cVar, null);
        d = new FutureTask<>(cVar, null);
    }

    public r(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == c) {
                return;
            }
            if (future2 == d) {
                future.cancel(this.b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // defpackage.sl0
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == c || future == (futureTask = d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.b != Thread.currentThread());
    }
}
