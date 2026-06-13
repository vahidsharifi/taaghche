package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class qn0 extends eh1<Drawable> {
    public qn0(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.eh1
    public final void c(@Nullable Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }
}
