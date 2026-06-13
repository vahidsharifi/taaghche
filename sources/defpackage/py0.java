package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public final class py0 extends Drawable {
    public Bitmap a;
    public int b;
    public int c;
    public Paint d = new Paint(1);

    public py0(Bitmap bitmap, int i) {
        this.a = bitmap;
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        double d = iRed;
        Double.isNaN(d);
        Double.isNaN(d);
        double d2 = iGreen;
        Double.isNaN(d2);
        Double.isNaN(d2);
        double d3 = d2 * 0.587d;
        double d4 = iBlue;
        Double.isNaN(d4);
        Double.isNaN(d4);
        if (1.0d - (((d4 * 0.114d) + (d3 + (d * 0.299d))) / 255.0d) >= 0.5d) {
            this.d.setColorFilter(new PorterDuffColorFilter(Color.argb(100, Color.red(i), Color.green(i), Color.blue(i)), PorterDuff.Mode.SRC_OVER));
        } else {
            this.d.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        }
        if (bitmap != null) {
            this.b = bitmap.getWidth();
            this.c = bitmap.getHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
