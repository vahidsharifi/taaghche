package defpackage;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import defpackage.ip1;
import defpackage.rn0;
import ir.mservices.mybook.R;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class wy2 extends ip1 implements uy2 {
    public PorterDuffColorFilter A;
    public boolean B;
    public boolean C;
    public zy2 D;
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public zy2[] I;
    public int J;
    public Paint K;
    public float L;
    public boolean M;
    public Drawable N;
    public int O;
    public final Rect k;
    public final Rect l;
    public final Rect m;
    public final Rect n;
    public a o;
    public Drawable p;
    public sy2 q;
    public Bitmap r;
    public BitmapShader s;
    public Canvas y;
    public Matrix z;

    public wy2(a aVar, Resources resources) {
        super(null, null);
        this.k = new Rect();
        this.l = new Rect();
        this.m = new Rect();
        this.n = new Rect();
        this.J = 0;
        this.L = 1.0f;
        a aVar2 = new a(aVar, this, resources);
        this.o = aVar2;
        this.b = aVar2;
        if (aVar2.a > 0) {
            f();
            j();
        }
        if (resources != null) {
            this.L = resources.getDisplayMetrics().density;
        }
        r();
    }

    @Override // defpackage.uy2
    public final void a() {
    }

    @Override // defpackage.ip1, defpackage.uw1, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        if (this.o == null) {
            return;
        }
        r();
    }

    @Override // defpackage.uy2
    public final int c() {
        return this.O;
    }

    @Override // defpackage.ip1, defpackage.uw1, android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        a aVar = this.o;
        return (aVar != null && aVar.canApplyTheme()) || super.canApplyTheme();
    }

    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [android.graphics.Matrix, android.graphics.PorterDuffColorFilter] */
    /* JADX WARN: Type inference failed for: r4v33 */
    @Override // android.graphics.drawable.Drawable, defpackage.uy2
    public final void draw(@NonNull Canvas canvas) {
        int i;
        byte b;
        ?? r4;
        sy2 sy2Var;
        zy2[] zy2VarArr = this.I;
        int i2 = this.J;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (!zy2VarArr[i4].s) {
                zy2VarArr[i3] = zy2VarArr[i4];
                i3++;
            }
        }
        for (int i5 = i3; i5 < i2; i5++) {
            zy2VarArr[i5] = null;
        }
        this.J = i3;
        Rect dirtyBounds = getDirtyBounds();
        int iSave = canvas.save();
        canvas.clipRect(dirtyBounds);
        m(canvas);
        zy2 zy2Var = this.D;
        sy2 sy2Var2 = this.q;
        int i6 = this.J;
        if (zy2Var != null || i6 > 0 || (sy2Var2 != null && sy2Var2.k())) {
            float fExactCenterX = this.l.exactCenterX();
            float fExactCenterY = this.l.exactCenterY();
            canvas.translate(fExactCenterX, fExactCenterY);
            if (!this.B) {
                if (this.D != null || this.J > 0 || ((sy2Var = this.q) != null && sy2Var.k())) {
                    Drawable drawable = this.p;
                    if (drawable != null) {
                        b = drawable.getOpacity() == -1 ? (byte) 0 : (byte) 2;
                    } else {
                        ip1.b bVar = this.b;
                        ip1.a[] aVarArr = bVar.b;
                        int i7 = bVar.a;
                        for (int i8 = 0; i8 < i7; i8++) {
                            if (aVarArr[i8].a.getOpacity() != -1) {
                                b = 1;
                                break;
                            }
                        }
                    }
                } else {
                    b = -1;
                }
                if (b != -1) {
                    this.B = true;
                    Rect bounds = getBounds();
                    if (b == 0 || bounds.isEmpty()) {
                        Bitmap bitmap = this.r;
                        if (bitmap != null) {
                            bitmap.recycle();
                            r4 = 0;
                            this.r = null;
                            this.s = null;
                            this.y = null;
                        } else {
                            r4 = 0;
                        }
                        this.z = r4;
                        this.A = r4;
                    } else {
                        Bitmap bitmap2 = this.r;
                        if (bitmap2 != null && bitmap2.getWidth() == bounds.width() && this.r.getHeight() == bounds.height()) {
                            this.r.eraseColor(0);
                        } else {
                            Bitmap bitmap3 = this.r;
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                            }
                            this.r = Bitmap.createBitmap(bounds.width(), bounds.height(), Bitmap.Config.ALPHA_8);
                            Bitmap bitmap4 = this.r;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            this.s = new BitmapShader(bitmap4, tileMode, tileMode);
                            this.y = new Canvas(this.r);
                        }
                        Matrix matrix = this.z;
                        if (matrix == null) {
                            this.z = new Matrix();
                        } else {
                            matrix.reset();
                        }
                        if (this.A == null) {
                            this.A = new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN);
                        }
                        int i9 = bounds.left;
                        int i10 = bounds.top;
                        this.y.translate(-i9, -i10);
                        if (b == 2) {
                            this.p.draw(this.y);
                        } else if (b == 1) {
                            m(this.y);
                        }
                        this.y.translate(i9, i10);
                    }
                }
            }
            if (this.s != null) {
                Rect bounds2 = getBounds();
                this.z.setTranslate(bounds2.left - fExactCenterX, bounds2.top - fExactCenterY);
                this.s.setLocalMatrix(this.z);
            }
            int colorForState = this.o.t.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK);
            int iAlpha = (Color.alpha(colorForState) / 2) << 24;
            if (this.K == null) {
                Paint paint = new Paint();
                this.K = paint;
                paint.setAntiAlias(true);
                this.K.setStyle(Paint.Style.FILL);
            }
            Paint paint2 = this.K;
            PorterDuffColorFilter porterDuffColorFilter = this.A;
            if (porterDuffColorFilter != null) {
                int i11 = colorForState | ViewCompat.MEASURED_STATE_MASK;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                if (Build.VERSION.SDK_INT < 21) {
                    rn0.a aVar = rn0.b;
                    aVar.getClass();
                    int i12 = (i11 + 31) * 31;
                    if (aVar.get(Integer.valueOf(mode.hashCode() + i12)) == null) {
                        aVar.put(Integer.valueOf(mode.hashCode() + i12), new PorterDuffColorFilter(i11, mode));
                    }
                    i = 0;
                } else {
                    Class<?>[] clsArr = rn0.c;
                    i = 0;
                    Object[] objArr = {Integer.valueOf(i11)};
                    try {
                        Method method = rn0.a.get("setColor");
                        if (method != null) {
                            method.invoke(porterDuffColorFilter, objArr);
                        } else {
                            Method declaredMethod = porterDuffColorFilter.getClass().getDeclaredMethod("setColor", clsArr);
                            rn0.a.put("setColor", declaredMethod);
                            declaredMethod.invoke(porterDuffColorFilter, objArr);
                        }
                    } catch (Exception unused) {
                        l2.c(porterDuffColorFilter);
                    }
                }
                paint2.setColor(iAlpha);
                paint2.setColorFilter(this.A);
                paint2.setShader(this.s);
            } else {
                i = 0;
                paint2.setColor((colorForState & ViewCompat.MEASURED_SIZE_MASK) | iAlpha);
                paint2.setColorFilter(null);
                paint2.setShader(null);
            }
            if (sy2Var2 != null && sy2Var2.k()) {
                sy2Var2.j(canvas, paint2);
            }
            if (i6 > 0) {
                zy2[] zy2VarArr2 = this.I;
                while (i < i6) {
                    zy2VarArr2[i].k(canvas, paint2);
                    i++;
                }
            }
            if (zy2Var != null) {
                zy2Var.k(canvas, paint2);
            }
            canvas.translate(-fExactCenterX, -fExactCenterY);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.ip1
    public final ip1.b e(ip1.b bVar, Resources resources) {
        return new a(bVar, this, resources);
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return hv.d(this.N);
    }

    @Override // defpackage.uy2
    public final Drawable getBackground() {
        return this.N;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (this.b.a > 0) {
            return getBounds();
        }
        Rect rect = this.m;
        Rect rect2 = this.n;
        rect2.set(rect);
        rect.setEmpty();
        int iExactCenterX = (int) this.l.exactCenterX();
        int iExactCenterY = (int) this.l.exactCenterY();
        Rect rect3 = this.k;
        zy2[] zy2VarArr = this.I;
        int i = this.J;
        for (int i2 = 0; i2 < i; i2++) {
            zy2VarArr[i2].l(rect3);
            rect3.offset(iExactCenterX, iExactCenterY);
            rect.union(rect3);
        }
        if (this.q != null) {
            int iCeil = (int) Math.ceil(r1.e);
            int i3 = -iCeil;
            rect3.set(i3, i3, iCeil, iCeil);
            rect3.offset(iExactCenterX, iExactCenterY);
            rect.union(rect3);
        }
        rect2.union(rect);
        if (Build.VERSION.SDK_INT >= 21) {
            rect2.union(super.getDirtyBounds());
        }
        return rect2;
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        rect.set(this.l);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(@NonNull Outline outline) {
        ip1.b bVar = this.b;
        ip1.a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (aVarArr[i2].l != R.id.carbon_mask) {
                aVarArr[i2].a.getOutline(outline);
                if (!outline.isEmpty()) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.uy2
    public final int getRadius() {
        return this.o.u;
    }

    @Override // defpackage.ip1, defpackage.uw1, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        int[] iArr;
        TypedArray typedArrayH = ip1.h(resources, theme, attributeSet, h61.P);
        a aVar = this.o;
        aVar.k |= tp3.b(typedArrayH);
        aVar.s = tp3.a(typedArrayH);
        ColorStateList colorStateList = typedArrayH.getColorStateList(0);
        if (colorStateList != null) {
            this.o.t = colorStateList;
        }
        a aVar2 = this.o;
        aVar2.u = typedArrayH.getDimensionPixelSize(1, aVar2.u);
        a aVar3 = this.o;
        if (aVar3.t == null && ((iArr = aVar3.s) == null || iArr[0] == 0)) {
            throw new XmlPullParserException(typedArrayH.getPositionDescription() + ": <ripple> requires a valid color attribute");
        }
        typedArrayH.recycle();
        ip1.b bVar = this.b;
        if (bVar.r != 1) {
            bVar.r = 1;
        }
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float f = this.L;
        float f2 = displayMetrics.density;
        if (f != f2) {
            this.L = f2;
            n(false);
        }
        r();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        n(true);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        zy2 zy2Var = this.D;
        if (zy2Var != null) {
            zy2Var.b();
        }
        sy2 sy2Var = this.q;
        if (sy2Var != null) {
            sy2Var.b();
        }
        l();
    }

    public final void l() {
        int i = this.J;
        zy2[] zy2VarArr = this.I;
        for (int i2 = 0; i2 < i; i2++) {
            zy2VarArr[i2].b();
        }
        if (zy2VarArr != null) {
            Arrays.fill(zy2VarArr, 0, i, (Object) null);
        }
        this.J = 0;
        n(false);
    }

    public final void m(Canvas canvas) {
        ip1.b bVar = this.b;
        ip1.a[] aVarArr = bVar.b;
        int i = bVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (aVarArr[i2].l != R.id.carbon_mask) {
                aVarArr[i2].a.draw(canvas);
            }
        }
    }

    @Override // defpackage.ip1, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        super.mutate();
        this.o = (a) this.b;
        this.p = g();
        return this;
    }

    public final void n(boolean z) {
        super.invalidateSelf();
        if (z) {
            this.B = false;
        }
    }

    public final void o() {
        int i = this.J;
        zy2[] zy2VarArr = this.I;
        for (int i2 = 0; i2 < i; i2++) {
            zy2VarArr[i2].f();
        }
        zy2 zy2Var = this.D;
        if (zy2Var != null) {
            zy2Var.f();
        }
        sy2 sy2Var = this.q;
        if (sy2Var != null) {
            sy2Var.f();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        k(rect);
        if (!this.M) {
            this.l.set(rect);
            o();
        }
        sy2 sy2Var = this.q;
        if (sy2Var != null && !sy2Var.d) {
            sy2Var.e = ty2.d(sy2Var.b);
        }
        zy2 zy2Var = this.D;
        if (zy2Var != null && !zy2Var.d) {
            zy2Var.e = ty2.d(zy2Var.b);
            zy2Var.i();
        }
        n(true);
    }

    @Override // defpackage.ip1, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z2 = true;
            } else if (i == 16842908) {
                z4 = true;
            } else if (i == 16842919) {
                z3 = true;
            }
        }
        boolean z5 = z2 && z3;
        if (this.E != z5) {
            this.E = z5;
            if (z5) {
                q();
            } else {
                zy2 zy2Var = this.D;
                if (zy2Var != null) {
                    if (this.I == null) {
                        this.I = new zy2[10];
                    }
                    zy2[] zy2VarArr = this.I;
                    int i2 = this.J;
                    this.J = i2 + 1;
                    zy2VarArr[i2] = zy2Var;
                    Animator animator = zy2Var.c;
                    if (animator != null) {
                        animator.cancel();
                        zy2Var.c = null;
                    }
                    Animator animatorJ = zy2Var.j();
                    zy2Var.c = animatorJ;
                    animatorJ.start();
                    this.D = null;
                }
            }
        }
        if (z4 || (z2 && z3)) {
            z = true;
        }
        if (this.C != z) {
            this.C = z;
            if (z) {
                p(z4);
            } else {
                sy2 sy2Var = this.q;
                if (sy2Var != null) {
                    Animator animator2 = sy2Var.c;
                    if (animator2 != null) {
                        animator2.cancel();
                        sy2Var.c = null;
                    }
                    Animator animatorI = sy2Var.i();
                    sy2Var.c = animatorI;
                    animatorI.start();
                }
            }
        }
        return zOnStateChange;
    }

    public final void p(boolean z) {
        if (this.q == null) {
            this.q = new sy2(this, this.l);
        }
        this.q.h(this.o.u, this.L);
        this.q.c(z);
    }

    public final void q() {
        float fExactCenterX;
        float fExactCenterY;
        if (this.J >= 10) {
            return;
        }
        if (this.D == null) {
            if (this.H) {
                this.H = false;
                fExactCenterX = this.F;
                fExactCenterY = this.G;
            } else {
                fExactCenterX = this.l.exactCenterX();
                fExactCenterY = this.l.exactCenterY();
            }
            this.D = new zy2(this, this.l, fExactCenterX, fExactCenterY, this.b.a > 0);
        }
        this.D.h(this.o.u, this.L);
        this.D.c(false);
    }

    public final void r() {
        this.p = g();
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        zy2 zy2Var = this.D;
        if (zy2Var == null || this.q == null) {
            this.F = f;
            this.G = f2;
            this.H = true;
        }
        if (zy2Var != null) {
            zy2Var.g = f;
            zy2Var.h = f2;
            zy2Var.i();
        }
    }

    @Override // defpackage.uw1, android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.M = true;
        this.l.set(i, i2, i3, i4);
        o();
    }

    @Override // defpackage.uy2
    public final void setRadius(int i) {
        this.o.u = i;
        n(false);
    }

    @Override // defpackage.ip1, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (!z) {
            zy2 zy2Var = this.D;
            if (zy2Var != null) {
                zy2Var.b();
                this.D = null;
                this.E = false;
            }
            sy2 sy2Var = this.q;
            if (sy2Var != null) {
                sy2Var.b();
                this.q = null;
                this.C = false;
            }
            l();
        } else if (visible) {
            if (this.E) {
                q();
            }
            if (this.C) {
                p(false);
            }
            jumpToCurrentState();
        }
        return visible;
    }

    public static class a extends ip1.b {
        public int[] s;
        public ColorStateList t;
        public int u;

        public a(ip1.b bVar, wy2 wy2Var, Resources resources) {
            super(bVar, wy2Var, resources);
            this.t = ColorStateList.valueOf(-65281);
            this.u = -1;
            if (bVar == null || !(bVar instanceof a)) {
                return;
            }
            a aVar = (a) bVar;
            this.s = aVar.s;
            this.t = aVar.t;
            this.u = aVar.u;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new wy2(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new wy2(this, resources);
        }
    }

    public wy2() {
        this(new a(null, null, null), null);
    }
}
