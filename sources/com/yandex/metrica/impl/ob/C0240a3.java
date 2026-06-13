package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0240a3 implements Wm<Context, Intent, Void> {
    public final /* synthetic */ AbstractC0315d0 a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ C0266b3 c;

    public C0240a3(C0266b3 c0266b3, AbstractC0315d0 abstractC0315d0, CountDownLatch countDownLatch) {
        this.c = c0266b3;
        this.a = abstractC0315d0;
        this.b = countDownLatch;
    }

    @Override // com.yandex.metrica.impl.ob.Wm
    public Void a(Context context, Intent intent) {
        this.a.a(this.c.c());
        this.b.countDown();
        this.c.k.b(this);
        return null;
    }
}
