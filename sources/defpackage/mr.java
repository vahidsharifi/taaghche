package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import defpackage.hl;
import defpackage.nr;

/* JADX INFO: loaded from: classes2.dex */
public final class mr extends AnimatorListenerAdapter {
    public final /* synthetic */ nr.a a;
    public final /* synthetic */ float b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ nr e;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            nr.a aVar = mr.this.a;
            if (aVar != null) {
                hl.c cVar = (hl.c) aVar;
                f8 f8Var = hl.this.y;
                if (f8Var != null) {
                    f8Var.J0();
                }
                new Handler().postDelayed(new py1(cVar, 6), 100L);
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            mr.this.c.setScaleX(fFloatValue);
            mr.this.c.setScaleY(fFloatValue);
        }
    }

    public mr(nr nrVar, nr.a aVar, float f, View view, int i) {
        this.e = nrVar;
        this.a = aVar;
        this.b = f;
        this.c = view;
        this.d = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f / this.e.a, 1.0f / this.b);
        valueAnimatorOfFloat.addListener(new a());
        valueAnimatorOfFloat.addUpdateListener(new b());
        valueAnimatorOfFloat.setDuration(this.d);
        valueAnimatorOfFloat.start();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        nr.a aVar = this.a;
        if (aVar != null) {
            aVar.getClass();
        }
    }
}
