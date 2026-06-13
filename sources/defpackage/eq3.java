package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.TintAwareDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class eq3 extends Drawable implements TintAwareDrawable {
    public Paint a;
    public float b;
    public float c;

    @Nullable
    public ColorFilter d;

    @Nullable
    public ColorStateList e;
    public PorterDuff.Mode f;

    public eq3() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = 1.0f;
        this.c = 0.0f;
        paint.setColor(-1);
        this.a.setStyle(Paint.Style.FILL);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 : getState()) {
            if (i2 == 16842908) {
                z2 = true;
            } else if (i2 == 16842910) {
                z = true;
            }
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter != null) {
            this.a.setColorFilter(colorFilter);
        } else if (this.e == null || this.f == null) {
            this.a.setColorFilter(null);
        } else {
            this.a.setColorFilter(new PorterDuffColorFilter(this.e.getColorForState(getState(), this.e.getDefaultColor()), this.f));
        }
        if (z) {
            if (z2) {
                canvas.drawRect(0.0f, (bounds.height() - (this.b * 2.0f)) - (this.c / 2.0f), bounds.width(), bounds.height() - (this.c / 2.0f), this.a);
                return;
            } else {
                canvas.drawRect(0.0f, (bounds.height() - this.b) - (this.c / 2.0f), bounds.width(), bounds.height() - (this.c / 2.0f), this.a);
                return;
            }
        }
        while (i < bounds.width()) {
            float f = i;
            float f2 = (this.b / 2.0f) + f;
            float fHeight = bounds.height();
            float f3 = this.b;
            canvas.drawCircle(f2, (fHeight - (f3 / 2.0f)) - (this.c / 2.0f), f3 / 2.0f, this.a);
            i = (int) ((this.b * 3.0f) + f);
        }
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
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.d = colorFilter;
        this.e = null;
        this.f = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(@NonNull int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintList(@Nullable ColorStateList colorStateList) {
        this.d = null;
        this.e = colorStateList;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.d = null;
        this.f = mode;
    }
}
