package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.floatingactionbutton.d;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
public final class oz0 extends d {

    public static class a extends z02 {
        public a(g93 g93Var) {
            super(g93Var);
        }

        @Override // defpackage.z02, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public oz0(FloatingActionButton floatingActionButton, f93 f93Var) {
        super(floatingActionButton, f93Var);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    @NonNull
    public final z02 e() {
        return new a((g93) Preconditions.checkNotNull(this.a));
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final float f() {
        return this.w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void g(@NonNull Rect rect) {
        if (FloatingActionButton.this.l) {
            super.g(rect);
            return;
        }
        if (!this.f || this.w.getSizeDimension() >= this.k) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.k - this.w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void h(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
        a aVar = new a((g93) Preconditions.checkNotNull(this.a));
        this.b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.o(this.w.getContext());
        if (i > 0) {
            Context context = this.w.getContext();
            lq lqVar = new lq((g93) Preconditions.checkNotNull(this.a));
            int color = ContextCompat.getColor(context, R.color.design_fab_stroke_top_outer_color);
            int color2 = ContextCompat.getColor(context, R.color.design_fab_stroke_top_inner_color);
            int color3 = ContextCompat.getColor(context, R.color.design_fab_stroke_end_inner_color);
            int color4 = ContextCompat.getColor(context, R.color.design_fab_stroke_end_outer_color);
            lqVar.i = color;
            lqVar.j = color2;
            lqVar.k = color3;
            lqVar.l = color4;
            float f = i;
            if (lqVar.h != f) {
                lqVar.h = f;
                lqVar.b.setStrokeWidth(f * 1.3333f);
                lqVar.n = true;
                lqVar.invalidateSelf();
            }
            lqVar.b(colorStateList);
            this.d = lqVar;
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) Preconditions.checkNotNull(this.d), (Drawable) Preconditions.checkNotNull(this.b)});
        } else {
            this.d = null;
            layerDrawable = this.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(az2.c(colorStateList2), layerDrawable, null);
        this.c = rippleDrawable;
        this.e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void k() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void l() {
        v();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void m(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            if (!this.w.isEnabled()) {
                this.w.setElevation(0.0f);
                this.w.setTranslationZ(0.0f);
                return;
            }
            this.w.setElevation(this.h);
            if (this.w.isPressed()) {
                this.w.setTranslationZ(this.j);
            } else if (this.w.isFocused() || this.w.isHovered()) {
                this.w.setTranslationZ(this.i);
            } else {
                this.w.setTranslationZ(0.0f);
            }
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void n(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 21) {
            this.w.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(d.E, x(f, f3));
            stateListAnimator.addState(d.F, x(f, f2));
            stateListAnimator.addState(d.G, x(f, f2));
            stateListAnimator.addState(d.H, x(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.w, Key.ELEVATION, f).setDuration(0L));
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.w;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(d.D);
            stateListAnimator.addState(d.I, animatorSet);
            stateListAnimator.addState(d.J, x(0.0f, 0.0f));
            this.w.setStateListAnimator(stateListAnimator);
        }
        if (t()) {
            v();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void r(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(az2.c(colorStateList));
        } else if (drawable != null) {
            DrawableCompat.setTintList(drawable, az2.c(colorStateList));
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final boolean t() {
        if (!FloatingActionButton.this.l) {
            if (!this.f || this.w.getSizeDimension() >= this.k) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void u() {
    }

    @NonNull
    public final Animator x(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.w, Key.ELEVATION, f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(d.D);
        return animatorSet;
    }
}
