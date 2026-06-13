package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Nm implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Throwable unused) {
        }
    }
}
