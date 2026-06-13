package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z93 extends yd3 {
    public Paint G;
    public int H;
    public int I;

    public z93() {
        e(-1);
        Paint paint = new Paint();
        this.G = paint;
        paint.setAntiAlias(true);
        this.G.setColor(this.H);
    }

    @Override // defpackage.yd3
    public final void b(Canvas canvas) {
        this.G.setColor(this.H);
        h(canvas, this.G);
    }

    @Override // defpackage.yd3
    public final int c() {
        return this.I;
    }

    @Override // defpackage.yd3
    public final void e(int i) {
        this.I = i;
        i();
    }

    public abstract void h(Canvas canvas, Paint paint);

    public final void i() {
        int i = this.o;
        int i2 = this.I;
        this.H = ((((i2 >>> 24) * (i + (i >> 7))) >> 8) << 24) | ((i2 << 8) >>> 8);
    }

    @Override // defpackage.yd3, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.o = i;
        i();
    }

    @Override // defpackage.yd3, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.G.setColorFilter(colorFilter);
    }
}
