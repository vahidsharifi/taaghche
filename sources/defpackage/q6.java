package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class q6 {

    public static class a extends AnimatorListenerAdapter {
        public final /* synthetic */ ValueAnimator a;
        public final /* synthetic */ e93 b;

        public a(ValueAnimator valueAnimator, e93 e93Var) {
            this.a = valueAnimator;
            this.b = e93Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.a.setFloatValues(this.b.getTranslationZ(), ((View) this.b).getResources().getDimension(R.dimen.carbon_translationButton));
        }
    }

    public static class b extends AnimatorListenerAdapter {
        public final /* synthetic */ ValueAnimator a;
        public final /* synthetic */ e93 b;

        public b(ValueAnimator valueAnimator, e93 e93Var) {
            this.a = valueAnimator;
            this.b = e93Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.a.setFloatValues(this.b.getTranslationZ(), 0.0f);
        }
    }

    public static class c extends AnimatorListenerAdapter {
        public final /* synthetic */ ValueAnimator a;
        public final /* synthetic */ e93 b;

        public c(ValueAnimator valueAnimator, e93 e93Var) {
            this.a = valueAnimator;
            this.b = e93Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.a.setFloatValues(this.b.getElevation(), 0.0f);
        }
    }

    public static class d extends AnimatorListenerAdapter {
        public final /* synthetic */ ValueAnimator a;
        public final /* synthetic */ e93 b;

        public d(ValueAnimator valueAnimator, e93 e93Var) {
            this.a = valueAnimator;
            this.b = e93Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.a.setFloatValues(this.b.getTranslationZ(), -this.b.getElevation());
        }
    }

    public interface e {
        Animator getAnimator();
    }

    public enum f {
        /* JADX INFO: Fake field, exist only in values array */
        None(x6.b, c7.b),
        /* JADX INFO: Fake field, exist only in values array */
        Fade(y6.a, z6.a),
        /* JADX INFO: Fake field, exist only in values array */
        Pop(b7.a, w6.b),
        /* JADX INFO: Fake field, exist only in values array */
        Fly(v6.a, t6.a),
        /* JADX INFO: Fake field, exist only in values array */
        Slide(u6.b, f7.b),
        /* JADX INFO: Fake field, exist only in values array */
        BrightnessSaturationFade(a7.b, s6.a),
        /* JADX INFO: Fake field, exist only in values array */
        ProgressWidth(e7.b, d7.b);

        public e a;
        public e b;

        f(e eVar, e eVar2) {
            this.a = eVar;
            this.b = eVar2;
        }
    }

    public static ValueAnimator a() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new DecelerateInterpolator());
        vt3Var.b = new u21(vt3Var);
        vt3Var.addUpdateListener(new c6(vt3Var, 1));
        return vt3Var;
    }

    public static ValueAnimator b() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new DecelerateInterpolator());
        vt3Var.b = new z70(vt3Var);
        vt3Var.addUpdateListener(new b6(vt3Var, 1));
        return vt3Var;
    }

    public static ValueAnimator c() {
        vt3 vt3Var = new vt3();
        vt3Var.setInterpolator(new LinearOutSlowInInterpolator());
        vt3Var.b = new j2(vt3Var);
        vt3Var.addUpdateListener(new z5(vt3Var, 0));
        return vt3Var;
    }

    public static void d(se3 se3Var, e93 e93Var) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        Animator.AnimatorListener aVar = new a(valueAnimatorOfFloat, e93Var);
        int i = 0;
        valueAnimatorOfFloat.addUpdateListener(new b6(e93Var, 0));
        se3Var.a(new int[]{android.R.attr.state_pressed}, valueAnimatorOfFloat, aVar);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new FastOutSlowInInterpolator());
        Animator.AnimatorListener bVar = new b(valueAnimatorOfFloat2, e93Var);
        valueAnimatorOfFloat2.addUpdateListener(new e6(e93Var, i));
        se3Var.a(new int[]{-16842919, android.R.attr.state_enabled}, valueAnimatorOfFloat2, bVar);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(200L);
        valueAnimatorOfFloat3.setInterpolator(new FastOutSlowInInterpolator());
        Animator.AnimatorListener cVar = new c(valueAnimatorOfFloat3, e93Var);
        valueAnimatorOfFloat3.addUpdateListener(new c6(e93Var, i));
        se3Var.a(new int[]{android.R.attr.state_enabled}, valueAnimatorOfFloat3, cVar);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(200L);
        valueAnimatorOfFloat4.setInterpolator(new FastOutSlowInInterpolator());
        Animator.AnimatorListener dVar = new d(valueAnimatorOfFloat4, e93Var);
        valueAnimatorOfFloat4.addUpdateListener(new d6(e93Var, i));
        se3Var.a(new int[]{-16842910}, valueAnimatorOfFloat4, dVar);
    }
}
