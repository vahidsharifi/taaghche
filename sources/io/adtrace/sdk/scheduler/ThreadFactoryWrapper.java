package io.adtrace.sdk.scheduler;

import defpackage.p12;
import io.adtrace.sdk.AdTraceFactory;
import io.adtrace.sdk.Constants;
import java.lang.Thread;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadFactoryWrapper implements ThreadFactory {
    private String source;

    public class a implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            AdTraceFactory.getLogger().error("Thread [%s] with error [%s]", thread.getName(), th.getMessage());
        }
    }

    public ThreadFactoryWrapper(String str) {
        this.source = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
        threadNewThread.setPriority(9);
        StringBuilder sbA = p12.a(Constants.THREAD_PREFIX);
        sbA.append(threadNewThread.getName());
        sbA.append("-");
        sbA.append(this.source);
        threadNewThread.setName(sbA.toString());
        threadNewThread.setDaemon(true);
        threadNewThread.setUncaughtExceptionHandler(new a());
        return threadNewThread;
    }
}
