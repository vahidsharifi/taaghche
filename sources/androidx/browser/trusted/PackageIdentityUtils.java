package androidx.browser.trusted;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import defpackage.sl3;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PackageIdentityUtils {

    public interface SignaturesCompat {
        @Nullable
        List<byte[]> getFingerprintsForPackage(String str, PackageManager packageManager);

        boolean packageMatchesToken(String str, PackageManager packageManager, sl3 sl3Var);
    }

    @RequiresApi(28)
    public static class a implements SignaturesCompat {
        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        @Nullable
        public final List<byte[]> getFingerprintsForPackage(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            ArrayList arrayList = new ArrayList();
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                for (Signature signature : signingInfo.getApkContentsSigners()) {
                    arrayList.add(PackageIdentityUtils.a(signature));
                }
            } else {
                arrayList.add(PackageIdentityUtils.a(signingInfo.getSigningCertificateHistory()[0]));
            }
            return arrayList;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<byte[]>] */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List<byte[]>] */
        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public final boolean packageMatchesToken(String str, PackageManager packageManager, sl3 sl3Var) throws PackageManager.NameNotFoundException, IOException {
            List<byte[]> fingerprintsForPackage = getFingerprintsForPackage(str, packageManager);
            if (((ArrayList) fingerprintsForPackage).size() != 1) {
                return sl3Var.equals(sl3.a(str, fingerprintsForPackage));
            }
            sl3Var.b();
            String str2 = sl3Var.b;
            if (str2 == null) {
                throw new IllegalStateException();
            }
            if (!str2.equals(str)) {
                return false;
            }
            sl3Var.b();
            ?? r0 = sl3Var.c;
            if (r0 != 0) {
                return packageManager.hasSigningCertificate(str, Arrays.copyOf((byte[]) r0.get(0), ((byte[]) sl3Var.c.get(0)).length), 1);
            }
            throw new IllegalStateException();
        }
    }

    public static class b implements SignaturesCompat {
        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        @Nullable
        @SuppressLint({"PackageManagerGetSignatures"})
        public final List<byte[]> getFingerprintsForPackage(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                byte[] bArrA = PackageIdentityUtils.a(signature);
                if (bArrA == null) {
                    return null;
                }
                arrayList.add(bArrA);
            }
            return arrayList;
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public final boolean packageMatchesToken(String str, PackageManager packageManager, sl3 sl3Var) throws PackageManager.NameNotFoundException {
            List<byte[]> fingerprintsForPackage = getFingerprintsForPackage(str, packageManager);
            if (fingerprintsForPackage == null) {
                return false;
            }
            return sl3Var.equals(sl3.a(str, fingerprintsForPackage));
        }
    }

    @Nullable
    public static byte[] a(Signature signature) {
        try {
            return MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
