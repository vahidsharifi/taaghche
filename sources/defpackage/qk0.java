package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import defpackage.bk;

/* JADX INFO: loaded from: classes2.dex */
public final class qk0<S extends bk> extends yn0 {
    public static final FloatPropertyCompat<qk0> q = new a();
    public bo0<S> l;
    public final SpringForce m;
    public final SpringAnimation n;
    public float o;
    public boolean p;

    public static class a extends FloatPropertyCompat<qk0> {
        public a() {
            super("indicatorLevel");
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(qk0 qk0Var) {
            return qk0Var.o * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(qk0 qk0Var, float f) {
            qk0Var.h(f / 10000.0f);
        }
    }

    public qk0(@NonNull Context context, @NonNull bk bkVar, @NonNull bo0<S> bo0Var) {
        super(context, bkVar);
        this.p = false;
        this.l = bo0Var;
        bo0Var.b = this;
        SpringForce springForce = new SpringForce();
        this.m = springForce;
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(this, q);
        this.n = springAnimation;
        springAnimation.setSpring(springForce);
        if (this.h != 1.0f) {
            this.h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            bo0<S> bo0Var = this.l;
            float fB = b();
            bo0Var.a.a();
            bo0Var.a(canvas, fB);
            this.l.c(canvas, this.i);
            this.l.b(canvas, this.i, 0.0f, this.o, et.a(this.b.c[0], this.j));
            canvas.restore();
        }
    }

    @Override // defpackage.yn0
    public final boolean g(boolean z, boolean z2, boolean z3) {
        boolean zG = super.g(z, z2, z3);
        float fA = this.c.a(this.a.getContentResolver());
        if (fA == 0.0f) {
            this.p = true;
        } else {
            this.p = false;
            this.m.setStiffness(50.0f / fA);
        }
        return zG;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.l.d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.l.e();
    }

    public final void h(float f) {
        this.o = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.n.skipToEnd();
        h(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        if (this.p) {
            this.n.skipToEnd();
            h(i / 10000.0f);
            return true;
        }
        this.n.setStartValue(this.o * 10000.0f);
        this.n.animateToFinalPosition(i);
        return true;
    }
}
