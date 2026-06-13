package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.graphics.drawable.TintAwareDrawable;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes.dex */
public final class m30 extends ml2 implements TintAwareDrawable {
    public long i = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    public long j = 1000;
    public DecelerateInterpolator k = new DecelerateInterpolator();
    public AccelerateDecelerateInterpolator l = new AccelerateDecelerateInterpolator();

    public m30() {
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setColor(-1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.b.setStrokeWidth(this.e);
        RectF rectF = new RectF(bounds);
        float f = (this.e / 2.0f) + this.g + 0.1f;
        rectF.inset(f, f);
        if (this.h != 4) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            float f2 = (jCurrentTimeMillis % r8) / this.j;
            float f3 = (jCurrentTimeMillis % r8) / this.i;
            float interpolation = (this.l.getInterpolation(Math.min(((f2 - f3) + 1.0f) % 1.0f, ((f3 - f2) + 1.0f) % 1.0f)) * 2.0f * 300.0f) + 30.0f;
            canvas.drawArc(rectF, (((f2 * 360.0f) - (interpolation / 2.0f)) + 360.0f) % 360.0f, interpolation, false, this.b);
        } else {
            canvas.drawArc(rectF, (this.k.getInterpolation(Math.min((System.currentTimeMillis() - this.a) / this.j, 1.0f)) * 360.0f) - 90.0f, this.f * 360.0f, false, this.b);
        }
        invalidateSelf();
    }
}
