package com.warkiz.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import defpackage.l;

/* JADX INFO: loaded from: classes2.dex */
public class ArrowView extends View {
    public final int a;
    public final int b;
    public final Path c;
    public final Paint d;

    public ArrowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.a, this.b);
    }

    public void setColor(int i) {
        this.d.setColor(i);
        invalidate();
    }

    public ArrowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int iD = l.d(context, 12.0f);
        this.a = iD;
        int iD2 = l.d(context, 7.0f);
        this.b = iD2;
        Path path = new Path();
        this.c = path;
        path.moveTo(0.0f, 0.0f);
        path.lineTo(iD, 0.0f);
        path.lineTo(iD / 2.0f, iD2);
        path.close();
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        paint.setStrokeWidth(1.0f);
    }
}
