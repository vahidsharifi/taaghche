package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import androidx.annotation.RequiresApi;
import defpackage.ec0;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(19)
public final class dc0 implements bc0 {
    @Override // defpackage.bc0
    public final String a() {
        return "RSA/ECB/PKCS1Padding/2048";
    }

    @Override // defpackage.bc0
    @SuppressLint({"InlinedApi", "TrulyRandom"})
    public final void b(ec0.e eVar, String str, Context context) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, 1);
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(new KeyPairGeneratorSpec.Builder(context).setAlias(str).setSubject(new X500Principal(th3.a("CN=", str))).setStartDate(new Date()).setEndDate(calendar.getTime()).setSerialNumber(BigInteger.TEN).setKeySize(2048).build());
        keyPairGenerator.generateKeyPair();
    }

    @Override // defpackage.bc0
    public final byte[] c(ec0.e eVar, int i, KeyStore.Entry entry, byte[] bArr) {
        ec0.a.C0133a c0133a = (ec0.a.C0133a) ((ec0.a) eVar).a("RSA/ECB/PKCS1Padding", i >= 23 ? "AndroidKeyStoreBCWorkaround" : "AndroidOpenSSL");
        c0133a.b(2, ((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
        return c0133a.a(bArr);
    }

    @Override // defpackage.bc0
    public final byte[] d(ec0.e eVar, int i, KeyStore.Entry entry, byte[] bArr) throws CertificateNotYetValidException, InvalidKeyException {
        ec0.d dVarA = ((ec0.a) eVar).a("RSA/ECB/PKCS1Padding", i >= 23 ? "AndroidKeyStoreBCWorkaround" : "AndroidOpenSSL");
        X509Certificate x509Certificate = (X509Certificate) ((KeyStore.PrivateKeyEntry) entry).getCertificate();
        try {
            x509Certificate.checkValidity();
            ec0.a.C0133a c0133a = (ec0.a.C0133a) dVarA;
            c0133a.b(1, x509Certificate.getPublicKey());
            return c0133a.a(bArr);
        } catch (CertificateExpiredException e) {
            throw new InvalidKeyException(e);
        }
    }
}
