package com.webengage.sdk.android.actions.database;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static AtomicBoolean a = new AtomicBoolean(true);
    private static AtomicBoolean b = new AtomicBoolean(false);
    private AtomicBoolean c = new AtomicBoolean(true);
    private AtomicInteger d = new AtomicInteger(0);

    public static void b(boolean z) {
        b.set(z);
    }

    public static void c(boolean z) {
        a.set(z);
    }

    public static boolean c() {
        return b.get();
    }

    public static boolean d() {
        return a.get();
    }

    public void a(boolean z) {
        this.c.set(z);
    }

    public boolean a() {
        return this.c.get();
    }

    public int b() {
        return this.d.get();
    }

    public void e() {
        this.d.incrementAndGet();
    }

    public void f() {
        this.d.set(0);
    }
}
