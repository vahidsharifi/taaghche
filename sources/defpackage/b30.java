package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class b30 extends bm {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(fo1.a);

    @Override // defpackage.fo1
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.bm
    public final Bitmap c(@NonNull yl ylVar, @NonNull Bitmap bitmap, int i, int i2) {
        Bitmap bitmapB;
        Paint paint = co3.a;
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap.Config configC = co3.c(bitmap);
        if (configC.equals(bitmap.getConfig())) {
            bitmapB = bitmap;
        } else {
            bitmapB = ylVar.b(bitmap.getWidth(), bitmap.getHeight(), configC);
            new Canvas(bitmapB).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Bitmap bitmapB2 = ylVar.b(iMin, iMin, co3.c(bitmap));
        bitmapB2.setHasAlpha(true);
        Lock lock = co3.e;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapB2);
            canvas.drawCircle(f2, f2, f2, co3.b);
            canvas.drawBitmap(bitmapB, (Rect) null, rectF, co3.c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapB.equals(bitmap)) {
                ylVar.a(bitmapB);
            }
            return bitmapB2;
        } catch (Throwable th) {
            co3.e.unlock();
            throw th;
        }
    }

    @Override // defpackage.fo1
    public final boolean equals(Object obj) {
        return obj instanceof b30;
    }

    @Override // defpackage.fo1
    public final int hashCode() {
        return 1101716364;
    }
}
