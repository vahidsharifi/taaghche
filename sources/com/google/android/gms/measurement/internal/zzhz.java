package com.google.android.gms.measurement.internal;

import android.os.Build;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.fj4;
import defpackage.so4;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhz extends fj4 {
    public final so4 c;

    public zzhz(zzfs zzfsVar) {
        super(zzfsVar);
        this.c = Build.VERSION.SDK_INT < 19 ? new so4(HttpsURLConnection.getDefaultSSLSocketFactory()) : null;
    }

    @Override // defpackage.fj4
    public final boolean b() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    public final HttpURLConnection e(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain HTTP connection");
        }
        so4 so4Var = this.c;
        if (so4Var != null && (uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            ((HttpsURLConnection) uRLConnectionOpenConnection).setSSLSocketFactory(so4Var);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        this.a.zzf();
        httpURLConnection.setConnectTimeout(60000);
        this.a.zzf();
        httpURLConnection.setReadTimeout(61000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }
}
