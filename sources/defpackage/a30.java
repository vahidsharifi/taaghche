package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class a30 extends View {
    public int a;
    public int b;
    public float c;
    public Context d;
    public Path e;
    public Paint f;
    public float g;
    public float h;
    public float i;
    public String j;

    public a30(Context context, float f, int i, int i2) {
        super(context, null, 0);
        this.d = context;
        this.c = f;
        this.a = i;
        this.b = i2;
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        this.f.setStrokeWidth(1.0f);
        this.f.setTextAlign(Paint.Align.CENTER);
        this.f.setTextSize(this.c);
        this.f.getTextBounds("1000", 0, 4, new Rect());
        this.g = l.d(this.d, 4.0f) + r3.width();
        float fD = l.d(this.d, 36.0f);
        if (this.g < fD) {
            this.g = fD;
        }
        this.i = r3.height();
        this.h = this.g * 1.2f;
        this.e = new Path();
        float f2 = this.g;
        this.e.arcTo(new RectF(0.0f, 0.0f, f2, f2), 135.0f, 270.0f);
        this.e.lineTo(this.g / 2.0f, this.h);
        this.e.close();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f.setColor(this.b);
        canvas.drawPath(this.e, this.f);
        this.f.setColor(this.a);
        canvas.drawText(this.j, this.g / 2.0f, (this.i / 4.0f) + (this.h / 2.0f), this.f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension((int) this.g, (int) this.h);
    }

    public void setProgress(String str) {
        this.j = str;
        invalidate();
    }
}
