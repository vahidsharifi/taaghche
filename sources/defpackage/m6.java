package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.PagerTabStrip;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                View view = ((vt3) this.b).a;
                view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                view.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                view.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                PagerTabStrip pagerTabStrip = (PagerTabStrip) this.b;
                int[] iArr = PagerTabStrip.y;
                pagerTabStrip.c();
                ViewCompat.postInvalidateOnAnimation(pagerTabStrip);
                break;
            case 2:
                p23 p23Var = (p23) this.b;
                int[] iArr2 = p23.o;
                p23Var.c();
                ViewCompat.postInvalidateOnAnimation(p23Var);
                break;
            default:
                bv3 bv3Var = (bv3) this.b;
                int[] iArr3 = bv3.o;
                bv3Var.c();
                ViewCompat.postInvalidateOnAnimation(bv3Var);
                break;
        }
    }
}
