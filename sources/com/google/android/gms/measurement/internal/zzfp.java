package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.b7;
import defpackage.eh4;
import defpackage.fj4;
import defpackage.jh4;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfp extends fj4 {
    public static final AtomicLong k = new AtomicLong(Long.MIN_VALUE);

    @Nullable
    public jh4 c;

    @Nullable
    public jh4 d;
    public final PriorityBlockingQueue<a<?>> e;
    public final BlockingQueue<a<?>> f;
    public final eh4 g;
    public final eh4 h;
    public final Object i;
    public final Semaphore j;

    public zzfp(zzfs zzfsVar) {
        super(zzfsVar);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue<>();
        this.f = new LinkedBlockingQueue();
        this.g = new eh4(this, "Thread death: Uncaught exception on worker thread");
        this.h = new eh4(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // defpackage.fj4
    public final boolean b() {
        return false;
    }

    @Nullable
    public final <T> T e(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.a.zzaz().zzp(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.a.zzay().zzk().zza(str.length() != 0 ? "Interrupted waiting for ".concat(str) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            this.a.zzay().zzk().zza(str.length() != 0 ? "Timed out waiting for ".concat(str) : new String("Timed out waiting for "));
        }
        return t;
    }

    public final void f(a<?> aVar) {
        synchronized (this.i) {
            this.e.add(aVar);
            jh4 jh4Var = this.c;
            if (jh4Var == null) {
                jh4 jh4Var2 = new jh4(this, "Measurement Worker", this.e);
                this.c = jh4Var2;
                jh4Var2.setUncaughtExceptionHandler(this.g);
                this.c.start();
            } else {
                synchronized (jh4Var.a) {
                    jh4Var.a.notifyAll();
                }
            }
        }
    }

    @Override // defpackage.dj4
    public final void zzax() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // defpackage.dj4
    public final void zzg() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final <V> Future<V> zzh(Callable<V> callable) {
        c();
        Preconditions.checkNotNull(callable);
        a<?> aVar = new a<>(this, callable, false);
        if (Thread.currentThread() == this.c) {
            if (!this.e.isEmpty()) {
                b7.c(this.a, "Callable skipped the worker queue.");
            }
            aVar.run();
        } else {
            f(aVar);
        }
        return aVar;
    }

    public final <V> Future<V> zzi(Callable<V> callable) {
        c();
        Preconditions.checkNotNull(callable);
        a<?> aVar = new a<>(this, callable, true);
        if (Thread.currentThread() == this.c) {
            aVar.run();
        } else {
            f(aVar);
        }
        return aVar;
    }

    public final void zzo(Runnable runnable) {
        c();
        Preconditions.checkNotNull(runnable);
        a<?> aVar = new a<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            this.f.add(aVar);
            jh4 jh4Var = this.d;
            if (jh4Var == null) {
                jh4 jh4Var2 = new jh4(this, "Measurement Network", this.f);
                this.d = jh4Var2;
                jh4Var2.setUncaughtExceptionHandler(this.h);
                this.d.start();
            } else {
                synchronized (jh4Var.a) {
                    jh4Var.a.notifyAll();
                }
            }
        }
    }

    public final void zzp(Runnable runnable) {
        c();
        Preconditions.checkNotNull(runnable);
        f(new a<>(this, runnable, false, "Task exception on worker thread"));
    }

    public final void zzq(Runnable runnable) {
        c();
        Preconditions.checkNotNull(runnable);
        f(new a<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean zzs() {
        return Thread.currentThread() == this.c;
    }
}
