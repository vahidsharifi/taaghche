package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class oy extends ImageSpan {
    public int a;
    public WeakReference<Drawable> b;

    public oy(py0 py0Var, int i) {
        super(py0Var);
        this.a = i;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        WeakReference<Drawable> weakReference = this.b;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable == null) {
            drawable = getDrawable();
            this.b = new WeakReference<>(drawable);
        }
        canvas.save();
        canvas.translate(this.a, ((paint.getFontMetricsInt().descent + paint.getFontMetricsInt().ascent) / 2) + (i5 - drawable.getBounds().bottom));
        drawable.draw(canvas);
        canvas.restore();
    }
}
