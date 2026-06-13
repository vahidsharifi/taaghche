package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class z92 extends View {
    public Paint a;
    public Paint b;
    public Path c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public a k;

    public enum a {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        NONE
    }

    public z92(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Path getNotePath() {
        float paddingLeft;
        float f;
        float paddingTop;
        float f2;
        float f3;
        float f4;
        a aVar = a.BOTTOM;
        a aVar2 = a.RIGHT;
        a aVar3 = a.LEFT;
        if (this.c == null) {
            this.c = new Path();
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            float paddingTop2 = getPaddingTop();
            float paddingLeft2 = getPaddingLeft();
            a aVar4 = this.k;
            a aVar5 = a.TOP;
            if (aVar4 == aVar5) {
                paddingTop2 += this.h;
            } else if (aVar4 == aVar3) {
                paddingLeft2 += this.h;
            }
            float f5 = paddingLeft2 + this.g;
            this.c.moveTo(f5, paddingTop2);
            a aVar6 = this.k;
            if (aVar6 == aVar5) {
                this.c.lineTo((((width - this.i) / 2.0f) + f5) - this.g, paddingTop2);
                float f6 = this.i;
                float f7 = (((width - f6) / 2.0f) - this.g) + f5;
                this.c.lineTo((f6 / 2.0f) + f7, paddingTop2 - this.h);
                float f8 = this.i;
                this.c.lineTo((f8 / 2.0f) + (f8 / 2.0f) + f7, paddingTop2);
                this.c.lineTo((getPaddingLeft() + width) - this.g, paddingTop2);
                float f9 = this.g;
                paddingLeft = (getPaddingLeft() + width) - f9;
                this.c.quadTo(paddingLeft + f9, paddingTop2, paddingLeft + f9, f9 + paddingTop2);
                f = this.g;
            } else if (aVar6 == aVar2) {
                this.c.lineTo(((getPaddingLeft() + width) - this.g) - this.h, paddingTop2);
                float f10 = this.g;
                paddingLeft = ((getPaddingLeft() + width) - f10) - this.h;
                this.c.quadTo(paddingLeft + f10, paddingTop2, paddingLeft + f10, f10 + paddingTop2);
                f = this.g;
            } else {
                this.c.lineTo((getWidth() - getPaddingRight()) - this.g, paddingTop2);
                float width2 = getWidth() - getPaddingRight();
                float f11 = this.g;
                paddingLeft = width2 - f11;
                this.c.quadTo(paddingLeft + f11, paddingTop2, paddingLeft + f11, f11 + paddingTop2);
                f = this.g;
            }
            float f12 = paddingLeft + f;
            float f13 = paddingTop2 + f;
            a aVar7 = this.k;
            if (aVar7 == aVar2) {
                this.c.lineTo(f12, (((height - this.i) / 2.0f) + f13) - this.g);
                float f14 = this.i;
                float f15 = (((height - f14) / 2.0f) - this.g) + f13;
                this.c.lineTo(this.h + f12, (f14 / 2.0f) + f15);
                float f16 = this.i;
                this.c.lineTo(f12, (f16 / 2.0f) + (f16 / 2.0f) + f15);
                this.c.lineTo(f12, (getPaddingTop() + height) - this.g);
                float f17 = this.g;
                paddingTop = (getPaddingTop() + height) - f17;
                this.c.quadTo(f12, paddingTop + f17, f12 - f17, f17 + paddingTop);
                f2 = this.g;
            } else if (aVar7 == aVar) {
                this.c.lineTo(f12, ((getPaddingTop() + height) - this.g) - this.h);
                float f18 = this.g;
                paddingTop = ((getPaddingTop() + height) - f18) - this.h;
                this.c.quadTo(f12, paddingTop + f18, f12 - f18, f18 + paddingTop);
                f2 = this.g;
            } else {
                this.c.lineTo(f12, (getHeight() - getPaddingBottom()) - this.g);
                float height2 = getHeight() - getPaddingBottom();
                float f19 = this.g;
                paddingTop = height2 - f19;
                this.c.quadTo(f12, paddingTop + f19, f12 - f19, f19 + paddingTop);
                f2 = this.g;
            }
            float f20 = paddingTop + f2;
            a aVar8 = this.k;
            if (aVar8 == aVar) {
                Path path = this.c;
                float paddingLeft3 = getPaddingLeft();
                float f21 = this.i;
                path.lineTo(((width - f21) / 2.0f) + paddingLeft3 + f21, f20);
                float paddingLeft4 = getPaddingLeft();
                float f22 = this.i;
                float f23 = ((width - f22) / 2.0f) + paddingLeft4 + f22;
                this.c.lineTo(f23 - (f22 / 2.0f), this.h + f20);
                float f24 = this.i;
                this.c.lineTo((f23 - (f24 / 2.0f)) - (f24 / 2.0f), f20);
                this.c.lineTo(getPaddingLeft() + this.g, f20);
                float paddingLeft5 = getPaddingLeft();
                float f25 = this.g;
                f3 = paddingLeft5 + f25;
                this.c.quadTo(f3 - f25, f20, f3 - f25, f20 - f25);
                f4 = this.g;
            } else if (aVar8 == aVar3) {
                this.c.lineTo(getPaddingLeft() + this.g + this.h, f20);
                float paddingLeft6 = getPaddingLeft();
                float f26 = this.g;
                f3 = paddingLeft6 + f26 + this.h;
                this.c.quadTo(f3 - f26, f20, f3 - f26, f20 - f26);
                f4 = this.g;
            } else {
                this.c.lineTo(getPaddingLeft() + this.g, f20);
                float paddingLeft7 = getPaddingLeft();
                float f27 = this.g;
                f3 = paddingLeft7 + f27;
                this.c.quadTo(f3 - f27, f20, f3 - f27, f20 - f27);
                f4 = this.g;
            }
            float f28 = f3 - f4;
            a aVar9 = this.k;
            if (aVar9 == aVar3) {
                float f29 = height / 2.0f;
                this.c.lineTo(f28, (this.i / 2.0f) + getPaddingTop() + f29);
                float f30 = this.i;
                float paddingTop3 = (f30 / 2.0f) + getPaddingTop() + f29;
                this.c.lineTo(f28 - this.h, paddingTop3 - (f30 / 2.0f));
                float f31 = this.i;
                this.c.lineTo(f28, (paddingTop3 - (f31 / 2.0f)) - (f31 / 2.0f));
                this.c.lineTo(f28, getPaddingTop() + this.g);
                float paddingTop4 = getPaddingTop();
                float f32 = this.g;
                float f33 = paddingTop4 + f32;
                this.c.quadTo(f28, f33 - f32, f28 + f32, f33 - f32);
            } else if (aVar9 == aVar5) {
                this.c.lineTo(f28, getPaddingTop() + this.g + this.h);
                float paddingTop5 = getPaddingTop();
                float f34 = this.g;
                float f35 = paddingTop5 + f34 + this.h;
                this.c.quadTo(f28, f35 - f34, f28 + f34, f35 - f34);
            } else {
                this.c.lineTo(f28, getPaddingTop() + this.g);
                float paddingTop6 = getPaddingTop();
                float f36 = this.g;
                float f37 = paddingTop6 + f36;
                this.c.quadTo(f28, f37 - f36, f28 + f36, f37 - f36);
            }
            this.c.close();
        }
        return this.c;
    }

    public float getPointerHeight() {
        return this.h;
    }

    public float getPointerWidth() {
        return this.i;
    }

    public float getRadius() {
        return this.g;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(getNotePath(), this.a);
        if (this.j) {
            canvas.drawPath(getNotePath(), this.b);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = null;
        invalidate();
    }

    public void setBorderWidth(float f) {
        this.f = f;
        this.b.setStrokeWidth(f);
        invalidate();
    }

    public void setColor(int i) {
        if (this.d != i) {
            this.d = i;
            Paint paint = this.a;
            if (paint != null) {
                paint.setColor(i);
            }
            invalidate();
        }
    }

    public void setDirection(a aVar) {
        this.k = aVar;
        this.c = null;
        invalidate();
    }

    public void setPointerHeight(float f) {
        this.h = f;
        this.c = null;
        invalidate();
    }

    public void setPointerWidth(float f) {
        this.i = f;
        this.c = null;
        invalidate();
    }

    public void setRadius(float f) {
        this.g = f;
        this.c = null;
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.e = i;
        this.b.setColor(i);
        invalidate();
    }

    public z92(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a aVar = a.BOTTOM;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, by2.d);
            this.d = typedArrayObtainStyledAttributes.getColor(7, 0);
            this.e = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.f = typedArrayObtainStyledAttributes.getDimension(1, 2.0f);
            this.g = typedArrayObtainStyledAttributes.getDimension(2, 4.0f);
            this.j = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.h = typedArrayObtainStyledAttributes.getDimension(5, 20.0f);
            this.i = typedArrayObtainStyledAttributes.getDimension(6, 30.0f);
            int i2 = typedArrayObtainStyledAttributes.getInt(4, 3);
            if (i2 == 0) {
                this.k = a.LEFT;
            } else if (i2 == 1) {
                this.k = a.TOP;
            } else if (i2 == 2) {
                this.k = a.RIGHT;
            } else if (i2 == 3 || i2 != 4) {
                this.k = aVar;
            } else {
                this.k = a.NONE;
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.d = 0;
            this.e = -1;
            this.j = false;
            this.g = 4.0f;
            this.f = 2.0f;
            this.h = 20.0f;
            this.i = 30.0f;
            this.k = aVar;
        }
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setColor(this.d);
        this.a.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.b.setColor(this.e);
        this.b.setStrokeWidth(this.f);
        this.b.setAntiAlias(true);
    }
}
