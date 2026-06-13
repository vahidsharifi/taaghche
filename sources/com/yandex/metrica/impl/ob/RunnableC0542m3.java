package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC0542m3 implements Runnable {
    public final /* synthetic */ C0517l3 a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m3$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Rh.a(RunnableC0542m3.this.a.a);
        }
    }

    public RunnableC0542m3(C0517l3 c0517l3) {
        this.a = c0517l3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((C0761un) this.a.e.a()).execute(new a());
    }
}
