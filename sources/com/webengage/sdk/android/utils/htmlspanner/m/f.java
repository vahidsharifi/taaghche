package com.webengage.sdk.android.utils.htmlspanner.m;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;
import com.webengage.sdk.android.utils.htmlspanner.n.c;

/* JADX INFO: loaded from: classes2.dex */
public class f implements LineBackgroundSpan {
    private int a;
    private int b;
    private com.webengage.sdk.android.utils.htmlspanner.n.a c;

    public f(com.webengage.sdk.android.utils.htmlspanner.n.a aVar, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = aVar;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        int iA = 0;
        if (this.c.m() != null) {
            com.webengage.sdk.android.utils.htmlspanner.n.c cVarM = this.c.m();
            if (cVarM.c() == c.a.PX) {
                if (cVarM.b() > 0) {
                    iA = cVarM.b();
                }
            } else if (cVarM.a() > 0.0f) {
                iA = (int) (cVarM.a() * 10.0f);
            }
            iA--;
        }
        int i9 = iA > 0 ? i + iA : i;
        int color = paint.getColor();
        float strokeWidth = paint.getStrokeWidth();
        paint.setColor(Color.parseColor("#000000"));
        if (this.c.b() != null) {
            paint.setColor(this.c.b().intValue());
        }
        paint.setStrokeWidth((this.c.d() == null || this.c.d().c() != c.a.PX) ? 1 : this.c.d().b());
        paint.setStyle(Paint.Style.STROKE);
        float f = (i5 + i3) / 2;
        canvas.drawLine(i9, f, i2 - r5, f, paint);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
    }
}
