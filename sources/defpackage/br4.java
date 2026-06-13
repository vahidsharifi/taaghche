package defpackage;

import com.google.android.gms.analytics.zzr;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class br4 extends ThreadPoolExecutor {
    public final /* synthetic */ zzr a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br4(zzr zzrVar) {
        super(1, 1, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue());
        this.a = zzrVar;
        setThreadFactory(new sr4());
        allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t) {
        return new gq4(this, runnable, t);
    }
}
