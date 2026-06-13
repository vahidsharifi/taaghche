package defpackage;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public final class yy2 extends RippleDrawable implements uy2 {
    public final Drawable a;
    public int b;

    public yy2(ColorStateList colorStateList, Drawable drawable, int i) {
        super(colorStateList, drawable, i == 3 ? null : new ColorDrawable(-1));
        this.b = i;
        this.a = drawable;
    }

    @Override // defpackage.uy2
    public final void a() {
    }

    @Override // defpackage.uy2
    public final int c() {
        return this.b;
    }

    @Override // defpackage.uy2
    public final Drawable getBackground() {
        return this.a;
    }
}
