package com.yandex.metrica.impl.ob;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ExecutorC0686rn implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
