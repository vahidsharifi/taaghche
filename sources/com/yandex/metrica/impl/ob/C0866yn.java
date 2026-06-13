package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0866yn extends Thread implements InterfaceC0811wn {
    private volatile boolean a;

    public C0866yn() {
        this.a = true;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0811wn
    public synchronized boolean c() {
        return this.a;
    }

    public synchronized void d() {
        this.a = false;
        interrupt();
    }

    public C0866yn(@NonNull Runnable runnable, @NonNull String str) {
        super(runnable, str);
        this.a = true;
    }

    public C0866yn(@NonNull String str) {
        super(str);
        this.a = true;
    }
}
