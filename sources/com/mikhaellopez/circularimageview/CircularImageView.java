package com.mikhaellopez.circularimageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import defpackage.et;
import defpackage.fm1;
import defpackage.i30;
import defpackage.kb;
import defpackage.nu;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class CircularImageView extends AppCompatImageView {
    public Drawable A;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public int g;
    public Integer h;
    public Integer i;
    public a j;
    public float k;
    public int l;
    public Integer m;
    public Integer n;
    public a o;
    public float p;
    public int q;
    public b r;
    public boolean s;
    public ColorFilter y;
    public Bitmap z;

    public enum a {
        LEFT_TO_RIGHT(1),
        RIGHT_TO_LEFT(2),
        TOP_TO_BOTTOM(3),
        BOTTOM_TO_TOP(4);

        public final int a;

        a(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            return (a[]) Arrays.copyOf(values(), 4);
        }
    }

    public enum b {
        CENTER(1),
        TOP(2),
        BOTTOM(3),
        START(4),
        END(5);

        public final int a;

        b(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            return (b[]) Arrays.copyOf(values(), 5);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.valuesCustom().length];
            iArr[0] = 1;
            iArr[1] = 2;
            iArr[2] = 3;
            iArr[3] = 4;
            int[] iArr2 = new int[b.valuesCustom().length];
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 3;
            iArr2[3] = 4;
            iArr2[4] = 5;
            int[] iArr3 = new int[ImageView.ScaleType.values().length];
            iArr3[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            iArr3[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            iArr3[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            a = iArr3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kb.f(context, "context");
    }

    private final void setCivColorFilter(ColorFilter colorFilter) {
        if (kb.a(this.y, colorFilter)) {
            return;
        }
        this.y = colorFilter;
        if (colorFilter != null) {
            this.A = null;
            invalidate();
        }
    }

    public final LinearGradient a(int i, int i2, a aVar) {
        float width;
        float width2;
        float height;
        float height2;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                width2 = getWidth();
            } else {
                if (iOrdinal == 2) {
                    height2 = getHeight();
                    width2 = 0.0f;
                    height = 0.0f;
                    width = 0.0f;
                    return new LinearGradient(width2, height, width, height2, i, i2, Shader.TileMode.CLAMP);
                }
                if (iOrdinal != 3) {
                    width2 = 0.0f;
                } else {
                    height = getHeight();
                    width2 = 0.0f;
                    width = 0.0f;
                }
            }
            height = 0.0f;
            width = 0.0f;
        } else {
            width = getWidth();
            width2 = 0.0f;
            height = 0.0f;
        }
        height2 = 0.0f;
        return new LinearGradient(width2, height, width, height2, i, i2, Shader.TileMode.CLAMP);
    }

    public final void b() {
        int iIntValue = (this.k > 0.0f ? 1 : (this.k == 0.0f ? 0 : -1)) == 0 ? this.g : this.l;
        Paint paint = this.b;
        Integer num = this.m;
        int iIntValue2 = num == null ? iIntValue : num.intValue();
        Integer num2 = this.n;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        paint.setShader(a(iIntValue2, iIntValue, this.o));
    }

    public final void c() {
        Paint paint = this.d;
        Integer num = this.h;
        int iIntValue = num == null ? this.g : num.intValue();
        Integer num2 = this.i;
        paint.setShader(a(iIntValue, num2 == null ? this.g : num2.intValue(), this.j));
    }

    public final a d(int i) {
        if (i == 1) {
            return a.LEFT_TO_RIGHT;
        }
        if (i == 2) {
            return a.RIGHT_TO_LEFT;
        }
        if (i == 3) {
            return a.TOP_TO_BOTTOM;
        }
        if (i == 4) {
            return a.BOTTOM_TO_TOP;
        }
        throw new IllegalArgumentException(kb.l("This value is not supported for GradientDirection: ", Integer.valueOf(i)));
    }

    public final void e() {
        if (this.z != null) {
            f();
        }
        int iMin = Math.min(getWidth() - (getPaddingRight() + getPaddingLeft()), getHeight() - (getPaddingBottom() + getPaddingTop()));
        this.f = iMin;
        this.e = ((int) (iMin - (this.k * 2))) / 2;
        c();
        b();
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(!this.s ? new i30(this) : null);
        }
        invalidate();
    }

    public final void f() {
        Matrix matrix;
        float width;
        float height;
        Matrix matrix2;
        float height2;
        Bitmap bitmap = this.z;
        if (bitmap == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        int i = c.a[getScaleType().ordinal()];
        float width2 = 0.0f;
        if (i == 1) {
            int i2 = this.f;
            matrix = new Matrix();
            if (bitmap.getWidth() * i2 > bitmap.getHeight() * i2) {
                float f = i2;
                width = f / bitmap.getHeight();
                width2 = (f - (bitmap.getWidth() * width)) * 0.5f;
                height = 0.0f;
            } else {
                float f2 = i2;
                width = f2 / bitmap.getWidth();
                height = (f2 - (bitmap.getHeight() * width)) * 0.5f;
            }
            matrix.setScale(width, width);
            matrix.postTranslate(width2, height);
        } else if (i == 2) {
            int i3 = this.f;
            matrix = new Matrix();
            if (bitmap.getWidth() > i3 || bitmap.getHeight() > i3) {
                float f3 = i3;
                float width3 = f3 / bitmap.getWidth();
                height2 = f3 / bitmap.getHeight();
                if (width3 <= height2) {
                    height2 = width3;
                }
            } else {
                height2 = 1.0f;
            }
            float f4 = i3;
            float fG = nu.g((f4 - (bitmap.getWidth() * height2)) * 0.5f);
            float fG2 = nu.g((f4 - (bitmap.getHeight() * height2)) * 0.5f);
            matrix.setScale(height2, height2);
            matrix.postTranslate(fG, fG2);
        } else {
            if (i != 3) {
                matrix2 = new Matrix();
                bitmapShader.setLocalMatrix(matrix2);
                this.a.setShader(bitmapShader);
                this.a.setColorFilter(this.y);
            }
            int i4 = this.f;
            matrix = new Matrix();
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            RectF rectF2 = new RectF();
            float f5 = i4;
            rectF2.set(0.0f, 0.0f, f5, f5);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        }
        matrix2 = matrix;
        bitmapShader.setLocalMatrix(matrix2);
        this.a.setShader(bitmapShader);
        this.a.setColorFilter(this.y);
    }

    public final int getBorderColor() {
        return this.l;
    }

    public final a getBorderColorDirection() {
        return this.o;
    }

    public final Integer getBorderColorEnd() {
        return this.n;
    }

    public final Integer getBorderColorStart() {
        return this.m;
    }

    public final float getBorderWidth() {
        return this.k;
    }

    public final int getCircleColor() {
        return this.g;
    }

    public final a getCircleColorDirection() {
        return this.j;
    }

    public final Integer getCircleColorEnd() {
        return this.i;
    }

    public final Integer getCircleColorStart() {
        return this.h;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        ImageView.ScaleType scaleType = super.getScaleType();
        return scaleType == null ? ImageView.ScaleType.CENTER_CROP : scaleType;
    }

    public final int getShadowColor() {
        return this.q;
    }

    public final boolean getShadowEnable() {
        return this.s;
    }

    public final b getShadowGravity() {
        return this.r;
    }

    public final float getShadowRadius() {
        return this.p;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        kb.f(canvas, "canvas");
        if (!kb.a(this.A, getDrawable())) {
            Drawable drawable = getDrawable();
            this.A = drawable;
            Bitmap bitmapCreateScaledBitmap = null;
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 21 && (drawable instanceof VectorDrawable)) {
                    VectorDrawable vectorDrawable = (VectorDrawable) drawable;
                    bitmapCreateScaledBitmap = Bitmap.createBitmap(getScaleType() == ImageView.ScaleType.CENTER_INSIDE ? vectorDrawable.getIntrinsicWidth() : getWidth(), getScaleType() == ImageView.ScaleType.CENTER_INSIDE ? vectorDrawable.getIntrinsicHeight() : getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateScaledBitmap);
                    vectorDrawable.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
                    vectorDrawable.draw(canvas2);
                    kb.e(bitmapCreateScaledBitmap, "bitmap");
                } else if (drawable instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight(), false);
                    kb.e(bitmapCreateScaledBitmap, "bitmap.let {\n            Bitmap.createScaledBitmap(\n                it,\n                this.intrinsicWidth,\n                this.intrinsicHeight,\n                false\n            )\n        }");
                } else {
                    try {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas3 = new Canvas(bitmapCreateBitmap);
                        drawable.setBounds(0, 0, canvas3.getWidth(), canvas3.getHeight());
                        drawable.draw(canvas3);
                        bitmapCreateScaledBitmap = bitmapCreateBitmap;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.z = bitmapCreateScaledBitmap;
            f();
        }
        if (this.z == null) {
            return;
        }
        float f5 = this.e + this.k;
        boolean z = this.s;
        float f6 = 0.0f;
        float f7 = z ? this.p * 2 : 0.0f;
        if (z) {
            if (Build.VERSION.SDK_INT < 28) {
                setLayerType(1, this.c);
            }
            int iOrdinal = this.r.ordinal();
            if (iOrdinal == 1) {
                f = -this.p;
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    f3 = -this.p;
                } else if (iOrdinal != 4) {
                    f4 = 0.0f;
                    f6 = f4;
                    f2 = 0.0f;
                    this.c.setShadowLayer(this.p, f6, f2, this.q);
                    canvas.drawCircle(f5, f5, f5 - f7, this.c);
                } else {
                    f3 = this.p;
                }
                f4 = f3 / 2;
                f6 = f4;
                f2 = 0.0f;
                this.c.setShadowLayer(this.p, f6, f2, this.q);
                canvas.drawCircle(f5, f5, f5 - f7, this.c);
            } else {
                f = this.p;
            }
            f2 = f / 2;
            this.c.setShadowLayer(this.p, f6, f2, this.q);
            canvas.drawCircle(f5, f5, f5 - f7, this.c);
        }
        canvas.drawCircle(f5, f5, f5 - f7, this.b);
        canvas.drawCircle(f5, f5, this.e - f7, this.d);
        canvas.drawCircle(f5, f5, this.e - f7, this.a);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            size = this.f;
        }
        int paddingRight = size - (getPaddingRight() + getPaddingLeft());
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE && mode2 != 1073741824) {
            size2 = this.f;
        }
        int iMin = Math.min(paddingRight, size2 - (getPaddingBottom() + getPaddingTop()));
        this.f = iMin;
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        e();
    }

    public final void setBorderColor(int i) {
        this.l = i;
        b();
        invalidate();
    }

    public final void setBorderColorDirection(a aVar) {
        kb.f(aVar, "value");
        this.o = aVar;
        b();
        invalidate();
    }

    public final void setBorderColorEnd(Integer num) {
        this.n = num;
        b();
        invalidate();
    }

    public final void setBorderColorStart(Integer num) {
        this.m = num;
        b();
        invalidate();
    }

    public final void setBorderWidth(float f) {
        this.k = f;
        e();
    }

    public final void setCircleColor(int i) {
        this.g = i;
        c();
        invalidate();
    }

    public final void setCircleColorDirection(a aVar) {
        kb.f(aVar, "value");
        this.j = aVar;
        c();
        invalidate();
    }

    public final void setCircleColorEnd(Integer num) {
        this.i = num;
        c();
        invalidate();
    }

    public final void setCircleColorStart(Integer num) {
        this.h = num;
        c();
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        setCivColorFilter(colorFilter);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        kb.f(scaleType, "scaleType");
        if (fm1.m(ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE, ImageView.ScaleType.FIT_CENTER).contains(scaleType)) {
            super.setScaleType(scaleType);
            return;
        }
        throw new IllegalArgumentException(("ScaleType " + scaleType + " not supported. Just ScaleType.CENTER_CROP, ScaleType.CENTER_INSIDE & ScaleType.FIT_CENTER are available for this library.").toString());
    }

    public final void setShadowColor(int i) {
        this.q = i;
        this.c.setColor(i);
        invalidate();
    }

    public final void setShadowEnable(boolean z) {
        this.s = z;
        if (z) {
            if (this.p == 0.0f) {
                setShadowRadius(getResources().getDisplayMetrics().density * 8.0f);
            }
        }
        e();
    }

    public final void setShadowGravity(b bVar) {
        kb.f(bVar, "value");
        this.r = bVar;
        invalidate();
    }

    public final void setShadowRadius(float f) {
        this.p = f;
        setShadowEnable(f > 0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kb.f(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        this.c = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        this.d = paint4;
        this.g = -1;
        a aVar = a.LEFT_TO_RIGHT;
        this.j = aVar;
        this.l = ViewCompat.MEASURED_STATE_MASK;
        this.o = aVar;
        this.q = ViewCompat.MEASURED_STATE_MASK;
        b bVar = b.BOTTOM;
        this.r = bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, et.a, i, 0);
        setCircleColor(typedArrayObtainStyledAttributes.getColor(6, -1));
        int color = typedArrayObtainStyledAttributes.getColor(9, 0);
        if (color != 0) {
            setCircleColorStart(Integer.valueOf(color));
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(8, 0);
        if (color2 != 0) {
            setCircleColorEnd(Integer.valueOf(color2));
        }
        setCircleColorDirection(d(typedArrayObtainStyledAttributes.getInteger(7, this.j.a)));
        if (typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimension(5, getResources().getDisplayMetrics().density * 4.0f));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(1, -1));
            int color3 = typedArrayObtainStyledAttributes.getColor(4, 0);
            if (color3 != 0) {
                setBorderColorStart(Integer.valueOf(color3));
            }
            int color4 = typedArrayObtainStyledAttributes.getColor(3, 0);
            if (color4 != 0) {
                setBorderColorEnd(Integer.valueOf(color4));
            }
            setBorderColorDirection(d(typedArrayObtainStyledAttributes.getInteger(2, this.o.a)));
        }
        setShadowEnable(typedArrayObtainStyledAttributes.getBoolean(10, this.s));
        if (this.s) {
            int integer = typedArrayObtainStyledAttributes.getInteger(12, this.r.a);
            if (integer == 1) {
                bVar = b.CENTER;
            } else if (integer == 2) {
                bVar = b.TOP;
            } else if (integer != 3) {
                if (integer == 4) {
                    bVar = b.START;
                } else {
                    if (integer != 5) {
                        throw new IllegalArgumentException(kb.l("This value is not supported for ShadowGravity: ", Integer.valueOf(integer)));
                    }
                    bVar = b.END;
                }
            }
            setShadowGravity(bVar);
            setShadowRadius(typedArrayObtainStyledAttributes.getDimension(13, getResources().getDisplayMetrics().density * 8.0f));
            setShadowColor(typedArrayObtainStyledAttributes.getColor(11, this.q));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
