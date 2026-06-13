package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class sx1<T> {
    public static ExecutorService e = Executors.newCachedThreadPool();
    public final Set<nx1<T>> a = new LinkedHashSet(1);
    public final Set<nx1<Throwable>> b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());

    @Nullable
    public volatile qx1<T> d = null;

    public class a extends FutureTask<qx1<T>> {
        public a(Callable<qx1<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            if (isCancelled()) {
                return;
            }
            try {
                sx1.this.c(get());
            } catch (InterruptedException | ExecutionException e) {
                sx1.this.c(new qx1<>(e));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public sx1(Callable<qx1<T>> callable) {
        e.execute(new a(callable));
    }

    public final synchronized sx1<T> a(nx1<Throwable> nx1Var) {
        if (this.d != null && this.d.b != null) {
            nx1Var.onResult(this.d.b);
        }
        this.b.add(nx1Var);
        return this;
    }

    public final synchronized sx1<T> b(nx1<T> nx1Var) {
        if (this.d != null && this.d.a != null) {
            nx1Var.onResult(this.d.a);
        }
        this.a.add(nx1Var);
        return this;
    }

    public final void c(@Nullable qx1<T> qx1Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = qx1Var;
        this.c.post(new rx1(this));
    }
}
