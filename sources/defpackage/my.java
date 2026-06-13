package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class my extends bm {
    public static final byte[] b = "my".getBytes(fo1.a);

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.bm
    public final Bitmap c(@NonNull yl ylVar, @NonNull Bitmap bitmap, int i, int i2) {
        Paint paint = co3.a;
        return (bitmap.getWidth() > i || bitmap.getHeight() > i2) ? co3.b(ylVar, bitmap, i, i2) : bitmap;
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        return obj instanceof my;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return -670243078;
    }
}
