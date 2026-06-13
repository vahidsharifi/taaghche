package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.util.StateSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.ad0;
import defpackage.ah1;
import defpackage.az2;
import defpackage.e42;
import defpackage.ea3;
import defpackage.f93;
import defpackage.g93;
import defpackage.h12;
import defpackage.h42;
import defpackage.j8;
import defpackage.lq;
import defpackage.m8;
import defpackage.mz0;
import defpackage.nz0;
import defpackage.vy2;
import defpackage.xe3;
import defpackage.z02;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static final FastOutLinearInInterpolator D = j8.c;
    public static final int[] E = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] F = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] G = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_enabled};
    public static final int[] J = new int[0];

    @Nullable
    public nz0 C;

    @Nullable
    public g93 a;

    @Nullable
    public z02 b;

    @Nullable
    public Drawable c;

    @Nullable
    public lq d;

    @Nullable
    public LayerDrawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;

    @NonNull
    public final xe3 l;

    @Nullable
    public Animator m;

    @Nullable
    public e42 n;

    @Nullable
    public e42 o;
    public float p;
    public int r;
    public ArrayList<Animator.AnimatorListener> t;
    public ArrayList<Animator.AnimatorListener> u;
    public ArrayList<f> v;
    public final FloatingActionButton w;
    public final f93 x;
    public boolean g = true;
    public float q = 1.0f;
    public int s = 0;
    public final Rect y = new Rect();
    public final RectF z = new RectF();
    public final RectF A = new RectF();
    public final Matrix B = new Matrix();

    public class a extends h12 {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            d.this.q = f;
            matrix.getValues(this.a);
            matrix2.getValues(this.b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.b;
                float f2 = fArr[i];
                float[] fArr2 = this.a;
                fArr[i] = ((f2 - fArr2[i]) * f) + fArr2[i];
            }
            this.c.setValues(this.b);
            return this.c;
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ float f;
        public final /* synthetic */ float g;
        public final /* synthetic */ Matrix h;

        public b(float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = f6;
            this.g = f7;
            this.h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            d.this.w.setAlpha(j8.a(this.a, this.b, 0.0f, 0.2f, fFloatValue));
            FloatingActionButton floatingActionButton = d.this.w;
            float f = this.c;
            floatingActionButton.setScaleX(((this.d - f) * fFloatValue) + f);
            FloatingActionButton floatingActionButton2 = d.this.w;
            float f2 = this.e;
            floatingActionButton2.setScaleY(((this.d - f2) * fFloatValue) + f2);
            d dVar = d.this;
            float f3 = this.f;
            float f4 = this.g;
            dVar.q = ad0.b(f4, f3, fFloatValue, f3);
            dVar.a(ad0.b(f4, f3, fFloatValue, f3), this.h);
            d.this.w.setImageMatrix(this.h);
        }
    }

    public class c extends i {
        public c(d dVar) {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    public class C0081d extends i {
        public C0081d() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            d dVar = d.this;
            return dVar.h + dVar.i;
        }
    }

    public class e extends i {
        public e() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            d dVar = d.this;
            return dVar.h + dVar.j;
        }
    }

    public interface f {
        void a();

        void b();
    }

    public interface g {
    }

    public class h extends i {
        public h() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.i
        public final float a() {
            return d.this.h;
        }
    }

    public abstract class i extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;
        public float b;
        public float c;

        public i() {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            d.this.w((int) this.c);
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (!this.a) {
                z02 z02Var = d.this.b;
                this.b = z02Var == null ? 0.0f : z02Var.a.n;
                this.c = a();
                this.a = true;
            }
            d dVar = d.this;
            float f = this.b;
            dVar.w((int) ((valueAnimator.getAnimatedFraction() * (this.c - f)) + f));
        }
    }

    public d(FloatingActionButton floatingActionButton, f93 f93Var) {
        this.w = floatingActionButton;
        this.x = f93Var;
        xe3 xe3Var = new xe3();
        this.l = xe3Var;
        xe3Var.a(E, d(new e()));
        xe3Var.a(F, d(new C0081d()));
        xe3Var.a(G, d(new C0081d()));
        xe3Var.a(H, d(new C0081d()));
        xe3Var.a(I, d(new h()));
        xe3Var.a(J, d(new c(this)));
        this.p = floatingActionButton.getRotation();
    }

    public final void a(float f2, @NonNull Matrix matrix) {
        matrix.reset();
        if (this.w.getDrawable() == null || this.r == 0) {
            return;
        }
        RectF rectF = this.z;
        RectF rectF2 = this.A;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i2 = this.r;
        rectF2.set(0.0f, 0.0f, i2, i2);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i3 = this.r;
        matrix.postScale(f2, f2, i3 / 2.0f, i3 / 2.0f);
    }

    @NonNull
    public final AnimatorSet b(@NonNull e42 e42Var, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        e42Var.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        e42Var.f("scale").a(objectAnimatorOfFloat2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new mz0());
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        e42Var.f("scale").a(objectAnimatorOfFloat3);
        if (i2 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new mz0());
        }
        arrayList.add(objectAnimatorOfFloat3);
        a(f4, this.B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.w, new ah1(), new a(), new Matrix(this.B));
        e42Var.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        m8.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f2, float f3, float f4) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this.w.getAlpha(), f2, this.w.getScaleX(), f3, this.w.getScaleY(), this.q, f4, new Matrix(this.B)));
        arrayList.add(valueAnimatorOfFloat);
        m8.a(animatorSet, arrayList);
        animatorSet.setDuration(h42.c(this.w.getContext(), this.w.getContext().getResources().getInteger(ir.mservices.mybook.R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(h42.d(this.w.getContext(), j8.b));
        return animatorSet;
    }

    @NonNull
    public final ValueAnimator d(@NonNull i iVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(iVar);
        valueAnimator.addUpdateListener(iVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public z02 e() {
        return new z02((g93) Preconditions.checkNotNull(this.a));
    }

    public float f() {
        return this.h;
    }

    public void g(@NonNull Rect rect) {
        int sizeDimension = this.f ? (this.k - this.w.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.g ? f() + this.j : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void h(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i2) {
        z02 z02VarE = e();
        this.b = z02VarE;
        z02VarE.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.u(-12303292);
        this.b.o(this.w.getContext());
        vy2 vy2Var = new vy2(this.b.a.a);
        vy2Var.setTintList(az2.c(colorStateList2));
        this.c = vy2Var;
        this.e = new LayerDrawable(new Drawable[]{(Drawable) Preconditions.checkNotNull(this.b), vy2Var});
    }

    public final boolean i() {
        return this.w.getVisibility() == 0 ? this.s == 1 : this.s != 2;
    }

    public final boolean j() {
        return this.w.getVisibility() != 0 ? this.s == 2 : this.s != 1;
    }

    public void k() {
        xe3 xe3Var = this.l;
        ValueAnimator valueAnimator = xe3Var.c;
        if (valueAnimator != null) {
            valueAnimator.end();
            xe3Var.c = null;
        }
    }

    public void l() {
    }

    public void m(int[] iArr) {
        xe3.b bVar;
        ValueAnimator valueAnimator;
        xe3 xe3Var = this.l;
        int size = xe3Var.a.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                bVar = null;
                break;
            }
            bVar = xe3Var.a.get(i2);
            if (StateSet.stateSetMatches(bVar.a, iArr)) {
                break;
            } else {
                i2++;
            }
        }
        xe3.b bVar2 = xe3Var.b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && (valueAnimator = xe3Var.c) != null) {
            valueAnimator.cancel();
            xe3Var.c = null;
        }
        xe3Var.b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator2 = bVar.b;
            xe3Var.c = valueAnimator2;
            valueAnimator2.start();
        }
    }

    public void n(float f2, float f3, float f4) {
        v();
        w(f2);
    }

    public final void o() {
        ArrayList<f> arrayList = this.v;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public final void p() {
        ArrayList<f> arrayList = this.v;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public final void q(float f2) {
        this.q = f2;
        Matrix matrix = this.B;
        a(f2, matrix);
        this.w.setImageMatrix(matrix);
    }

    public void r(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, az2.c(colorStateList));
        }
    }

    public final void s(@NonNull g93 g93Var) {
        this.a = g93Var;
        z02 z02Var = this.b;
        if (z02Var != null) {
            z02Var.setShapeAppearanceModel(g93Var);
        }
        Object obj = this.c;
        if (obj instanceof ea3) {
            ((ea3) obj).setShapeAppearanceModel(g93Var);
        }
        lq lqVar = this.d;
        if (lqVar != null) {
            lqVar.o = g93Var;
            lqVar.invalidateSelf();
        }
    }

    public boolean t() {
        return true;
    }

    public void u() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.p % 90.0f != 0.0f) {
                if (this.w.getLayerType() != 1) {
                    this.w.setLayerType(1, null);
                }
            } else if (this.w.getLayerType() != 0) {
                this.w.setLayerType(0, null);
            }
        }
        z02 z02Var = this.b;
        if (z02Var != null) {
            z02Var.v((int) this.p);
        }
    }

    public final void v() {
        Rect rect = this.y;
        g(rect);
        Preconditions.checkNotNull(this.e, "Didn't initialize content background");
        if (t()) {
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) this.e, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.b bVar = (FloatingActionButton.b) this.x;
            bVar.getClass();
            super/*android.view.View*/.setBackgroundDrawable(insetDrawable);
        } else {
            f93 f93Var = this.x;
            LayerDrawable layerDrawable = this.e;
            FloatingActionButton.b bVar2 = (FloatingActionButton.b) f93Var;
            bVar2.getClass();
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            }
        }
        f93 f93Var2 = this.x;
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        FloatingActionButton.b bVar3 = (FloatingActionButton.b) f93Var2;
        FloatingActionButton.this.m.set(i2, i3, i4, i5);
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        int i6 = floatingActionButton.j;
        floatingActionButton.setPadding(i2 + i6, i3 + i6, i4 + i6, i5 + i6);
    }

    public final void w(float f2) {
        z02 z02Var = this.b;
        if (z02Var != null) {
            z02Var.q(f2);
        }
    }
}
