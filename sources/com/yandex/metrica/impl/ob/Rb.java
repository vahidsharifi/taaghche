package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Yd;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class Rb {
    private final C0831xi a;

    public Rb(C0831xi c0831xi) {
        this.a = c0831xi;
    }

    public final HttpsURLConnection a() {
        HttpsURLConnection httpsURLConnectionA;
        String strC = this.a.c();
        try {
            P0 p0I = P0.i();
            defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
            httpsURLConnectionA = p0I.x().a(strC);
        } catch (Throwable unused) {
            httpsURLConnectionA = null;
        }
        if (httpsURLConnectionA == null) {
            return null;
        }
        httpsURLConnectionA.setInstanceFollowRedirects(true);
        int i = Yd.a.a;
        httpsURLConnectionA.setConnectTimeout(i);
        httpsURLConnectionA.setReadTimeout(i);
        httpsURLConnectionA.setUseCaches(false);
        return httpsURLConnectionA;
    }
}
