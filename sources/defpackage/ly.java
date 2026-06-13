package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class ly extends bm {
    public static final byte[] b = "ly".getBytes(fo1.a);

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.bm
    public final Bitmap c(@NonNull yl ylVar, @NonNull Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        Paint paint = co3.a;
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i2 > bitmap.getHeight() * i) {
            width = i2 / bitmap.getHeight();
            width2 = (i - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i / bitmap.getWidth();
            height = (i2 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapB = ylVar.b(i, i2, co3.d(bitmap));
        bitmapB.setHasAlpha(bitmap.hasAlpha());
        co3.a(bitmap, bitmapB, matrix);
        return bitmapB;
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        return obj instanceof ly;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return -599754482;
    }
}
