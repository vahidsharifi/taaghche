package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
public class Dn extends ExecutorC0686rn {
    @Override // com.yandex.metrica.impl.ob.ExecutorC0686rn, java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
