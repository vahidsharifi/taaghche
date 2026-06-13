package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class lw2<R> implements Future, mj3, nw2<R> {
    public static final a i = new a();
    public final int a;
    public final int b;

    @Nullable
    @GuardedBy("this")
    public R c;

    @Nullable
    @GuardedBy("this")
    public zv2 d;

    @GuardedBy("this")
    public boolean e;

    @GuardedBy("this")
    public boolean f;

    @GuardedBy("this")
    public boolean g;

    @Nullable
    @GuardedBy("this")
    public GlideException h;

    @VisibleForTesting
    public static class a {
    }

    public lw2(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    @Override // defpackage.mj3
    public final void a(@NonNull fc3 fc3Var) {
        fc3Var.a(this.a, this.b);
    }

    /* JADX WARN: Incorrect return type in method signature: (TR;Ljava/lang/Object;Lmj3<TR;>;Lgd0;Z)Z */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nw2
    public final synchronized void b(Object obj) {
        this.f = true;
        this.c = obj;
        notifyAll();
    }

    /* JADX WARN: Incorrect return type in method signature: (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lmj3<TR;>;Z)Z */
    @Override // defpackage.nw2
    public final synchronized void c(@Nullable GlideException glideException) {
        this.g = true;
        this.h = glideException;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.e = true;
            notifyAll();
            zv2 zv2Var = null;
            if (z) {
                zv2 zv2Var2 = this.d;
                this.d = null;
                zv2Var = zv2Var2;
            }
            if (zv2Var != null) {
                zv2Var.clear();
            }
            return true;
        }
    }

    @Override // defpackage.mj3
    public final synchronized void d(@Nullable zv2 zv2Var) {
        this.d = zv2Var;
    }

    @Override // defpackage.mj3
    public final synchronized void e(@NonNull Object obj) {
    }

    @Override // defpackage.mj3
    public final void f(@NonNull fc3 fc3Var) {
    }

    @Override // defpackage.mj3
    public final synchronized void g(@Nullable Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final R get() {
        try {
            return k(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.mj3
    public final void h(@Nullable Drawable drawable) {
    }

    @Override // defpackage.mj3
    @Nullable
    public final synchronized zv2 i() {
        return this.d;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.e     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.f     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L10
            boolean r0 = r1.g     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            monitor-exit(r1)
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw2.isDone():boolean");
    }

    @Override // defpackage.mj3
    public final void j(@Nullable Drawable drawable) {
    }

    public final synchronized R k(Long l) {
        if (!isDone() && !ns3.g()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        if (this.e) {
            throw new CancellationException();
        }
        if (this.g) {
            throw new ExecutionException(this.h);
        }
        if (this.f) {
            return this.c;
        }
        if (l == null) {
            wait(0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.g) {
            throw new ExecutionException(this.h);
        }
        if (this.e) {
            throw new CancellationException();
        }
        if (!this.f) {
            throw new TimeoutException();
        }
        return this.c;
    }

    @Override // defpackage.xs1
    public final void onDestroy() {
    }

    @Override // defpackage.xs1
    public final void onStart() {
    }

    @Override // defpackage.xs1
    public final void onStop() {
    }

    @Override // java.util.concurrent.Future
    public final R get(long j, @NonNull TimeUnit timeUnit) {
        return k(Long.valueOf(timeUnit.toMillis(j)));
    }
}
