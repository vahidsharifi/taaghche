package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class u92 extends sn0<Drawable> {
    public u92(Drawable drawable) {
        super(drawable);
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<Drawable> c() {
        return this.a.getClass();
    }

    @Override // defpackage.xw2
    public final int getSize() {
        return Math.max(1, this.a.getIntrinsicHeight() * this.a.getIntrinsicWidth() * 4);
    }

    @Override // defpackage.xw2
    public final void recycle() {
    }
}
