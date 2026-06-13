package androidx.cardview.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.RoundRectDrawableWithShadow;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(17)
public final class a extends c {

    /* JADX INFO: renamed from: androidx.cardview.widget.a$a, reason: collision with other inner class name */
    public class C0015a implements RoundRectDrawableWithShadow.RoundRectHelper {
        @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.RoundRectHelper
        public final void drawRoundRect(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // androidx.cardview.widget.c, androidx.cardview.widget.CardViewImpl
    public final void initStatic() {
        RoundRectDrawableWithShadow.r = new C0015a();
    }
}
