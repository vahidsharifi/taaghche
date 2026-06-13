package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.material.card.MaterialCardView;
import defpackage.g93;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class r02 {
    public static final double t = Math.cos(Math.toRadians(45.0d));

    @NonNull
    public final MaterialCardView a;

    @NonNull
    public final z02 c;

    @NonNull
    public final z02 d;

    @Dimension
    public int e;

    @Dimension
    public int f;

    @Dimension
    public int g;

    @Nullable
    public Drawable h;

    @Nullable
    public Drawable i;

    @Nullable
    public ColorStateList j;

    @Nullable
    public ColorStateList k;

    @Nullable
    public g93 l;

    @Nullable
    public ColorStateList m;

    @Nullable
    public Drawable n;

    @Nullable
    public LayerDrawable o;

    @Nullable
    public z02 p;

    @Nullable
    public z02 q;
    public boolean s;

    @NonNull
    public final Rect b = new Rect();
    public boolean r = false;

    public class a extends InsetDrawable {
        public a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public final int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public final int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public final boolean getPadding(Rect rect) {
            return false;
        }
    }

    public r02(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i) {
        this.a = materialCardView;
        z02 z02Var = new z02(materialCardView.getContext(), attributeSet, i, 2132017969);
        this.c = z02Var;
        z02Var.o(materialCardView.getContext());
        z02Var.u(-12303292);
        g93 g93Var = z02Var.a.a;
        g93Var.getClass();
        g93.a aVar = new g93.a(g93Var);
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, b50.k, i, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            aVar.c(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.d = new z02();
        h(new g93(aVar));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final float a() {
        float fB = b(this.l.a, this.c.m());
        oa0 oa0Var = this.l.b;
        z02 z02Var = this.c;
        float fMax = Math.max(fB, b(oa0Var, z02Var.a.a.f.a(z02Var.i())));
        oa0 oa0Var2 = this.l.c;
        z02 z02Var2 = this.c;
        float fB2 = b(oa0Var2, z02Var2.a.a.g.a(z02Var2.i()));
        oa0 oa0Var3 = this.l.d;
        z02 z02Var3 = this.c;
        return Math.max(fMax, Math.max(fB2, b(oa0Var3, z02Var3.a.a.h.a(z02Var3.i()))));
    }

    public final float b(oa0 oa0Var, float f) {
        if (!(oa0Var instanceof lz2)) {
            if (oa0Var instanceof qc0) {
                return f / 2.0f;
            }
            return 0.0f;
        }
        double d = 1.0d - t;
        double d2 = f;
        Double.isNaN(d2);
        return (float) (d * d2);
    }

    public final float c() {
        return (this.a.getMaxCardElevation() * 1.5f) + (j() ? a() : 0.0f);
    }

    @NonNull
    public final Drawable d() {
        Drawable rippleDrawable;
        if (this.n == null) {
            if (az2.a) {
                this.q = new z02(this.l);
                rippleDrawable = new RippleDrawable(this.j, null, this.q);
            } else {
                StateListDrawable stateListDrawable = new StateListDrawable();
                z02 z02Var = new z02(this.l);
                this.p = z02Var;
                z02Var.r(this.j);
                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, this.p);
                rippleDrawable = stateListDrawable;
            }
            this.n = rippleDrawable;
        }
        if (this.o == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.n, this.d, this.i});
            this.o = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.o;
    }

    @NonNull
    public final Drawable e(Drawable drawable) {
        int iCeil;
        int i;
        if ((Build.VERSION.SDK_INT < 21) || this.a.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil(c());
            iCeil = (int) Math.ceil(this.a.getMaxCardElevation() + (j() ? a() : 0.0f));
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new a(drawable, iCeil, i, iCeil, i);
    }

    public final void f(ColorStateList colorStateList) {
        this.c.r(colorStateList);
    }

    public final void g(@Nullable Drawable drawable) {
        this.i = drawable;
        if (drawable != null) {
            Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
            this.i = drawableMutate;
            DrawableCompat.setTintList(drawableMutate, this.k);
            boolean zIsChecked = this.a.isChecked();
            Drawable drawable2 = this.i;
            if (drawable2 != null) {
                drawable2.setAlpha(zIsChecked ? 255 : 0);
            }
        }
        LayerDrawable layerDrawable = this.o;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.i);
        }
    }

    public final void h(@NonNull g93 g93Var) {
        this.l = g93Var;
        this.c.setShapeAppearanceModel(g93Var);
        this.c.B = !r0.p();
        z02 z02Var = this.d;
        if (z02Var != null) {
            z02Var.setShapeAppearanceModel(g93Var);
        }
        z02 z02Var2 = this.q;
        if (z02Var2 != null) {
            z02Var2.setShapeAppearanceModel(g93Var);
        }
        z02 z02Var3 = this.p;
        if (z02Var3 != null) {
            z02Var3.setShapeAppearanceModel(g93Var);
        }
    }

    public final boolean i() {
        if (this.a.getPreventCornerOverlap()) {
            if (!(Build.VERSION.SDK_INT >= 21 && this.c.p())) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.a.getPreventCornerOverlap()) {
            if ((Build.VERSION.SDK_INT >= 21 && this.c.p()) && this.a.getUseCompatPadding()) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        Drawable drawable = this.h;
        Drawable drawableD = this.a.isClickable() ? d() : this.d;
        this.h = drawableD;
        if (drawable != drawableD) {
            if (Build.VERSION.SDK_INT < 23 || !(this.a.getForeground() instanceof InsetDrawable)) {
                this.a.setForeground(e(drawableD));
            } else {
                ((InsetDrawable) this.a.getForeground()).setDrawable(drawableD);
            }
        }
    }

    public final void l() {
        float f = 0.0f;
        float fA = i() || j() ? a() : 0.0f;
        if (this.a.getPreventCornerOverlap() && (Build.VERSION.SDK_INT < 21 || this.a.getUseCompatPadding())) {
            double d = 1.0d - t;
            double cardViewRadius = this.a.getCardViewRadius();
            Double.isNaN(cardViewRadius);
            Double.isNaN(cardViewRadius);
            f = (float) (d * cardViewRadius);
        }
        int i = (int) (fA - f);
        MaterialCardView materialCardView = this.a;
        Rect rect = this.b;
        materialCardView.g(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
    }

    public final void m() {
        if (!this.r) {
            this.a.setBackgroundInternal(e(this.c));
        }
        this.a.setForeground(e(this.h));
    }

    public final void n() {
        Drawable drawable;
        if (az2.a && (drawable = this.n) != null) {
            ((RippleDrawable) drawable).setColor(this.j);
            return;
        }
        z02 z02Var = this.p;
        if (z02Var != null) {
            z02Var.r(this.j);
        }
    }

    public final void o() {
        this.d.y(this.g, this.m);
    }
}
