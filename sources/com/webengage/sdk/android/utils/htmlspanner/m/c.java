package com.webengage.sdk.android.utils.htmlspanner.m;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;
import com.webengage.sdk.android.utils.htmlspanner.n.c;

/* JADX INFO: loaded from: classes2.dex */
public class c implements LineBackgroundSpan {
    private int a;
    private int b;
    private com.webengage.sdk.android.utils.htmlspanner.n.a c;
    private boolean d;

    public c(com.webengage.sdk.android.utils.htmlspanner.n.a aVar, int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = aVar;
        this.d = z;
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
        if (this.d && this.c.a() != null) {
            paint.setColor(this.c.a().intValue());
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(i9, i3, i2, i5, paint);
        }
        if (this.d && this.c.b() != null) {
            paint.setColor(this.c.b().intValue());
        }
        int iB = (this.c.d() == null || this.c.d().c() != c.a.PX) ? 1 : this.c.d().b();
        paint.setStrokeWidth(iB);
        int i10 = i2 - iB;
        if (i6 <= this.a) {
            float f = i3;
            canvas.drawLine(i9, f, i10, f, paint);
        }
        if (i7 >= this.b) {
            float f2 = i5;
            canvas.drawLine(i9, f2, i10, f2, paint);
        }
        float f3 = i9;
        float f4 = i3;
        float f5 = i5;
        canvas.drawLine(f3, f4, f3, f5, paint);
        float f6 = i10;
        canvas.drawLine(f6, f4, f6, f5, paint);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
    }
}
