package defpackage;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.RequiresApi;
import defpackage.ec0;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Calendar;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(23)
public final class ac0 implements bc0 {
    @Override // defpackage.bc0
    public final String a() {
        return "AES/CBC/PKCS7Padding/256";
    }

    @Override // defpackage.bc0
    public final void b(ec0.e eVar, String str, Context context) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, 1);
        ((ec0.a) eVar).getClass();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setKeySize(256).setKeyValidityForOriginationEnd(calendar.getTime()).build());
        keyGenerator.generateKey();
    }

    @Override // defpackage.bc0
    public final byte[] c(ec0.e eVar, int i, KeyStore.Entry entry, byte[] bArr) throws InvalidKeyException, InvalidAlgorithmParameterException {
        ec0.a.C0133a c0133a = (ec0.a.C0133a) ((ec0.a) eVar).a("AES/CBC/PKCS7Padding", "AndroidKeyStoreBCWorkaround");
        int blockSize = c0133a.a.getBlockSize();
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr, 0, blockSize);
        c0133a.a.init(2, ((KeyStore.SecretKeyEntry) entry).getSecretKey(), ivParameterSpec);
        return c0133a.a.doFinal(bArr, blockSize, bArr.length - blockSize);
    }

    @Override // defpackage.bc0
    public final byte[] d(ec0.e eVar, int i, KeyStore.Entry entry, byte[] bArr) {
        ec0.a.C0133a c0133a = (ec0.a.C0133a) ((ec0.a) eVar).a("AES/CBC/PKCS7Padding", "AndroidKeyStoreBCWorkaround");
        c0133a.b(1, ((KeyStore.SecretKeyEntry) entry).getSecretKey());
        byte[] iv = c0133a.a.getIV();
        byte[] bArrA = c0133a.a(bArr);
        byte[] bArr2 = new byte[iv.length + bArrA.length];
        System.arraycopy(iv, 0, bArr2, 0, iv.length);
        System.arraycopy(bArrA, 0, bArr2, iv.length, bArrA.length);
        return bArr2;
    }
}
