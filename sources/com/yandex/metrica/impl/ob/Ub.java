package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Tb;
import defpackage.at2;
import defpackage.c40;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class Ub {
    private final Rb a;
    private final Tb b;

    public Ub(Rb rb, Tb tb) {
        this.a = rb;
        this.b = tb;
    }

    public final void a() {
        Throwable th;
        int responseCode;
        HttpsURLConnection httpsURLConnectionA = this.a.a();
        if (httpsURLConnectionA == null) {
            this.b.a();
            return;
        }
        InputStream inputStream = null;
        try {
            httpsURLConnectionA.connect();
            responseCode = httpsURLConnectionA.getResponseCode();
        } catch (Throwable th2) {
            th = th2;
            responseCode = 0;
        }
        try {
            inputStream = httpsURLConnectionA.getInputStream();
            defpackage.kb.e(inputStream, "inputStream");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
            byte[] bArr = new byte[8192];
            for (int i = inputStream.read(bArr); i >= 0; i = inputStream.read(bArr)) {
                byteArrayOutputStream.write(bArr, 0, i);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            defpackage.kb.e(byteArray, "buffer.toByteArray()");
            int length = byteArray.length;
            httpsURLConnectionA.disconnect();
            U2.a((Closeable) inputStream);
            this.b.a(new Tb.a(responseCode == 200, responseCode, length, null, 8));
        } catch (Throwable th3) {
            th = th3;
            try {
                this.b.a(new Tb.a(false, responseCode, 0, ((c40) at2.a(th.getClass())).b() + ": " + th.getLocalizedMessage(), 5));
            } finally {
                httpsURLConnectionA.disconnect();
                U2.a((Closeable) inputStream);
            }
        }
    }
}
