package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
class B implements Runnable {
    public final /* synthetic */ Y1 a;
    public final /* synthetic */ C0663r0 b;

    public B(C c, Y1 y1, C0663r0 c0663r0) {
        this.a = y1;
        this.b = c0663r0;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b(this.b);
    }
}
