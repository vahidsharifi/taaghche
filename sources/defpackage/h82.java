package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class h82 {
    public static final a d;
    public final ThreadPoolExecutor c;
    public int b = 1;
    public final int a = 1;

    public class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            StringBuilder sbA = p12.a("NeneAsyncTask #");
            sbA.append(this.a.getAndIncrement());
            return new Thread(runnable, sbA.toString());
        }
    }

    static {
        f72.b("NeneInstanceThreadPool");
        d = new a();
    }

    public h82() {
        c82.h.getLooper();
        f82.a.getLooper();
        int i = this.b * 1;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), d);
        this.c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
