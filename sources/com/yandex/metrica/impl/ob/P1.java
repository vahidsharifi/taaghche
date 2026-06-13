package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.Thread;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class P1 implements Thread.UncaughtExceptionHandler {
    private static final AtomicBoolean f = new AtomicBoolean();

    @NonNull
    private final List<InterfaceC0447i7> a;

    @Nullable
    private final Thread.UncaughtExceptionHandler b;

    @NonNull
    private final E3 c;

    @NonNull
    private final Km d;

    @NonNull
    private final C3 e;

    @VisibleForTesting
    public P1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, @NonNull List<InterfaceC0447i7> list, @NonNull Km km, @NonNull C3 c3, @NonNull E3 e3) {
        this.a = list;
        this.b = uncaughtExceptionHandler;
        this.d = km;
        this.e = c3;
        this.c = e3;
    }

    public static boolean a() {
        return f.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            f.set(true);
            C0347e7 c0347e7 = new C0347e7(this.e.a(thread), this.c.a(thread), ((Gm) this.d).b());
            Iterator<InterfaceC0447i7> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().a(th, c0347e7);
            }
        } finally {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}
