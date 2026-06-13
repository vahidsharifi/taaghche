package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.TintAwareDrawable;
import carbon.animation.AnimatedColorStateList;
import com.caverock.androidsvg.SVGParseException;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class b20 extends Drawable implements TintAwareDrawable {
    public static final /* synthetic */ int C = 0;
    public ColorStateList A;
    public PorterDuff.Mode B;
    public float a;
    public int b;
    public ValueAnimator c;
    public final Context d;
    public final int e;
    public final int f;
    public final int g;
    public Bitmap l;
    public Bitmap m;
    public Bitmap n;
    public Bitmap o;
    public Canvas p;
    public float q;
    public boolean r;
    public BitmapShader y;
    public PointF z;
    public Paint h = new Paint(1);
    public Paint i = new Paint(1);
    public PorterDuffXfermode j = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    public PorterDuffXfermode k = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    public a s = a.UNCHECKED;

    public enum a {
        UNCHECKED,
        CHECKED,
        INDETERMINATE
    }

    public b20(Context context, int i, int i2, int i3, PointF pointF) {
        this.d = context;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.z = pointF;
        this.i.setAlpha(255);
        this.i.setColor(-1);
    }

    public final ValueAnimator b() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.c.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        this.c.addUpdateListener(new ev(this, 1));
        return this.c;
    }

    public final ValueAnimator d() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.c.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        this.c.addUpdateListener(new cv(this, 1));
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (this.l == null) {
            Rect bounds = getBounds();
            if (bounds.width() > 0 || bounds.height() > 0) {
                try {
                    v03 v03VarB = v03.b(this.d, this.e);
                    this.l = Bitmap.createBitmap(bounds.width(), bounds.height(), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(this.l);
                    v03VarB.h(this.l.getWidth());
                    v03VarB.g(this.l.getHeight());
                    v03VarB.e(canvas2);
                    Bitmap bitmap = this.l;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.y = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    matrix.postTranslate(bounds.left, bounds.top);
                    this.y.setLocalMatrix(matrix);
                    v03 v03VarB2 = v03.b(this.d, this.f);
                    this.m = Bitmap.createBitmap(bounds.width(), bounds.height(), Bitmap.Config.ARGB_8888);
                    Canvas canvas3 = new Canvas(this.m);
                    v03VarB2.h(this.m.getWidth());
                    v03VarB2.g(this.m.getHeight());
                    v03VarB2.e(canvas3);
                    v03 v03VarB3 = v03.b(this.d, this.g);
                    this.n = Bitmap.createBitmap(bounds.width(), bounds.height(), Bitmap.Config.ARGB_8888);
                    Canvas canvas4 = new Canvas(this.n);
                    v03VarB3.h(this.n.getWidth());
                    v03VarB3.g(this.n.getHeight());
                    v03VarB3.e(canvas4);
                    this.o = Bitmap.createBitmap(bounds.width(), bounds.height(), Bitmap.Config.ARGB_8888);
                    this.p = new Canvas(this.o);
                    double dSqrt = Math.sqrt(2.0d);
                    double dWidth = bounds.width();
                    Double.isNaN(dWidth);
                    Double.isNaN(dWidth);
                    this.q = (float) ((dSqrt * dWidth) / 2.0d);
                } catch (SVGParseException unused) {
                } catch (NullPointerException unused2) {
                }
            }
        }
        Rect bounds2 = getBounds();
        this.h.setColorFilter(new PorterDuffColorFilter(this.A.getColorForState(getState(), this.A.getDefaultColor()), this.B));
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            a aVar = this.s;
            if (aVar == a.CHECKED) {
                canvas.drawBitmap(this.l, bounds2.left, bounds2.top, this.h);
                return;
            } else if (aVar == a.UNCHECKED) {
                canvas.drawBitmap(this.m, bounds2.left, bounds2.top, this.h);
                return;
            } else {
                canvas.drawBitmap(this.n, bounds2.left, bounds2.top, this.h);
                return;
            }
        }
        if (this.b == 0) {
            float f = this.a;
            Rect bounds3 = getBounds();
            canvas.drawBitmap(this.m, bounds3.left, bounds3.top, this.h);
            this.p.drawColor(-1);
            this.i.setXfermode(this.j);
            this.p.drawCircle(this.o.getWidth() / 2, this.o.getHeight() / 2, f, this.i);
            this.i.setXfermode(this.k);
            this.p.drawBitmap(this.n, 0.0f, 0.0f, this.i);
            canvas.drawBitmap(this.o, bounds3.left, bounds3.top, this.h);
            return;
        }
        float f2 = this.a;
        Rect bounds4 = getBounds();
        this.h.setShader(null);
        canvas.drawBitmap(this.m, bounds4.left, bounds4.top, this.h);
        this.p.drawColor(-1);
        this.i.setXfermode(this.j);
        this.p.drawCircle((bounds4.width() * this.z.x) + (this.o.getWidth() / 2), (bounds4.height() * this.z.y) + (this.o.getHeight() / 2), f2, this.i);
        this.i.setXfermode(this.k);
        this.p.drawBitmap(this.n, 0.0f, 0.0f, this.i);
        canvas.drawBitmap(this.o, bounds4.left, bounds4.top, this.h);
        this.h.setShader(this.y);
        canvas.drawCircle((bounds4.width() * this.z.x) + bounds4.centerX(), (bounds4.height() * this.z.y) + bounds4.centerY(), f2, this.h);
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Rect getDirtyBounds() {
        return super.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.getResources().getDimensionPixelSize(R.dimen.carbon_iconSize);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        ColorStateList colorStateList;
        a aVar = a.CHECKED;
        a aVar2 = a.UNCHECKED;
        a aVar3 = a.INDETERMINATE;
        if (iArr != null) {
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            for (int i : iArr) {
                if (i == 16842912) {
                    z3 = true;
                }
                if (i == R.attr.carbon_state_indeterminate) {
                    z2 = true;
                }
                if (i == 16842910) {
                    z4 = true;
                }
            }
            a aVar4 = z2 ? aVar3 : z3 ? aVar : aVar2;
            a aVar5 = this.s;
            if (aVar5 != aVar4) {
                if (aVar5 != aVar4) {
                    if (aVar5 == aVar2) {
                        if (aVar4 == aVar) {
                            ValueAnimator valueAnimatorD = d();
                            valueAnimatorD.addListener(new z10(this));
                            valueAnimatorD.start();
                        } else {
                            d().start();
                        }
                    }
                    if (this.s == aVar) {
                        if (aVar4 == aVar2) {
                            ValueAnimator valueAnimatorB = b();
                            valueAnimatorB.addListener(new a20(this));
                            valueAnimatorB.reverse();
                        } else {
                            b().reverse();
                        }
                    }
                    if (this.s == aVar3) {
                        if (aVar4 == aVar) {
                            b().start();
                        } else {
                            d().reverse();
                        }
                    }
                    this.s = aVar4;
                    invalidateSelf();
                }
                z = true;
            } else {
                z = false;
            }
            if (this.r != z4) {
                this.r = z4;
                invalidateSelf();
                z = true;
            }
        } else {
            z = false;
        }
        boolean zOnStateChange = super.onStateChange(iArr);
        if (z && (colorStateList = this.A) != null && (colorStateList instanceof AnimatedColorStateList)) {
            ((AnimatedColorStateList) colorStateList).c(iArr);
        }
        return zOnStateChange && z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(@NonNull Rect rect) {
        if (!getBounds().equals(rect)) {
            this.n = null;
            this.m = null;
            this.l = null;
        }
        super.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.h.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(@NonNull int[] iArr) {
        boolean state = super.setState(iArr);
        if (state) {
            invalidateSelf();
        }
        return state;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTint(int i) {
        this.A = AnimatedColorStateList.a(ColorStateList.valueOf(i), new dv(this, 2));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintList(ColorStateList colorStateList) {
        if (!(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, new fv(this, 1));
        }
        this.A = colorStateList;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.B = mode;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        Rect bounds = getBounds();
        if (bounds.left != i || bounds.right != i3 || bounds.bottom != i4 || bounds.top != i2) {
            this.n = null;
            this.m = null;
            this.l = null;
        }
        super.setBounds(i, i2, i3, i4);
    }
}
