package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d30 extends ae3 {
    @Override // defpackage.ae3
    public final void h(Canvas canvas) {
        for (int i = 0; i < j(); i++) {
            yd3 yd3VarI = i(i);
            int iSave = canvas.save();
            canvas.rotate((i * 360) / j(), getBounds().centerX(), getBounds().centerY());
            yd3VarI.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // defpackage.ae3, defpackage.yd3, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        double dWidth = rectA.width();
        Double.isNaN(dWidth);
        double dJ = j();
        Double.isNaN(dJ);
        int i = (int) (((dWidth * 3.141592653589793d) / 3.5999999046325684d) / dJ);
        int iCenterX = rectA.centerX() - i;
        int iCenterX2 = rectA.centerX() + i;
        for (int i2 = 0; i2 < j(); i2++) {
            yd3 yd3VarI = i(i2);
            int i3 = rectA.top;
            yd3VarI.f(iCenterX, i3, iCenterX2, (i * 2) + i3);
        }
    }
}
