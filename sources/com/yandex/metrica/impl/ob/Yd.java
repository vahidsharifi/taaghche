package com.yandex.metrica.impl.ob;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Yd {
    private final String a;

    public static final class a {
        public static final int a = (int) TimeUnit.SECONDS.toMillis(30);
    }

    public Yd(String str) {
        this.a = str;
    }

    public HttpsURLConnection a() throws IOException {
        HttpsURLConnection httpsURLConnectionA = P0.i().x().a(this.a);
        int i = a.a;
        httpsURLConnectionA.setConnectTimeout(i);
        httpsURLConnectionA.setReadTimeout(i);
        httpsURLConnectionA.setDoInput(true);
        httpsURLConnectionA.setRequestProperty(AbstractSpiCall.HEADER_ACCEPT, AbstractSpiCall.ACCEPT_JSON_VALUE);
        httpsURLConnectionA.setRequestProperty(AbstractSpiCall.HEADER_USER_AGENT, B2.c("com.yandex.mobile.metrica.sdk"));
        return httpsURLConnectionA;
    }
}
