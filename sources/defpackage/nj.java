package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nj implements f42 {
    public final Context a;

    @NonNull
    public final ExtendedFloatingActionButton b;
    public final ArrayList<Animator.AnimatorListener> c = new ArrayList<>();
    public final n8 d;

    @Nullable
    public e42 e;

    @Nullable
    public e42 f;

    public class a extends Property<ExtendedFloatingActionButton, Float> {
        public a() {
            super(Float.class, "LABEL_OPACITY_PROPERTY");
        }

        @Override // android.util.Property
        public final Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            float fAlpha = (Color.alpha(extendedFloatingActionButton2.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton2.G.getColorForState(extendedFloatingActionButton2.getDrawableState(), nj.this.b.G.getDefaultColor()));
            LinearInterpolator linearInterpolator = j8.a;
            return Float.valueOf((fAlpha * 1.0f) + 0.0f);
        }

        @Override // android.util.Property
        public final void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            Float f2 = f;
            int colorForState = extendedFloatingActionButton2.G.getColorForState(extendedFloatingActionButton2.getDrawableState(), nj.this.b.G.getDefaultColor());
            float fFloatValue = f2.floatValue();
            LinearInterpolator linearInterpolator = j8.a;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (((((Color.alpha(colorForState) / 255.0f) - 0.0f) * fFloatValue) + 0.0f) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f2.floatValue() == 1.0f) {
                extendedFloatingActionButton2.l(extendedFloatingActionButton2.G);
            } else {
                extendedFloatingActionButton2.l(colorStateListValueOf);
            }
        }
    }

    public nj(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton, n8 n8Var) {
        this.b = extendedFloatingActionButton;
        this.a = extendedFloatingActionButton.getContext();
        this.d = n8Var;
    }

    @Override // defpackage.f42
    @CallSuper
    public void a() {
        this.d.a = null;
    }

    @Override // defpackage.f42
    @CallSuper
    public void e() {
        this.d.a = null;
    }

    @Override // defpackage.f42
    public AnimatorSet f() {
        return g(h());
    }

    @NonNull
    public final AnimatorSet g(@NonNull e42 e42Var) {
        ArrayList arrayList = new ArrayList();
        if (e42Var.g("opacity")) {
            arrayList.add(e42Var.d("opacity", this.b, View.ALPHA));
        }
        if (e42Var.g("scale")) {
            arrayList.add(e42Var.d("scale", this.b, View.SCALE_Y));
            arrayList.add(e42Var.d("scale", this.b, View.SCALE_X));
        }
        if (e42Var.g("width")) {
            arrayList.add(e42Var.d("width", this.b, ExtendedFloatingActionButton.H));
        }
        if (e42Var.g("height")) {
            arrayList.add(e42Var.d("height", this.b, ExtendedFloatingActionButton.I));
        }
        if (e42Var.g("paddingStart")) {
            arrayList.add(e42Var.d("paddingStart", this.b, ExtendedFloatingActionButton.J));
        }
        if (e42Var.g("paddingEnd")) {
            arrayList.add(e42Var.d("paddingEnd", this.b, ExtendedFloatingActionButton.K));
        }
        if (e42Var.g("labelOpacity")) {
            arrayList.add(e42Var.d("labelOpacity", this.b, new a()));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        m8.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final e42 h() {
        e42 e42Var = this.f;
        if (e42Var != null) {
            return e42Var;
        }
        if (this.e == null) {
            this.e = e42.b(this.a, b());
        }
        return (e42) Preconditions.checkNotNull(this.e);
    }

    @Override // defpackage.f42
    @CallSuper
    public void onAnimationStart(Animator animator) {
        n8 n8Var = this.d;
        Animator animator2 = n8Var.a;
        if (animator2 != null) {
            animator2.cancel();
        }
        n8Var.a = animator;
    }
}
