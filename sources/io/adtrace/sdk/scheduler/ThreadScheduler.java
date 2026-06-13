package io.adtrace.sdk.scheduler;

/* JADX INFO: loaded from: classes2.dex */
public interface ThreadScheduler extends ThreadExecutor {
    void schedule(Runnable runnable, long j);
}
