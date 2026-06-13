package com.webengage.sdk.android.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    public static k a = new k();
    private ExecutorService b = Executors.newSingleThreadExecutor();

    private k() {
    }

    public static k a() {
        return a;
    }

    public void a(Runnable runnable) {
        this.b.execute(runnable);
    }
}
