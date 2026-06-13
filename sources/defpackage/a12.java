package defpackage;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.TintAwareDrawable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w93;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a12 extends Drawable implements TintAwareDrawable {
    public b a;
    public final w93.f[] b;
    public final w93.f[] c;
    public boolean d;
    public final Path e;
    public final RectF f;
    public final Region g;
    public final Region h;
    public final Paint i;
    public final d93 j;
    public final a k;
    public final j93 l;

    @Nullable
    public PorterDuffColorFilter m;

    public class a {
        public a() {
        }
    }

    public a12(h93 h93Var) {
        this(new b(h93Var));
    }

    public final void b(RectF rectF, Path path) {
        char c;
        int i;
        j93 j93Var = this.l;
        b bVar = this.a;
        h93 h93Var = bVar.a;
        float f = bVar.d;
        a aVar = this.k;
        j93Var.getClass();
        path.rewind();
        int i2 = 0;
        while (true) {
            c = 1;
            if (i2 >= 4) {
                break;
            }
            (i2 != 1 ? i2 != 2 ? i2 != 3 ? h93Var.b : h93Var.a : h93Var.d : h93Var.c).c(f, j93Var.a[i2]);
            int i3 = i2 + 1;
            float f2 = i3 * 90;
            j93Var.b[i2].reset();
            PointF pointF = j93Var.d;
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            Matrix matrix = j93Var.b[i2];
            PointF pointF2 = j93Var.d;
            matrix.setTranslate(pointF2.x, pointF2.y);
            j93Var.b[i2].preRotate(f2);
            float[] fArr = j93Var.f;
            w93[] w93VarArr = j93Var.a;
            fArr[0] = w93VarArr[i2].c;
            fArr[1] = w93VarArr[i2].d;
            j93Var.b[i2].mapPoints(fArr);
            j93Var.c[i2].reset();
            Matrix matrix2 = j93Var.c[i2];
            float[] fArr2 = j93Var.f;
            matrix2.setTranslate(fArr2[0], fArr2[1]);
            j93Var.c[i2].preRotate(f2);
            i2 = i3;
        }
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            float[] fArr3 = j93Var.f;
            w93[] w93VarArr2 = j93Var.a;
            fArr3[0] = w93VarArr2[i4].a;
            fArr3[c] = w93VarArr2[i4].b;
            j93Var.b[i4].mapPoints(fArr3);
            if (i4 == 0) {
                float[] fArr4 = j93Var.f;
                path.moveTo(fArr4[0], fArr4[c]);
            } else {
                float[] fArr5 = j93Var.f;
                path.lineTo(fArr5[0], fArr5[c]);
            }
            j93Var.a[i4].b(j93Var.b[i4], path);
            if (aVar != null) {
                w93 w93Var = j93Var.a[i4];
                Matrix matrix3 = j93Var.b[i4];
                w93.f[] fVarArr = a12.this.b;
                w93Var.a(w93Var.f);
                fVarArr[i4] = new v93(new ArrayList(w93Var.h), matrix3);
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            float[] fArr6 = j93Var.f;
            w93[] w93VarArr3 = j93Var.a;
            fArr6[0] = w93VarArr3[i4].c;
            fArr6[c] = w93VarArr3[i4].d;
            j93Var.b[i4].mapPoints(fArr6);
            float[] fArr7 = j93Var.g;
            w93[] w93VarArr4 = j93Var.a;
            fArr7[0] = w93VarArr4[i6].a;
            fArr7[c] = w93VarArr4[i6].b;
            j93Var.b[i6].mapPoints(fArr7);
            float f3 = j93Var.f[0];
            float[] fArr8 = j93Var.g;
            float fMax = Math.max(((float) Math.hypot(f3 - fArr8[0], r11[c] - fArr8[c])) - 0.001f, 0.0f);
            float[] fArr9 = j93Var.f;
            w93[] w93VarArr5 = j93Var.a;
            fArr9[0] = w93VarArr5[i4].c;
            fArr9[1] = w93VarArr5[i4].d;
            j93Var.b[i4].mapPoints(fArr9);
            if (i4 == 1 || i4 == 3) {
                Math.abs(rectF.centerX() - j93Var.f[0]);
            } else {
                Math.abs(rectF.centerY() - j93Var.f[1]);
            }
            j93Var.e.d(0.0f, 270.0f, 0.0f);
            gp0 gp0Var = i4 != 1 ? i4 != 2 ? i4 != 3 ? h93Var.f : h93Var.e : h93Var.h : h93Var.g;
            w93 w93Var2 = j93Var.e;
            gp0Var.getClass();
            w93Var2.c(fMax, 0.0f);
            j93Var.e.b(j93Var.c[i4], path);
            if (aVar != null) {
                w93 w93Var3 = j93Var.e;
                Matrix matrix4 = j93Var.c[i4];
                w93.f[] fVarArr2 = a12.this.c;
                w93Var3.a(w93Var3.f);
                fVarArr2[i4] = new v93(new ArrayList(w93Var3.h), matrix4);
            }
            i4 = i5;
            c = 1;
        }
        path.close();
    }

    public final RectF d() {
        Rect bounds = getBounds();
        this.f.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.i.setColorFilter(this.m);
        int alpha = this.i.getAlpha();
        Paint paint = this.i;
        int i = this.a.e;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        if (this.d) {
            b(d(), this.e);
            this.d = false;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            w93.f fVar = this.b[i2];
            d93 d93Var = this.j;
            int i3 = this.a.g;
            Matrix matrix = w93.f.a;
            fVar.a(matrix, d93Var, i3, canvas);
            this.c[i2].a(matrix, this.j, this.a.g, canvas);
        }
        Paint paint2 = this.i;
        Path path = this.e;
        h93 h93Var = this.a.a;
        RectF rectFD = d();
        if (h93Var.a()) {
            float f = h93Var.b.a;
            canvas.drawRoundRect(rectFD, f, f, paint2);
        } else {
            canvas.drawPath(path, paint2);
        }
        this.i.setAlpha(alpha);
    }

    public final void e(Rect rect, Path path) {
        b(new RectF(rect), path);
    }

    public final void f(float f) {
        b bVar = this.a;
        if (bVar.f != f) {
            bVar.g = Math.round(f);
            this.a.f = f;
            super.invalidateSelf();
        }
    }

    public final void g() {
        b bVar = this.a;
        ColorStateList colorStateList = bVar.b;
        PorterDuff.Mode mode = bVar.c;
        PorterDuffColorFilter porterDuffColorFilter = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        this.m = porterDuffColorFilter;
        if (porterDuffColorFilter != null) {
            this.j.a(this.a.b.getColorForState(getState(), 0));
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        if (this.a.a.a()) {
            outline.setRoundRect(getBounds(), this.a.a.a.a);
        } else {
            b(d(), this.e);
            if (this.e.isConvex()) {
                outline.setConvexPath(this.e);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        this.g.set(getBounds());
        b(d(), this.e);
        this.h.setPath(this.e, this.g);
        this.g.op(this.h, Region.Op.DIFFERENCE);
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.d = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.a.b) != null && colorStateList.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        this.a = new b(this.a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.d = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        g();
        return zOnStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 255) int i) {
        b bVar = this.a;
        if (bVar.e != i) {
            bVar.e = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.a.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTint(@ColorInt int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintList(ColorStateList colorStateList) {
        this.a.b = colorStateList;
        g();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        b bVar = this.a;
        if (bVar.c != mode) {
            bVar.c = mode;
            g();
            super.invalidateSelf();
        }
    }

    public a12(b bVar) {
        this.b = new w93.f[4];
        this.c = new w93.f[4];
        this.e = new Path();
        this.f = new RectF();
        this.g = new Region();
        this.h = new Region();
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new d93();
        this.l = new j93();
        this.a = bVar;
        paint.setStyle(Paint.Style.FILL);
        g();
        this.k = new a();
    }

    public static final class b extends Drawable.ConstantState {

        @NonNull
        public h93 a;
        public ColorStateList b;
        public PorterDuff.Mode c;
        public float d;
        public int e;
        public float f;
        public int g;

        public b(@NonNull h93 h93Var) {
            this.b = null;
            this.c = PorterDuff.Mode.SRC_IN;
            this.d = 1.0f;
            this.e = 255;
            this.f = 0.0f;
            this.g = 0;
            Paint.Style style = Paint.Style.FILL_AND_STROKE;
            this.a = h93Var;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new a12(this);
        }

        public b(b bVar) {
            this.b = null;
            this.c = PorterDuff.Mode.SRC_IN;
            this.d = 1.0f;
            this.e = 255;
            this.f = 0.0f;
            this.g = 0;
            Paint.Style style = Paint.Style.FILL_AND_STROKE;
            this.a = new h93(bVar.a);
            this.c = bVar.c;
            this.b = bVar.b;
            this.e = bVar.e;
            this.d = bVar.d;
            this.f = bVar.f;
            this.g = bVar.g;
        }
    }
}
