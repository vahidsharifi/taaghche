package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC0423h8 implements Runnable {
    public final /* synthetic */ Ym a;
    public final /* synthetic */ C0398g8 b;

    public RunnableC0423h8(C0398g8 c0398g8, Ym ym) {
        this.b = c0398g8;
        this.a = ym;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a(this.a);
    }
}
