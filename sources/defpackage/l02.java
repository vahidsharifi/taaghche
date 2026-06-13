package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButton;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class l02 {
    public static final boolean t;
    public final MaterialButton a;

    @NonNull
    public g93 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    @Nullable
    public PorterDuff.Mode i;

    @Nullable
    public ColorStateList j;

    @Nullable
    public ColorStateList k;

    @Nullable
    public ColorStateList l;

    @Nullable
    public Drawable m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public LayerDrawable r;
    public int s;

    static {
        t = Build.VERSION.SDK_INT >= 21;
    }

    public l02(MaterialButton materialButton, @NonNull g93 g93Var) {
        this.a = materialButton;
        this.b = g93Var;
    }

    @Nullable
    public final ea3 a() {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.r.getNumberOfLayers() > 2 ? (ea3) this.r.getDrawable(2) : (ea3) this.r.getDrawable(1);
    }

    @Nullable
    public final z02 b(boolean z) {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return t ? (z02) ((LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0) : (z02) this.r.getDrawable(!z ? 1 : 0);
    }

    public final void c(@Nullable ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            boolean z = t;
            if (z && (this.a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.a.getBackground()).setColor(az2.c(colorStateList));
            } else {
                if (z || !(this.a.getBackground() instanceof vy2)) {
                    return;
                }
                ((vy2) this.a.getBackground()).setTintList(az2.c(colorStateList));
            }
        }
    }

    public final void d(@NonNull g93 g93Var) {
        this.b = g93Var;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(g93Var);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(g93Var);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(g93Var);
        }
    }

    public final void e(@Dimension int i, @Dimension int i2) {
        int paddingStart = ViewCompat.getPaddingStart(this.a);
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = ViewCompat.getPaddingEnd(this.a);
        int paddingBottom = this.a.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            f();
        }
        ViewCompat.setPaddingRelative(this.a, paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f() {
        Drawable insetDrawable;
        MaterialButton materialButton = this.a;
        z02 z02Var = new z02(this.b);
        z02Var.o(this.a.getContext());
        DrawableCompat.setTintList(z02Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            DrawableCompat.setTintMode(z02Var, mode);
        }
        z02Var.y(this.h, this.k);
        z02 z02Var2 = new z02(this.b);
        z02Var2.setTint(0);
        z02Var2.x(this.h, this.n ? et.f(this.a, R.attr.colorSurface) : 0);
        if (t) {
            z02 z02Var3 = new z02(this.b);
            this.m = z02Var3;
            DrawableCompat.setTint(z02Var3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(az2.c(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{z02Var2, z02Var}), this.c, this.e, this.d, this.f), this.m);
            this.r = rippleDrawable;
            insetDrawable = rippleDrawable;
        } else {
            vy2 vy2Var = new vy2(this.b);
            this.m = vy2Var;
            DrawableCompat.setTintList(vy2Var, az2.c(this.l));
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{z02Var2, z02Var, this.m});
            this.r = layerDrawable;
            insetDrawable = new InsetDrawable((Drawable) layerDrawable, this.c, this.e, this.d, this.f);
        }
        materialButton.setInternalBackground(insetDrawable);
        z02 z02VarB = b(false);
        if (z02VarB != null) {
            z02VarB.q(this.s);
        }
    }

    public final void g() {
        z02 z02VarB = b(false);
        z02 z02VarB2 = b(true);
        if (z02VarB != null) {
            z02VarB.y(this.h, this.k);
            if (z02VarB2 != null) {
                z02VarB2.x(this.h, this.n ? et.f(this.a, R.attr.colorSurface) : 0);
            }
        }
    }
}
