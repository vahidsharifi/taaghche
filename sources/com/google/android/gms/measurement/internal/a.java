package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.s6;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public final class a<V> extends FutureTask<V> implements Comparable<a<V>> {
    public final long a;
    public final boolean b;
    public final String c;
    public final /* synthetic */ zzfp d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(zzfp zzfpVar, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.d = zzfpVar;
        Preconditions.checkNotNull(str);
        long andIncrement = zzfp.k.getAndIncrement();
        this.a = andIncrement;
        this.c = str;
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            s6.e(zzfpVar.a, "Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(@NonNull Object obj) {
        a aVar = (a) obj;
        boolean z = this.b;
        if (z != aVar.b) {
            return !z ? 1 : -1;
        }
        long j = this.a;
        long j2 = aVar.a;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.d.a.zzay().zzh().zzb("Two tasks share the same index. index", Long.valueOf(this.a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.d.a.zzay().zzd().zzb(this.c, th);
        if ((th instanceof zzfl) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Ljava/util/concurrent/Callable<TV;>;ZLjava/lang/String;)V */
    public a(zzfp zzfpVar, Callable callable, boolean z) {
        super(callable);
        this.d = zzfpVar;
        Preconditions.checkNotNull("Task exception on worker thread");
        long andIncrement = zzfp.k.getAndIncrement();
        this.a = andIncrement;
        this.c = "Task exception on worker thread";
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            s6.e(zzfpVar.a, "Tasks index overflow");
        }
    }
}
