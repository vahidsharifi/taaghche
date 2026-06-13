package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import ir.mservices.mybook.R;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sw3 extends WebViewClient {
    public final ArrayList<SslCertificate> a;

    public sw3(Context context) {
        kb.f(context, "context");
        int[] iArr = {R.raw.taaghche_ir};
        this.a = new ArrayList<>();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            for (int i = 0; i < 1; i++) {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(iArr[i]);
                kb.e(inputStreamOpenRawResource, "context.resources.openRawResource(rawId)");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamOpenRawResource);
                try {
                    Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(bufferedInputStream);
                    if (certificateGenerateCertificate instanceof X509Certificate) {
                        this.a.add(new SslCertificate((X509Certificate) certificateGenerateCertificate));
                    }
                } catch (CertificateException unused) {
                } catch (Throwable th) {
                    try {
                        inputStreamOpenRawResource.close();
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
                try {
                    inputStreamOpenRawResource.close();
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (CertificateException e3) {
            e3.printStackTrace();
        }
    }

    public abstract void a(WebView webView, SslErrorHandler sslErrorHandler);

    public abstract void b(WebView webView, SslErrorHandler sslErrorHandler);

    @Override // android.webkit.WebViewClient
    @SuppressLint({"WebViewClientOnReceivedSslError"})
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        SslCertificate certificate = sslError != null ? sslError.getCertificate() : null;
        if (certificate != null) {
            Bundle bundleSaveState = SslCertificate.saveState(certificate);
            for (SslCertificate sslCertificate : this.a) {
                if (TextUtils.equals(certificate.toString(), sslCertificate.toString())) {
                    Bundle bundleSaveState2 = SslCertificate.saveState(sslCertificate);
                    boolean z = true;
                    for (String str : bundleSaveState2.keySet()) {
                        Object obj = bundleSaveState.get(str);
                        Object obj2 = bundleSaveState2.get(str);
                        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                            if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                                z = false;
                            }
                        } else if (obj != null && !kb.a(obj, obj2)) {
                            z = false;
                        }
                    }
                    if (z) {
                        b(webView, sslErrorHandler);
                        return;
                    }
                }
            }
        }
        a(webView, sslErrorHandler);
        l2.c(sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null);
    }
}
