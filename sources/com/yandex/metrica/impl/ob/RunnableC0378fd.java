package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC0378fd implements Runnable {
    public final /* synthetic */ C0403gd a;

    public RunnableC0378fd(C0403gd c0403gd) {
        this.a = c0403gd;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.e != null) {
            this.a.e.a();
        }
        C0403gd.b(this.a);
    }
}
