package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import defpackage.qr;

/* JADX INFO: loaded from: classes2.dex */
public final class pr extends AnimatorListenerAdapter {
    public final /* synthetic */ qr.a a;
    public final /* synthetic */ float b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qr e;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            qr.a aVar = pr.this.a;
            if (aVar != null) {
                gl glVar = (gl) aVar;
                hl.this.r.setVisibility(0);
                hl.this.q.setVisibility(8);
                hl.this.o = true;
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            pr.this.c.setScaleX(fFloatValue);
            pr.this.c.setScaleY(fFloatValue);
        }
    }

    public pr(qr qrVar, qr.a aVar, float f, View view, int i) {
        this.e = qrVar;
        this.a = aVar;
        this.b = f;
        this.c = view;
        this.d = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.e.a, this.b);
        valueAnimatorOfFloat.addListener(new a());
        valueAnimatorOfFloat.addUpdateListener(new b());
        valueAnimatorOfFloat.setDuration(this.d);
        valueAnimatorOfFloat.start();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        qr.a aVar = this.a;
        if (aVar != null) {
            gl glVar = (gl) aVar;
            hl.this.n = true;
            new Handler().postDelayed(new qz0(glVar, 9), 100L);
        }
    }
}
