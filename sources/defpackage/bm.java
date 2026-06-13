package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class bm implements yn3<Bitmap> {
    @Override // defpackage.yn3
    @NonNull
    public final xw2<Bitmap> a(@NonNull Context context, @NonNull xw2<Bitmap> xw2Var, int i, int i2) {
        if (!ns3.i(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        yl ylVar = a.b(context).a;
        Bitmap bitmap = xw2Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(ylVar, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? xw2Var : am.b(bitmapC, ylVar);
    }

    public abstract Bitmap c(@NonNull yl ylVar, @NonNull Bitmap bitmap, int i, int i2);
}
