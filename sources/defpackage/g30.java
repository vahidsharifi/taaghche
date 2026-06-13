package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public class g30 extends z93 {
    @Override // defpackage.z93
    public final void h(Canvas canvas, Paint paint) {
        if (this.p != null) {
            canvas.drawCircle(this.p.centerX(), this.p.centerY(), Math.min(r0.width(), this.p.height()) / 2, paint);
        }
    }
}
