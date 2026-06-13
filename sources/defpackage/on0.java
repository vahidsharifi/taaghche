package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class on0 implements ix2<Drawable, byte[]> {
    public final yl a;
    public final ix2<Bitmap, byte[]> b;
    public final ix2<f61, byte[]> c;

    public on0(@NonNull yl ylVar, @NonNull ix2<Bitmap, byte[]> ix2Var, @NonNull ix2<f61, byte[]> ix2Var2) {
        this.a = ylVar;
        this.b = ix2Var;
        this.c = ix2Var2;
    }

    @Override // defpackage.ix2
    @Nullable
    public final xw2<byte[]> a(@NonNull xw2<Drawable> xw2Var, @NonNull sc2 sc2Var) {
        Drawable drawable = xw2Var.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(am.b(((BitmapDrawable) drawable).getBitmap(), this.a), sc2Var);
        }
        if (drawable instanceof f61) {
            return this.c.a(xw2Var, sc2Var);
        }
        return null;
    }
}
