package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public class ry2 extends z93 {
    @Override // defpackage.z93
    public final void h(Canvas canvas, Paint paint) {
        if (this.p != null) {
            paint.setStyle(Paint.Style.STROKE);
            int iMin = Math.min(this.p.width(), this.p.height()) / 2;
            paint.setStrokeWidth(iMin / 12);
            canvas.drawCircle(this.p.centerX(), this.p.centerY(), iMin, paint);
        }
    }
}
