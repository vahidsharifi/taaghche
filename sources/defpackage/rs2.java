package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public class rs2 extends z93 {
    @Override // defpackage.z93
    public final void h(Canvas canvas, Paint paint) {
        Rect rect = this.p;
        if (rect != null) {
            canvas.drawRect(rect, paint);
        }
    }
}
