package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC0302cd implements Runnable {
    public final /* synthetic */ C0403gd a;

    public RunnableC0302cd(C0403gd c0403gd) {
        this.a = c0403gd;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.e != null) {
                this.a.e.c();
            }
        } catch (Throwable unused) {
        }
    }
}
