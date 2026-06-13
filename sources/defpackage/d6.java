package defpackage;

import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;
import carbon.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((e93) this.b).setTranslationZ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ut3 ut3Var = (ut3) this.b;
                int[] iArr = ut3.H;
                ut3Var.h();
                ViewCompat.postInvalidateOnAnimation(ut3Var);
                break;
            case 2:
                RecyclerView.c((RecyclerView) this.b);
                break;
            case 3:
                wn wnVar = (wn) this.b;
                kb.f(wnVar, "this$0");
                Object animatedValue = valueAnimator.getAnimatedValue();
                kb.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                qk3.j(wnVar.a, ((Integer) animatedValue).intValue());
                break;
            default:
                ((w00) this.b).S.checkInTimer.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
