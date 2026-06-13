package ir.taaghche.taaghche_epub.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import defpackage.by2;

/* JADX INFO: loaded from: classes3.dex */
public class Circle extends View {
    public Paint a;
    public Paint b;
    public Path c;
    public Path d;
    public int e;
    public int f;
    public float g;
    public boolean h;

    public Circle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Path getBorderPath() {
        if (this.d == null) {
            this.d = new Path();
            this.d.addCircle(getWidth() / 2, getHeight() / 2, (Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom()) - this.g) / 2.0f, Path.Direction.CW);
        }
        return this.d;
    }

    private Path getCirclePath() {
        if (this.c == null) {
            this.c = new Path();
            this.c.addCircle(getWidth() / 2, getHeight() / 2, Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f, Path.Direction.CW);
        }
        return this.c;
    }

    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(getCirclePath(), this.a);
        if (this.h) {
            canvas.drawPath(getBorderPath(), this.b);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d = null;
        this.c = null;
        invalidate();
    }

    public void setBorderWidth(float f) {
        this.g = f;
        this.b.setStrokeWidth(f);
        this.d = null;
        invalidate();
    }

    public void setColor(int i) {
        if (this.e != i) {
            this.e = i;
            Paint paint = this.a;
            if (paint != null) {
                paint.setColor(i);
            }
            invalidate();
        }
    }

    public void setStrokeColor(int i) {
        this.f = i;
        this.b.setColor(i);
        invalidate();
    }

    public Circle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, by2.b);
            this.e = typedArrayObtainStyledAttributes.getColor(2, ViewCompat.MEASURED_STATE_MASK);
            this.f = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.g = typedArrayObtainStyledAttributes.getDimension(1, 1.0f);
            this.h = typedArrayObtainStyledAttributes.getBoolean(3, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.e = ViewCompat.MEASURED_STATE_MASK;
            this.f = -1;
            this.h = false;
            this.g = 1.0f;
        }
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setColor(this.e);
        this.a.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.b.setColor(this.f);
        this.b.setStrokeWidth(this.g);
        this.b.setAntiAlias(true);
    }
}
