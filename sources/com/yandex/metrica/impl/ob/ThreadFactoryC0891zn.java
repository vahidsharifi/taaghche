package com.yandex.metrica.impl.ob;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ThreadFactoryC0891zn implements ThreadFactory {
    private static final AtomicInteger b = new AtomicInteger(0);
    private final String a;

    public ThreadFactoryC0891zn(String str) {
        this.a = str;
    }

    public static String a(String str) {
        StringBuilder sbE = defpackage.v1.e(str, "-");
        sbE.append(b.incrementAndGet());
        return sbE.toString();
    }

    public static int c() {
        return b.incrementAndGet();
    }

    public HandlerThreadC0836xn b() {
        return new HandlerThreadC0836xn(a());
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new C0866yn(runnable, a());
    }

    private String a() {
        StringBuilder sbE = defpackage.v1.e(this.a, "-");
        sbE.append(b.incrementAndGet());
        return sbE.toString();
    }

    public static C0866yn a(String str, Runnable runnable) {
        return new C0866yn(runnable, new ThreadFactoryC0891zn(str).a());
    }
}
