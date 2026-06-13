package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import defpackage.az2;
import defpackage.e42;
import defpackage.gk3;
import defpackage.i93;
import defpackage.vj3;
import defpackage.vn0;
import defpackage.z02;
import defpackage.zu;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends z02 implements Drawable.Callback, gk3.b {
    public static final int[] M0 = {R.attr.state_enabled};
    public static final ShapeDrawable N0 = new ShapeDrawable(new OvalShape());

    @Nullable
    public ColorFilter A0;

    @Nullable
    public PorterDuffColorFilter B0;

    @Nullable
    public ColorStateList C0;

    @Nullable
    public ColorStateList D;

    @Nullable
    public PorterDuff.Mode D0;

    @Nullable
    public ColorStateList E;
    public int[] E0;
    public float F;
    public boolean F0;
    public float G;

    @Nullable
    public ColorStateList G0;

    @Nullable
    public ColorStateList H;

    @NonNull
    public WeakReference<InterfaceC0078a> H0;
    public float I;
    public TextUtils.TruncateAt I0;

    @Nullable
    public ColorStateList J;
    public boolean J0;

    @Nullable
    public CharSequence K;
    public int K0;
    public boolean L;
    public boolean L0;

    @Nullable
    public Drawable M;

    @Nullable
    public ColorStateList N;
    public float O;
    public boolean P;
    public boolean Q;

    @Nullable
    public Drawable R;

    @Nullable
    public Drawable S;

    @Nullable
    public ColorStateList T;
    public float U;

    @Nullable
    public CharSequence V;
    public boolean W;
    public boolean X;

    @Nullable
    public Drawable Y;

    @Nullable
    public ColorStateList Z;

    @Nullable
    public e42 a0;

    @Nullable
    public e42 b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;

    @NonNull
    public final Context k0;
    public final Paint l0;
    public final Paint.FontMetrics m0;
    public final RectF n0;
    public final PointF o0;
    public final Path p0;

    @NonNull
    public final gk3 q0;

    @ColorInt
    public int r0;

    @ColorInt
    public int s0;

    @ColorInt
    public int t0;

    @ColorInt
    public int u0;

    @ColorInt
    public int v0;

    @ColorInt
    public int w0;
    public boolean x0;

    @ColorInt
    public int y0;
    public int z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0078a {
        void a();
    }

    public a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, 2132017971);
        this.G = -1.0f;
        this.l0 = new Paint(1);
        this.m0 = new Paint.FontMetrics();
        this.n0 = new RectF();
        this.o0 = new PointF();
        this.p0 = new Path();
        this.z0 = 255;
        this.D0 = PorterDuff.Mode.SRC_IN;
        this.H0 = new WeakReference<>(null);
        o(context);
        this.k0 = context;
        gk3 gk3Var = new gk3(this);
        this.q0 = gk3Var;
        this.K = "";
        gk3Var.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = M0;
        setState(iArr);
        k0(iArr);
        this.J0 = true;
        if (az2.a) {
            N0.setTint(-1);
        }
    }

    public static boolean N(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean O(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void E(@Nullable Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        DrawableCompat.setLayoutDirection(drawable, DrawableCompat.getLayoutDirection(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.R) {
            if (drawable.isStateful()) {
                drawable.setState(this.E0);
            }
            DrawableCompat.setTintList(drawable, this.T);
            return;
        }
        Drawable drawable2 = this.M;
        if (drawable == drawable2 && this.P) {
            DrawableCompat.setTintList(drawable2, this.N);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[PHI: r1
      0x0060: PHI (r1v3 float) = (r1v2 float), (r1v2 float), (r1v10 float) binds: [B:15:0x003f, B:16:0x0041, B:18:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(@androidx.annotation.NonNull android.graphics.Rect r4, @androidx.annotation.NonNull android.graphics.RectF r5) {
        /*
            r3 = this;
            r5.setEmpty()
            boolean r0 = r3.w0()
            if (r0 != 0) goto Lf
            boolean r0 = r3.v0()
            if (r0 == 0) goto L6f
        Lf:
            float r0 = r3.c0
            float r1 = r3.d0
            float r0 = r0 + r1
            float r1 = r3.M()
            int r2 = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(r3)
            if (r2 != 0) goto L28
            int r2 = r4.left
            float r2 = (float) r2
            float r2 = r2 + r0
            r5.left = r2
            float r2 = r2 + r1
            r5.right = r2
            goto L31
        L28:
            int r2 = r4.right
            float r2 = (float) r2
            float r2 = r2 - r0
            r5.right = r2
            float r2 = r2 - r1
            r5.left = r2
        L31:
            boolean r0 = r3.x0
            if (r0 == 0) goto L38
            android.graphics.drawable.Drawable r0 = r3.Y
            goto L3a
        L38:
            android.graphics.drawable.Drawable r0 = r3.M
        L3a:
            float r1 = r3.O
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 > 0) goto L60
            if (r0 == 0) goto L60
            android.content.Context r1 = r3.k0
            r2 = 24
            float r1 = defpackage.kv3.b(r1, r2)
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r2 = r0.getIntrinsicHeight()
            float r2 = (float) r2
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 > 0) goto L60
            int r0 = r0.getIntrinsicHeight()
            float r0 = (float) r0
            goto L61
        L60:
            r0 = r1
        L61:
            float r4 = r4.exactCenterY()
            r1 = 1073741824(0x40000000, float:2.0)
            float r1 = r0 / r1
            float r4 = r4 - r1
            r5.top = r4
            float r4 = r4 + r0
            r5.bottom = r4
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.F(android.graphics.Rect, android.graphics.RectF):void");
    }

    public final float G() {
        if (!w0() && !v0()) {
            return 0.0f;
        }
        return M() + this.d0 + this.e0;
    }

    public final void H(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (x0()) {
            float f = this.j0 + this.i0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.U;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.U;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.U;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public final void I(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (x0()) {
            float f = this.j0 + this.i0 + this.U + this.h0 + this.g0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public final float J() {
        if (x0()) {
            return this.h0 + this.U + this.i0;
        }
        return 0.0f;
    }

    public final float K() {
        return this.L0 ? m() : this.G;
    }

    @Nullable
    public final Drawable L() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    public final float M() {
        Drawable drawable = this.x0 ? this.Y : this.M;
        float f = this.O;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    public final void P() {
        InterfaceC0078a interfaceC0078a = this.H0.get();
        if (interfaceC0078a != null) {
            interfaceC0078a.a();
        }
    }

    public final boolean Q(@NonNull int[] iArr, @NonNull int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.D;
        int iF = f(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.r0) : 0);
        boolean state = true;
        if (this.r0 != iF) {
            this.r0 = iF;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.E;
        int iF2 = f(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.s0) : 0);
        if (this.s0 != iF2) {
            this.s0 = iF2;
            zOnStateChange = true;
        }
        int iCompositeColors = ColorUtils.compositeColors(iF2, iF);
        if ((this.t0 != iCompositeColors) | (this.a.c == null)) {
            this.t0 = iCompositeColors;
            r(ColorStateList.valueOf(iCompositeColors));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.H;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.u0) : 0;
        if (this.u0 != colorForState) {
            this.u0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.G0 == null || !az2.d(iArr)) ? 0 : this.G0.getColorForState(iArr, this.v0);
        if (this.v0 != colorForState2) {
            this.v0 = colorForState2;
            if (this.F0) {
                zOnStateChange = true;
            }
        }
        vj3 vj3Var = this.q0.f;
        int colorForState3 = (vj3Var == null || (colorStateList = vj3Var.j) == null) ? 0 : colorStateList.getColorForState(iArr, this.w0);
        if (this.w0 != colorForState3) {
            this.w0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z = false;
        } else {
            for (int i : state2) {
                if (i == 16842912) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        boolean z3 = z && this.W;
        if (this.x0 == z3 || this.Y == null) {
            z2 = false;
        } else {
            float fG = G();
            this.x0 = z3;
            if (fG != G()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                zOnStateChange = true;
                z2 = false;
            }
        }
        ColorStateList colorStateList5 = this.C0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.y0) : 0;
        if (this.y0 != colorForState4) {
            this.y0 = colorForState4;
            this.B0 = vn0.b(this, this.C0, this.D0);
        } else {
            state = zOnStateChange;
        }
        if (O(this.M)) {
            state |= this.M.setState(iArr);
        }
        if (O(this.Y)) {
            state |= this.Y.setState(iArr);
        }
        if (O(this.R)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.R.setState(iArr3);
        }
        if (az2.a && O(this.S)) {
            state |= this.S.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            P();
        }
        return state;
    }

    public final void R(boolean z) {
        if (this.W != z) {
            this.W = z;
            float fG = G();
            if (!z && this.x0) {
                this.x0 = false;
            }
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                P();
            }
        }
    }

    public final void S(@Nullable Drawable drawable) {
        if (this.Y != drawable) {
            float fG = G();
            this.Y = drawable;
            float fG2 = G();
            y0(this.Y);
            E(this.Y);
            invalidateSelf();
            if (fG != fG2) {
                P();
            }
        }
    }

    public final void T(@Nullable ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (this.X && this.Y != null && this.W) {
                DrawableCompat.setTintList(this.Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void U(boolean z) {
        if (this.X != z) {
            boolean zV0 = v0();
            this.X = z;
            boolean zV02 = v0();
            if (zV0 != zV02) {
                if (zV02) {
                    E(this.Y);
                } else {
                    y0(this.Y);
                }
                invalidateSelf();
                P();
            }
        }
    }

    public final void V(@Nullable ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    public final void W(float f) {
        if (this.G != f) {
            this.G = f;
            setShapeAppearanceModel(this.a.a.g(f));
        }
    }

    public final void X(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidateSelf();
            P();
        }
    }

    public final void Y(@Nullable Drawable drawable) {
        Drawable drawable2 = this.M;
        Drawable drawableUnwrap = drawable2 != null ? DrawableCompat.unwrap(drawable2) : null;
        if (drawableUnwrap != drawable) {
            float fG = G();
            this.M = drawable != null ? DrawableCompat.wrap(drawable).mutate() : null;
            float fG2 = G();
            y0(drawableUnwrap);
            if (w0()) {
                E(this.M);
            }
            invalidateSelf();
            if (fG != fG2) {
                P();
            }
        }
    }

    public final void Z(float f) {
        if (this.O != f) {
            float fG = G();
            this.O = f;
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                P();
            }
        }
    }

    public final void a0(@Nullable ColorStateList colorStateList) {
        this.P = true;
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (w0()) {
                DrawableCompat.setTintList(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // gk3.b
    public final void b() {
        P();
        invalidateSelf();
    }

    public final void b0(boolean z) {
        if (this.L != z) {
            boolean zW0 = w0();
            this.L = z;
            boolean zW02 = w0();
            if (zW0 != zW02) {
                if (zW02) {
                    E(this.M);
                } else {
                    y0(this.M);
                }
                invalidateSelf();
                P();
            }
        }
    }

    public final void c0(float f) {
        if (this.F != f) {
            this.F = f;
            invalidateSelf();
            P();
        }
    }

    public final void d0(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            P();
        }
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.z0) == 0) {
            return;
        }
        int iA = i < 255 ? zu.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        if (!this.L0) {
            this.l0.setColor(this.r0);
            this.l0.setStyle(Paint.Style.FILL);
            this.n0.set(bounds);
            canvas.drawRoundRect(this.n0, K(), K(), this.l0);
        }
        if (!this.L0) {
            this.l0.setColor(this.s0);
            this.l0.setStyle(Paint.Style.FILL);
            Paint paint = this.l0;
            ColorFilter colorFilter = this.A0;
            if (colorFilter == null) {
                colorFilter = this.B0;
            }
            paint.setColorFilter(colorFilter);
            this.n0.set(bounds);
            canvas.drawRoundRect(this.n0, K(), K(), this.l0);
        }
        if (this.L0) {
            super.draw(canvas);
        }
        if (this.I > 0.0f && !this.L0) {
            this.l0.setColor(this.u0);
            this.l0.setStyle(Paint.Style.STROKE);
            if (!this.L0) {
                Paint paint2 = this.l0;
                ColorFilter colorFilter2 = this.A0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.B0;
                }
                paint2.setColorFilter(colorFilter2);
            }
            RectF rectF = this.n0;
            float f = bounds.left;
            float f2 = this.I / 2.0f;
            rectF.set(f + f2, bounds.top + f2, bounds.right - f2, bounds.bottom - f2);
            float f3 = this.G - (this.I / 2.0f);
            canvas.drawRoundRect(this.n0, f3, f3, this.l0);
        }
        this.l0.setColor(this.v0);
        this.l0.setStyle(Paint.Style.FILL);
        this.n0.set(bounds);
        if (this.L0) {
            RectF rectF2 = new RectF(bounds);
            Path path = this.p0;
            i93 i93Var = this.r;
            z02.b bVar = this.a;
            i93Var.a(bVar.a, bVar.j, rectF2, this.q, path);
            h(canvas, this.l0, this.p0, this.a.a, i());
        } else {
            canvas.drawRoundRect(this.n0, K(), K(), this.l0);
        }
        if (w0()) {
            F(bounds, this.n0);
            RectF rectF3 = this.n0;
            float f4 = rectF3.left;
            float f5 = rectF3.top;
            canvas.translate(f4, f5);
            this.M.setBounds(0, 0, (int) this.n0.width(), (int) this.n0.height());
            this.M.draw(canvas);
            canvas.translate(-f4, -f5);
        }
        if (v0()) {
            F(bounds, this.n0);
            RectF rectF4 = this.n0;
            float f6 = rectF4.left;
            float f7 = rectF4.top;
            canvas.translate(f6, f7);
            this.Y.setBounds(0, 0, (int) this.n0.width(), (int) this.n0.height());
            this.Y.draw(canvas);
            canvas.translate(-f6, -f7);
        }
        if (!this.J0 || this.K == null) {
            i2 = iA;
            i3 = 255;
            i4 = 0;
        } else {
            PointF pointF = this.o0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            if (this.K != null) {
                float fG = G() + this.c0 + this.f0;
                if (DrawableCompat.getLayoutDirection(this) == 0) {
                    pointF.x = bounds.left + fG;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fG;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                this.q0.a.getFontMetrics(this.m0);
                Paint.FontMetrics fontMetrics = this.m0;
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            RectF rectF5 = this.n0;
            rectF5.setEmpty();
            if (this.K != null) {
                float fG2 = G() + this.c0 + this.f0;
                float fJ = J() + this.j0 + this.g0;
                if (DrawableCompat.getLayoutDirection(this) == 0) {
                    rectF5.left = bounds.left + fG2;
                    rectF5.right = bounds.right - fJ;
                } else {
                    rectF5.left = bounds.left + fJ;
                    rectF5.right = bounds.right - fG2;
                }
                rectF5.top = bounds.top;
                rectF5.bottom = bounds.bottom;
            }
            gk3 gk3Var = this.q0;
            if (gk3Var.f != null) {
                gk3Var.a.drawableState = getState();
                gk3 gk3Var2 = this.q0;
                gk3Var2.f.d(this.k0, gk3Var2.a, gk3Var2.b);
            }
            this.q0.a.setTextAlign(align);
            boolean z = Math.round(this.q0.a(this.K.toString())) > Math.round(this.n0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.n0);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.K;
            if (z && this.I0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.q0.a, this.n0.width(), this.I0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF2 = this.o0;
            i2 = iA;
            i4 = 0;
            i3 = 255;
            canvas.drawText(charSequence, 0, length, pointF2.x, pointF2.y, this.q0.a);
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
        if (x0()) {
            H(bounds, this.n0);
            RectF rectF6 = this.n0;
            float f8 = rectF6.left;
            float f9 = rectF6.top;
            canvas.translate(f8, f9);
            this.R.setBounds(i4, i4, (int) this.n0.width(), (int) this.n0.height());
            if (az2.a) {
                this.S.setBounds(this.R.getBounds());
                this.S.jumpToCurrentState();
                this.S.draw(canvas);
            } else {
                this.R.draw(canvas);
            }
            canvas.translate(-f8, -f9);
        }
        if (this.z0 < i3) {
            canvas.restoreToCount(i2);
        }
    }

    public final void e0(@Nullable ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (this.L0) {
                z(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void f0(float f) {
        if (this.I != f) {
            this.I = f;
            this.l0.setStrokeWidth(f);
            if (this.L0) {
                A(f);
            }
            invalidateSelf();
        }
    }

    public final void g0(@Nullable Drawable drawable) {
        Drawable drawableL = L();
        if (drawableL != drawable) {
            float fJ = J();
            this.R = drawable != null ? DrawableCompat.wrap(drawable).mutate() : null;
            if (az2.a) {
                this.S = new RippleDrawable(az2.c(this.J), this.R, N0);
            }
            float fJ2 = J();
            y0(drawableL);
            if (x0()) {
                E(this.R);
            }
            invalidateSelf();
            if (fJ != fJ2) {
                P();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.z0;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final ColorFilter getColorFilter() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.F;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(J() + this.q0.a(this.K.toString()) + G() + this.c0 + this.f0 + this.g0 + this.j0), this.K0);
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(@NonNull Outline outline) {
        if (this.L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.F, this.G);
        } else {
            outline.setRoundRect(bounds, this.G);
        }
        outline.setAlpha(this.z0 / 255.0f);
    }

    public final void h0(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            invalidateSelf();
            if (x0()) {
                P();
            }
        }
    }

    public final void i0(float f) {
        if (this.U != f) {
            this.U = f;
            invalidateSelf();
            if (x0()) {
                P();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (!N(this.D) && !N(this.E) && !N(this.H) && (!this.F0 || !N(this.G0))) {
            vj3 vj3Var = this.q0.f;
            if (!((vj3Var == null || (colorStateList = vj3Var.j) == null || !colorStateList.isStateful()) ? false : true)) {
                if (!(this.X && this.Y != null && this.W) && !O(this.M) && !O(this.Y) && !N(this.C0)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void j0(float f) {
        if (this.h0 != f) {
            this.h0 = f;
            invalidateSelf();
            if (x0()) {
                P();
            }
        }
    }

    public final boolean k0(@NonNull int[] iArr) {
        if (Arrays.equals(this.E0, iArr)) {
            return false;
        }
        this.E0 = iArr;
        if (x0()) {
            return Q(getState(), iArr);
        }
        return false;
    }

    public final void l0(@Nullable ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (x0()) {
                DrawableCompat.setTintList(this.R, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void m0(boolean z) {
        if (this.Q != z) {
            boolean zX0 = x0();
            this.Q = z;
            boolean zX02 = x0();
            if (zX0 != zX02) {
                if (zX02) {
                    E(this.R);
                } else {
                    y0(this.R);
                }
                invalidateSelf();
                P();
            }
        }
    }

    public final void n0(float f) {
        if (this.e0 != f) {
            float fG = G();
            this.e0 = f;
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                P();
            }
        }
    }

    public final void o0(float f) {
        if (this.d0 != f) {
            float fG = G();
            this.d0 = f;
            float fG2 = G();
            invalidateSelf();
            if (fG != fG2) {
                P();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (w0()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.M, i);
        }
        if (v0()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.Y, i);
        }
        if (x0()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.R, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (w0()) {
            zOnLevelChange |= this.M.setLevel(i);
        }
        if (v0()) {
            zOnLevelChange |= this.Y.setLevel(i);
        }
        if (x0()) {
            zOnLevelChange |= this.R.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable, gk3.b
    public final boolean onStateChange(@NonNull int[] iArr) {
        if (this.L0) {
            super.onStateChange(iArr);
        }
        return Q(iArr, this.E0);
    }

    public final void p0(@Nullable ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            this.G0 = this.F0 ? az2.c(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final void q0(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.K, charSequence)) {
            return;
        }
        this.K = charSequence;
        this.q0.d = true;
        invalidateSelf();
        P();
    }

    public final void r0(@Nullable vj3 vj3Var) {
        this.q0.b(vj3Var, this.k0);
    }

    public final void s0(float f) {
        if (this.g0 != f) {
            this.g0 = f;
            invalidateSelf();
            P();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.z0 != i) {
            this.z0 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.A0 != colorFilter) {
            this.A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.C0 != colorStateList) {
            this.C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.D0 != mode) {
            this.D0 = mode;
            this.B0 = vn0.b(this, this.C0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (w0()) {
            visible |= this.M.setVisible(z, z2);
        }
        if (v0()) {
            visible |= this.Y.setVisible(z, z2);
        }
        if (x0()) {
            visible |= this.R.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void t0(float f) {
        if (this.f0 != f) {
            this.f0 = f;
            invalidateSelf();
            P();
        }
    }

    public final void u0(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            this.G0 = z ? az2.c(this.J) : null;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final boolean v0() {
        return this.X && this.Y != null && this.x0;
    }

    public final boolean w0() {
        return this.L && this.M != null;
    }

    public final boolean x0() {
        return this.Q && this.R != null;
    }

    public final void y0(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
