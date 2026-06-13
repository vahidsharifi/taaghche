package com.yandex.metrica.impl.ob;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.un, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0761un implements InterfaceExecutorC0786vn {

    @NonNull
    private final Looper a;

    @NonNull
    private final Handler b;

    @NonNull
    private final HandlerThreadC0836xn c;

    public C0761un(@NonNull String str) {
        this(a(str));
    }

    @NonNull
    public Handler a() {
        return this.b;
    }

    @NonNull
    public Looper b() {
        return this.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0811wn
    public boolean c() {
        return this.c.c();
    }

    public void d() {
        this.b.removeCallbacksAndMessages(null);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.b.post(runnable);
    }

    @VisibleForTesting
    public C0761un(@NonNull HandlerThreadC0836xn handlerThreadC0836xn) {
        this(handlerThreadC0836xn, handlerThreadC0836xn.getLooper(), new Handler(handlerThreadC0836xn.getLooper()));
    }

    public <T> Future<T> a(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.b.post(futureTask);
        return futureTask;
    }

    @VisibleForTesting
    public C0761un(@NonNull HandlerThreadC0836xn handlerThreadC0836xn, @NonNull Looper looper, @NonNull Handler handler) {
        this.c = handlerThreadC0836xn;
        this.a = looper;
        this.b = handler;
    }

    public void a(@NonNull Runnable runnable, long j) {
        this.b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j));
    }

    public void a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
        this.b.postDelayed(runnable, timeUnit.toMillis(j));
    }

    public void a(@NonNull Runnable runnable) {
        this.b.removeCallbacks(runnable);
    }

    private static HandlerThreadC0836xn a(@NonNull String str) {
        HandlerThreadC0836xn handlerThreadC0836xnB = new ThreadFactoryC0891zn(str).b();
        handlerThreadC0836xnB.start();
        return handlerThreadC0836xnB;
    }
}
