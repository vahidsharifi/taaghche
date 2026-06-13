package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class am implements xw2<Bitmap>, ki1 {
    public final Bitmap a;
    public final yl b;

    public am(@NonNull Bitmap bitmap, @NonNull yl ylVar) {
        if (bitmap == null) {
            throw new NullPointerException("Bitmap must not be null");
        }
        this.a = bitmap;
        if (ylVar == null) {
            throw new NullPointerException("BitmapPool must not be null");
        }
        this.b = ylVar;
    }

    @Nullable
    public static am b(@Nullable Bitmap bitmap, @NonNull yl ylVar) {
        if (bitmap == null) {
            return null;
        }
        return new am(bitmap, ylVar);
    }

    @Override // defpackage.ki1
    public final void a() {
        this.a.prepareToDraw();
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // defpackage.xw2
    @NonNull
    public final Bitmap get() {
        return this.a;
    }

    @Override // defpackage.xw2
    public final int getSize() {
        return ns3.d(this.a);
    }

    @Override // defpackage.xw2
    public final void recycle() {
        this.b.a(this.a);
    }
}
