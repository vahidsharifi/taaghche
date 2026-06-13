package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import defpackage.ad0;
import defpackage.j8;
import defpackage.ru;
import defpackage.vj3;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static final boolean j0;
    public ru A;

    @Nullable
    public CharSequence B;

    @Nullable
    public CharSequence C;
    public boolean D;
    public boolean F;

    @Nullable
    public Bitmap G;
    public Paint H;
    public float I;
    public float J;
    public int[] K;
    public boolean L;

    @NonNull
    public final TextPaint M;

    @NonNull
    public final TextPaint N;
    public TimeInterpolator O;
    public TimeInterpolator P;
    public float Q;
    public float R;
    public float S;
    public ColorStateList T;
    public float U;
    public float V;
    public float W;
    public ColorStateList X;
    public float Y;
    public float Z;
    public final View a;
    public StaticLayout a0;
    public boolean b;
    public float b0;
    public float c;
    public float c0;
    public boolean d;
    public float d0;
    public float e;
    public CharSequence e0;
    public float f;
    public int g;

    @NonNull
    public final Rect h;

    @NonNull
    public final Rect i;

    @NonNull
    public final RectF j;
    public ColorStateList o;
    public ColorStateList p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public Typeface w;
    public Typeface x;
    public Typeface y;
    public ru z;
    public int k = 16;
    public int l = 16;
    public float m = 15.0f;
    public float n = 15.0f;
    public boolean E = true;
    public int f0 = 1;
    public float g0 = 0.0f;
    public float h0 = 1.0f;
    public int i0 = StaticLayoutBuilderCompat.m;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    public class C0082a implements ru.a {
        public C0082a() {
        }

        @Override // ru.a
        public final void a(Typeface typeface) {
            a.this.t(typeface);
        }
    }

    public class b implements ru.a {
        public b() {
        }

        @Override // ru.a
        public final void a(Typeface typeface) {
            a.this.y(typeface);
        }
    }

    static {
        j0 = Build.VERSION.SDK_INT < 18;
    }

    public a(View view) {
        this.a = view;
        TextPaint textPaint = new TextPaint(TsExtractor.TS_STREAM_TYPE_AC3);
        this.M = textPaint;
        this.N = new TextPaint(textPaint);
        this.i = new Rect();
        this.h = new Rect();
        this.j = new RectF();
        float f = this.e;
        this.f = ad0.b(1.0f, f, 0.5f, f);
    }

    public static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float m(float f, float f2, float f3, @Nullable TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        LinearInterpolator linearInterpolator = j8.a;
        return ad0.b(f2, f, f3, f);
    }

    public final void A(float f) {
        boolean z = false;
        e(f, false);
        if (j0 && this.I != 1.0f) {
            z = true;
        }
        this.F = z;
        if (z && this.G == null && !this.h.isEmpty() && !TextUtils.isEmpty(this.C)) {
            d(0.0f);
            int width = this.a0.getWidth();
            int height = this.a0.getHeight();
            if (width > 0 && height > 0) {
                this.G = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.a0.draw(new Canvas(this.G));
                if (this.H == null) {
                    this.H = new Paint(3);
                }
            }
        }
        ViewCompat.postInvalidateOnAnimation(this.a);
    }

    public final boolean B(int[] iArr) {
        ColorStateList colorStateList;
        this.K = iArr;
        ColorStateList colorStateList2 = this.p;
        if (!((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.o) != null && colorStateList.isStateful()))) {
            return false;
        }
        o(false);
        return true;
    }

    public final void C(@Nullable CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.B, charSequence)) {
            this.B = charSequence;
            this.C = null;
            f();
            o(false);
        }
    }

    public final void D(Typeface typeface) {
        boolean z;
        ru ruVar = this.A;
        boolean z2 = true;
        if (ruVar != null) {
            ruVar.c = true;
        }
        if (this.w != typeface) {
            this.w = typeface;
            z = true;
        } else {
            z = false;
        }
        ru ruVar2 = this.z;
        if (ruVar2 != null) {
            ruVar2.c = true;
        }
        if (this.x != typeface) {
            this.x = typeface;
        } else {
            z2 = false;
        }
        if (z || z2) {
            o(false);
        }
    }

    public final float b() {
        if (this.B == null) {
            return 0.0f;
        }
        k(this.N);
        TextPaint textPaint = this.N;
        CharSequence charSequence = this.B;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(@NonNull CharSequence charSequence) {
        boolean z = ViewCompat.getLayoutDirection(this.a) == 1;
        if (this.E) {
            return (z ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence, 0, charSequence.length());
        }
        return z;
    }

    public final void d(float f) {
        float f2;
        if (this.d) {
            this.j.set(f < this.f ? this.h : this.i);
        } else {
            this.j.left = m(this.h.left, this.i.left, f, this.O);
            this.j.top = m(this.q, this.r, f, this.O);
            this.j.right = m(this.h.right, this.i.right, f, this.O);
            this.j.bottom = m(this.h.bottom, this.i.bottom, f, this.O);
        }
        if (!this.d) {
            this.u = m(this.s, this.t, f, this.O);
            this.v = m(this.q, this.r, f, this.O);
            A(m(this.m, this.n, f, this.P));
            f2 = f;
        } else if (f < this.f) {
            this.u = this.s;
            this.v = this.q;
            A(this.m);
            f2 = 0.0f;
        } else {
            this.u = this.t;
            this.v = this.r - Math.max(0, this.g);
            A(this.n);
            f2 = 1.0f;
        }
        FastOutSlowInInterpolator fastOutSlowInInterpolator = j8.b;
        this.b0 = 1.0f - m(0.0f, 1.0f, 1.0f - f, fastOutSlowInInterpolator);
        ViewCompat.postInvalidateOnAnimation(this.a);
        this.c0 = m(1.0f, 0.0f, f, fastOutSlowInInterpolator);
        ViewCompat.postInvalidateOnAnimation(this.a);
        ColorStateList colorStateList = this.p;
        ColorStateList colorStateList2 = this.o;
        if (colorStateList != colorStateList2) {
            this.M.setColor(a(j(colorStateList2), i(), f2));
        } else {
            this.M.setColor(i());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float f3 = this.Y;
            float f4 = this.Z;
            if (f3 != f4) {
                this.M.setLetterSpacing(m(f4, f3, f, fastOutSlowInInterpolator));
            } else {
                this.M.setLetterSpacing(f3);
            }
        }
        this.M.setShadowLayer(m(this.U, this.Q, f, null), m(this.V, this.R, f, null), m(this.W, this.S, f, null), a(j(this.X), j(this.T), f));
        if (this.d) {
            float f5 = this.f;
            this.M.setAlpha((int) ((f <= f5 ? j8.a(1.0f, 0.0f, this.e, f5, f) : j8.a(0.0f, 1.0f, f5, 1.0f, f)) * 255.0f));
        }
        ViewCompat.postInvalidateOnAnimation(this.a);
    }

    public final void e(float f, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        StaticLayout staticLayoutA;
        if (this.B == null) {
            return;
        }
        float fWidth = this.i.width();
        float fWidth2 = this.h.width();
        if (Math.abs(f - this.n) < 0.001f) {
            f2 = this.n;
            this.I = 1.0f;
            Typeface typeface = this.y;
            Typeface typeface2 = this.w;
            if (typeface != typeface2) {
                this.y = typeface2;
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            float f3 = this.m;
            Typeface typeface3 = this.y;
            Typeface typeface4 = this.x;
            if (typeface3 != typeface4) {
                this.y = typeface4;
                z2 = true;
            } else {
                z2 = false;
            }
            if (Math.abs(f - f3) < 0.001f) {
                this.I = 1.0f;
            } else {
                this.I = f / this.m;
            }
            float f4 = this.n / this.m;
            fWidth = (!z && fWidth2 * f4 > fWidth) ? Math.min(fWidth / f4, fWidth2) : fWidth2;
            f2 = f3;
            z3 = z2;
        }
        if (fWidth > 0.0f) {
            z3 = this.J != f2 || this.L || z3;
            this.J = f2;
            this.L = false;
        }
        if (this.C == null || z3) {
            this.M.setTextSize(this.J);
            this.M.setTypeface(this.y);
            this.M.setLinearText(this.I != 1.0f);
            boolean zC = c(this.B);
            this.D = zC;
            int i = this.f0;
            int i2 = i > 1 && ((!zC || this.d) && !this.F) ? i : 1;
            try {
                StaticLayoutBuilderCompat staticLayoutBuilderCompat = new StaticLayoutBuilderCompat(this.B, this.M, (int) fWidth);
                staticLayoutBuilderCompat.l = TextUtils.TruncateAt.END;
                staticLayoutBuilderCompat.k = zC;
                staticLayoutBuilderCompat.e = Layout.Alignment.ALIGN_NORMAL;
                staticLayoutBuilderCompat.j = false;
                staticLayoutBuilderCompat.f = i2;
                float f5 = this.g0;
                float f6 = this.h0;
                staticLayoutBuilderCompat.g = f5;
                staticLayoutBuilderCompat.h = f6;
                staticLayoutBuilderCompat.i = this.i0;
                staticLayoutA = staticLayoutBuilderCompat.a();
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e) {
                e.getCause().getMessage();
                staticLayoutA = null;
            }
            StaticLayout staticLayout = (StaticLayout) Preconditions.checkNotNull(staticLayoutA);
            this.a0 = staticLayout;
            this.C = staticLayout.getText();
        }
    }

    public final void f() {
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    public final void g(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        if (this.C == null || !this.b) {
            return;
        }
        float lineStart = (this.u + (this.f0 > 1 ? this.a0.getLineStart(0) : this.a0.getLineLeft(0))) - (this.d0 * 2.0f);
        this.M.setTextSize(this.J);
        float f = this.u;
        float f2 = this.v;
        boolean z = this.F && this.G != null;
        float f3 = this.I;
        if (f3 != 1.0f && !this.d) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.G, f, f2, this.H);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!(this.f0 > 1 && (!this.D || this.d) && !this.F) || (this.d && this.c <= this.f)) {
            canvas.translate(f, f2);
            this.a0.draw(canvas);
        } else {
            int alpha = this.M.getAlpha();
            canvas.translate(lineStart, f2);
            float f4 = alpha;
            this.M.setAlpha((int) (this.c0 * f4));
            this.a0.draw(canvas);
            this.M.setAlpha((int) (this.b0 * f4));
            int lineBaseline = this.a0.getLineBaseline(0);
            CharSequence charSequence = this.e0;
            float f5 = lineBaseline;
            canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f5, this.M);
            if (!this.d) {
                String strTrim = this.e0.toString().trim();
                if (strTrim.endsWith("…")) {
                    strTrim = strTrim.substring(0, strTrim.length() - 1);
                }
                String str = strTrim;
                this.M.setAlpha(alpha);
                canvas.drawText(str, 0, Math.min(this.a0.getLineEnd(0), str.length()), 0.0f, f5, (Paint) this.M);
            }
        }
        canvas.restoreToCount(iSave);
    }

    public final float h() {
        k(this.N);
        return -this.N.ascent();
    }

    @ColorInt
    public final int i() {
        return j(this.p);
    }

    @ColorInt
    public final int j(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.K;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void k(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.n);
        textPaint.setTypeface(this.w);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.Y);
        }
    }

    public final void l(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.m);
        textPaint.setTypeface(this.x);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.Z);
        }
    }

    public final void n() {
        this.b = this.i.width() > 0 && this.i.height() > 0 && this.h.width() > 0 && this.h.height() > 0;
    }

    public final void o(boolean z) {
        StaticLayout staticLayout;
        if ((this.a.getHeight() <= 0 || this.a.getWidth() <= 0) && !z) {
            return;
        }
        float f = this.J;
        e(this.n, z);
        CharSequence charSequence = this.C;
        if (charSequence != null && (staticLayout = this.a0) != null) {
            this.e0 = TextUtils.ellipsize(charSequence, this.M, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.e0;
        float fMeasureText = charSequence2 != null ? this.M.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity = GravityCompat.getAbsoluteGravity(this.l, this.D ? 1 : 0);
        int i = absoluteGravity & 112;
        if (i == 48) {
            this.r = this.i.top;
        } else if (i != 80) {
            this.r = this.i.centerY() - ((this.M.descent() - this.M.ascent()) / 2.0f);
        } else {
            this.r = this.M.ascent() + this.i.bottom;
        }
        int i2 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i2 == 1) {
            this.t = this.i.centerX() - (fMeasureText / 2.0f);
        } else if (i2 != 5) {
            this.t = this.i.left;
        } else {
            this.t = this.i.right - fMeasureText;
        }
        e(this.m, z);
        float height = this.a0 != null ? r13.getHeight() : 0.0f;
        CharSequence charSequence3 = this.C;
        float fMeasureText2 = charSequence3 != null ? this.M.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout2 = this.a0;
        if (staticLayout2 != null && this.f0 > 1) {
            fMeasureText2 = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.a0;
        this.d0 = staticLayout3 != null ? this.f0 > 1 ? staticLayout3.getLineStart(0) : staticLayout3.getLineLeft(0) : 0.0f;
        int absoluteGravity2 = GravityCompat.getAbsoluteGravity(this.k, this.D ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        if (i3 == 48) {
            this.q = this.h.top;
        } else if (i3 != 80) {
            this.q = this.h.centerY() - (height / 2.0f);
        } else {
            this.q = this.M.descent() + (this.h.bottom - height);
        }
        int i4 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i4 == 1) {
            this.s = this.h.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 != 5) {
            this.s = this.h.left;
        } else {
            this.s = this.h.right - fMeasureText2;
        }
        f();
        A(f);
        d(this.c);
    }

    public final void p(int i, int i2, int i3, int i4) {
        Rect rect = this.i;
        if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
            return;
        }
        rect.set(i, i2, i3, i4);
        this.L = true;
        n();
    }

    public final void q(int i) {
        vj3 vj3Var = new vj3(this.a.getContext(), i);
        ColorStateList colorStateList = vj3Var.j;
        if (colorStateList != null) {
            this.p = colorStateList;
        }
        float f = vj3Var.k;
        if (f != 0.0f) {
            this.n = f;
        }
        ColorStateList colorStateList2 = vj3Var.a;
        if (colorStateList2 != null) {
            this.T = colorStateList2;
        }
        this.R = vj3Var.e;
        this.S = vj3Var.f;
        this.Q = vj3Var.g;
        this.Y = vj3Var.i;
        ru ruVar = this.A;
        if (ruVar != null) {
            ruVar.c = true;
        }
        C0082a c0082a = new C0082a();
        vj3Var.a();
        this.A = new ru(c0082a, vj3Var.n);
        vj3Var.c(this.a.getContext(), this.A);
        o(false);
    }

    public final void r(ColorStateList colorStateList) {
        if (this.p != colorStateList) {
            this.p = colorStateList;
            o(false);
        }
    }

    public final void s(int i) {
        if (this.l != i) {
            this.l = i;
            o(false);
        }
    }

    public final void t(Typeface typeface) {
        ru ruVar = this.A;
        boolean z = true;
        if (ruVar != null) {
            ruVar.c = true;
        }
        if (this.w != typeface) {
            this.w = typeface;
        } else {
            z = false;
        }
        if (z) {
            o(false);
        }
    }

    public final void u(int i, int i2, int i3, int i4) {
        Rect rect = this.h;
        if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
            return;
        }
        rect.set(i, i2, i3, i4);
        this.L = true;
        n();
    }

    public final void v(int i) {
        vj3 vj3Var = new vj3(this.a.getContext(), i);
        ColorStateList colorStateList = vj3Var.j;
        if (colorStateList != null) {
            this.o = colorStateList;
        }
        float f = vj3Var.k;
        if (f != 0.0f) {
            this.m = f;
        }
        ColorStateList colorStateList2 = vj3Var.a;
        if (colorStateList2 != null) {
            this.X = colorStateList2;
        }
        this.V = vj3Var.e;
        this.W = vj3Var.f;
        this.U = vj3Var.g;
        this.Z = vj3Var.i;
        ru ruVar = this.z;
        if (ruVar != null) {
            ruVar.c = true;
        }
        b bVar = new b();
        vj3Var.a();
        this.z = new ru(bVar, vj3Var.n);
        vj3Var.c(this.a.getContext(), this.z);
        o(false);
    }

    public final void w(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            o(false);
        }
    }

    public final void x(int i) {
        if (this.k != i) {
            this.k = i;
            o(false);
        }
    }

    public final void y(Typeface typeface) {
        ru ruVar = this.z;
        boolean z = true;
        if (ruVar != null) {
            ruVar.c = true;
        }
        if (this.x != typeface) {
            this.x = typeface;
        } else {
            z = false;
        }
        if (z) {
            o(false);
        }
    }

    public final void z(float f) {
        float fClamp = MathUtils.clamp(f, 0.0f, 1.0f);
        if (fClamp != this.c) {
            this.c = fClamp;
            d(fClamp);
        }
    }
}
