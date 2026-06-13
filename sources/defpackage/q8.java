package defpackage;

import java.security.KeyStore;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public final class q8 implements X509TrustManager {
    public final /* synthetic */ KeyStore a;

    public q8(KeyStore keyStore) {
        this.a = keyStore;
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        kb.f(x509CertificateArr, "chain");
        kb.f(str, "authType");
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws Exception {
        kb.f(x509CertificateArr, "certs");
        kb.f(str, "authType");
        try {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                x509Certificate.checkValidity();
            }
        } catch (Exception e) {
            try {
                KeyStore keyStore = this.a;
                if (kb.a(keyStore.getCertificate(keyStore.aliases().nextElement()).getPublicKey(), x509CertificateArr[0].getPublicKey())) {
                    return;
                }
            } catch (Exception unused) {
            }
            throw e;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return null;
    }
}
