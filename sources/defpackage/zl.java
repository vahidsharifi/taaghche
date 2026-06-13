package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class zl implements yl {
    @Override // defpackage.yl
    public void a(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.yl
    @NonNull
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.yl
    public final void c(int i) {
    }

    @Override // defpackage.yl
    public final void d() {
    }

    @Override // defpackage.yl
    @NonNull
    public final Bitmap e(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }
}
