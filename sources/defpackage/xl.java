package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class xl extends eh1<Bitmap> {
    public xl(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.eh1
    public final void c(Bitmap bitmap) {
        ((ImageView) this.a).setImageBitmap(bitmap);
    }
}
