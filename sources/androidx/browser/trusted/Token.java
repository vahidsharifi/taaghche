package androidx.browser.trusted;

import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.PackageIdentityUtils;
import defpackage.sl3;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Token {
    private static final String TAG = "Token";

    @NonNull
    private final sl3 mContents;

    private Token(@NonNull sl3 sl3Var) {
        this.mContents = sl3Var;
    }

    @Nullable
    public static Token create(@NonNull String str, @NonNull PackageManager packageManager) {
        List<byte[]> fingerprintsForPackage;
        try {
            fingerprintsForPackage = (Build.VERSION.SDK_INT >= 28 ? new PackageIdentityUtils.a() : new PackageIdentityUtils.b()).getFingerprintsForPackage(str, packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            fingerprintsForPackage = null;
        }
        if (fingerprintsForPackage == null) {
            return null;
        }
        try {
            return new Token(sl3.a(str, fingerprintsForPackage));
        } catch (IOException unused2) {
            return null;
        }
    }

    @NonNull
    public static Token deserialize(@NonNull byte[] bArr) {
        return new Token(new sl3(bArr));
    }

    public boolean matches(@NonNull String str, @NonNull PackageManager packageManager) {
        try {
            return (Build.VERSION.SDK_INT >= 28 ? new PackageIdentityUtils.a() : new PackageIdentityUtils.b()).packageMatchesToken(str, packageManager, this.mContents);
        } catch (PackageManager.NameNotFoundException | IOException unused) {
            return false;
        }
    }

    @NonNull
    public byte[] serialize() {
        byte[] bArr = this.mContents.a;
        return Arrays.copyOf(bArr, bArr.length);
    }
}
