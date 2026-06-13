package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
class Wg implements Runnable {
    public final /* synthetic */ InterfaceC0254ah a;
    public final /* synthetic */ Throwable b;

    public Wg(Vg vg, InterfaceC0254ah interfaceC0254ah, Throwable th) {
        this.a = interfaceC0254ah;
        this.b = th;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        this.a.a(this.b);
    }
}
