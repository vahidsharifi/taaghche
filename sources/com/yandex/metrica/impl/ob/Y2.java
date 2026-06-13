package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: classes2.dex */
class Y2 implements Xm<Lm> {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ String b;

    public Y2(X2 x2, Throwable th, String str) {
        this.a = th;
        this.b = str;
    }

    @Override // com.yandex.metrica.impl.ob.Xm
    public void b(Lm lm) {
        Lm lm2 = lm;
        if (lm2.c()) {
            lm2.a(this.a, this.b);
        }
    }
}
