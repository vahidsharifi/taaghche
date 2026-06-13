package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.core.internal.view.SupportMenu;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class jx0 extends FrameLayout {
    public final Paint a;
    public RectF b;
    public float c;

    public jx0(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        kb.f(attributeSet, "attrs");
        new LinkedHashMap();
        super(context, attributeSet);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(20.0f);
        paint.setColor(SupportMenu.CATEGORY_MASK);
        this.b = new RectF(20.0f, 20.0f, 220.0f, 220.0f);
    }

    public final float getArcAngle() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kb.f(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.b;
        if (rectF != null) {
            canvas.drawArc(rectF, 90.0f, this.c, false, this.a);
        } else {
            kb.m("mRect");
            throw null;
        }
    }

    public final void setArcAngle(float f) {
        this.c = f;
    }
}
