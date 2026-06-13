package com.yandex.metrica.impl.ob;

import android.webkit.WebView;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC0611om implements Runnable {
    public final /* synthetic */ C0661qm a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ CountDownLatch c;

    public RunnableC0611om(C0636pm c0636pm, C0661qm c0661qm, WebView webView, CountDownLatch countDownLatch) {
        this.a = c0661qm;
        this.b = webView;
        this.c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.h = this.b.getUrl();
            this.a.i = this.b.getOriginalUrl();
            this.c.countDown();
        } catch (Throwable unused) {
        }
    }
}
