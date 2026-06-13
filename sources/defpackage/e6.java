package defpackage;

import android.animation.ValueAnimator;
import carbon.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e6(Object obj, int i) {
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
                RecyclerView.c((RecyclerView) this.b);
                break;
            default:
                sj sjVar = (sj) this.b;
                int i = sj.z;
                kb.f(sjVar, "this$0");
                Object animatedValue = valueAnimator.getAnimatedValue();
                kb.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                sjVar.U2().recycler.setAlpha(fFloatValue);
                sjVar.U2().txtTotalCount.setAlpha(fFloatValue);
                break;
        }
    }
}
