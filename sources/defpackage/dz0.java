package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class dz0 extends bm {
    public static final byte[] b = "dz0".getBytes(fo1.a);

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.bm
    public final Bitmap c(@NonNull yl ylVar, @NonNull Bitmap bitmap, int i, int i2) {
        return co3.b(ylVar, bitmap, i, i2);
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        return obj instanceof dz0;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return 1572326941;
    }
}
