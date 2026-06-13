package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class ll2 extends ml2 {
    public long i = 800;
    public long j = 500;
    public AccelerateDecelerateInterpolator k = new AccelerateDecelerateInterpolator();

    public ll2() {
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(-1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.h;
        if (i == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            long j = this.i;
            long j2 = jCurrentTimeMillis % (j + this.j);
            float f = j;
            canvas.drawRect(this.k.getInterpolation(Math.max(0.0f, (j2 - r7) / f)) * bounds.width(), this.g, (j2 / f) * bounds.width(), bounds.height(), this.b);
        } else if (i == 3) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.a;
            long j3 = this.i;
            long j4 = jCurrentTimeMillis2 % (j3 + this.j);
            float f2 = j3;
            canvas.drawRect((1.0f - (j4 / f2)) * bounds.width(), this.g, (1.0f - this.k.getInterpolation(Math.max(0.0f, (j4 - r7) / f2))) * bounds.width(), bounds.height(), this.b);
        } else {
            canvas.drawRect(0.0f, this.g, this.f * bounds.width(), bounds.height(), this.b);
        }
        invalidateSelf();
    }
}
