package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import carbon.animation.AnimatedColorStateList;

/* JADX INFO: loaded from: classes.dex */
public final class m50 extends Drawable implements e5 {
    public AnimatedColorStateList a;

    public m50(AnimatedColorStateList animatedColorStateList) {
        this.a = animatedColorStateList;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        canvas.drawColor(this.a.getColorForState(getState(), this.a.getDefaultColor()));
    }

    @Override // android.graphics.drawable.Drawable, defpackage.e5
    public final int getAlpha() {
        return (this.a.getColorForState(getState(), this.a.getDefaultColor()) >> 24) & 255;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(@NonNull int[] iArr) {
        this.a.c(iArr);
        return super.setState(iArr);
    }
}
