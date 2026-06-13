package com.soundcloud.android.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;
import defpackage.gz2;

/* JADX INFO: loaded from: classes2.dex */
abstract class g extends ImageView {
    public Matrix a;
    public Matrix b;
    public final Matrix c;
    public final float[] d;
    public final gz2 e;
    public int f;
    public int g;
    public float h;
    public a i;
    public Handler j;
    public b k;

    public class a implements Runnable {
        public final /* synthetic */ gz2 a;
        public final /* synthetic */ boolean b;

        public a(gz2 gz2Var, boolean z) {
            this.a = gz2Var;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.this.e(this.a, this.b);
        }
    }

    public interface b {
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Matrix();
        this.b = new Matrix();
        this.c = new Matrix();
        this.d = new float[9];
        this.e = new gz2(null, 0);
        this.f = -1;
        this.g = -1;
        this.j = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void a() {
        float height;
        float f;
        if (this.e.a == null) {
            return;
        }
        Matrix imageViewMatrix = getImageViewMatrix();
        float f2 = 0.0f;
        RectF rectF = new RectF(0.0f, 0.0f, r0.getWidth(), r0.getHeight());
        imageViewMatrix.mapRect(rectF);
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        float height2 = getHeight();
        if (fHeight < height2) {
            height = ((height2 - fHeight) / 2.0f) - rectF.top;
        } else {
            float f3 = rectF.top;
            height = f3 > 0.0f ? -f3 : rectF.bottom < height2 ? getHeight() - rectF.bottom : 0.0f;
        }
        float width = getWidth();
        if (fWidth >= width) {
            float f4 = rectF.left;
            if (f4 > 0.0f) {
                f2 = -f4;
            } else {
                f = rectF.right;
                if (f < width) {
                }
            }
            c(f2, height);
            setImageMatrix(getImageViewMatrix());
        }
        width = (width - fWidth) / 2.0f;
        f = rectF.left;
        f2 = width - f;
        c(f2, height);
        setImageMatrix(getImageViewMatrix());
    }

    public final void b(gz2 gz2Var, Matrix matrix, boolean z) {
        float width = getWidth();
        float height = getHeight();
        float fB = gz2Var.b();
        float fA = gz2Var.a();
        matrix.reset();
        float fMin = Math.min(Math.min(width / fB, 3.0f), Math.min(height / fA, 3.0f));
        if (z) {
            Matrix matrix2 = new Matrix();
            if (gz2Var.a != null && gz2Var.b != 0) {
                matrix2.preTranslate(-(r5.getWidth() / 2), -(gz2Var.a.getHeight() / 2));
                matrix2.postRotate(gz2Var.b);
                matrix2.postTranslate(gz2Var.b() / 2, gz2Var.a() / 2);
            }
            matrix.postConcat(matrix2);
        }
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (fB * fMin)) / 2.0f, (height - (fA * fMin)) / 2.0f);
    }

    public void c(float f, float f2) {
        this.b.postTranslate(f, f2);
    }

    public final void d(Bitmap bitmap, int i) {
        b bVar;
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        gz2 gz2Var = this.e;
        Bitmap bitmap2 = gz2Var.a;
        gz2Var.a = bitmap;
        gz2Var.b = i;
        if (bitmap2 == null || bitmap2 == bitmap || (bVar = this.k) == null) {
            return;
        }
        ((com.soundcloud.android.crop.a) bVar).getClass();
        bitmap2.recycle();
        System.gc();
    }

    public final void e(gz2 gz2Var, boolean z) {
        if (getWidth() <= 0) {
            this.i = new a(gz2Var, z);
            return;
        }
        if (gz2Var.a != null) {
            b(gz2Var, this.a, true);
            d(gz2Var.a, gz2Var.b);
        } else {
            this.a.reset();
            setImageBitmap(null);
        }
        if (z) {
            this.b.reset();
        }
        setImageMatrix(getImageViewMatrix());
        this.h = this.e.a == null ? 1.0f : Math.max(r3.b() / this.f, this.e.a() / this.g) * 4.0f;
    }

    public void f(float f, float f2, float f3) {
        float f4 = this.h;
        if (f > f4) {
            f = f4;
        }
        float scale = f / getScale();
        this.b.postScale(scale, scale, f2, f3);
        setImageMatrix(getImageViewMatrix());
        a();
    }

    public Matrix getImageViewMatrix() {
        this.c.set(this.a);
        this.c.postConcat(this.b);
        return this.c;
    }

    public float getScale() {
        this.b.getValues(this.d);
        return this.d[0];
    }

    public Matrix getUnrotatedMatrix() {
        Matrix matrix = new Matrix();
        b(this.e, matrix, false);
        matrix.postConcat(this.b);
        return matrix;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4 || !keyEvent.isTracking() || keyEvent.isCanceled() || getScale() <= 1.0f) {
            return super.onKeyUp(i, keyEvent);
        }
        f(1.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f = i3 - i;
        this.g = i4 - i2;
        a aVar = this.i;
        if (aVar != null) {
            this.i = null;
            aVar.run();
        }
        gz2 gz2Var = this.e;
        if (gz2Var.a != null) {
            b(gz2Var, this.a, true);
            setImageMatrix(getImageViewMatrix());
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        d(bitmap, 0);
    }

    public void setRecycler(b bVar) {
        this.k = bVar;
    }

    public g(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Matrix();
        this.b = new Matrix();
        this.c = new Matrix();
        this.d = new float[9];
        this.e = new gz2(null, 0);
        this.f = -1;
        this.g = -1;
        this.j = new Handler();
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
