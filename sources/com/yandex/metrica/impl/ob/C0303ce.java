package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0303ce {
    private boolean a = true;
    private final Context b;
    private final C0277be c;
    private final C0251ae d;

    @VisibleForTesting
    public C0303ce(Context context, C0277be c0277be, C0251ae c0251ae) {
        this.b = context;
        this.c = c0277be;
        this.d = c0251ae;
    }

    public void a(Ti ti) {
        Boolean bool = ti.f().y;
        this.a = bool != null ? bool.booleanValue() : true;
    }

    public final HttpsURLConnection a(String str) throws IOException {
        this.c.getClass();
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            uRLConnectionOpenConnection = null;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        if (httpsURLConnection == null) {
            return null;
        }
        if (this.a) {
            this.d.getClass();
        }
        return httpsURLConnection;
    }
}
