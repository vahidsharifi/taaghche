package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.PagerTabStrip;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fe2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ fe2(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                PagerTabStrip pagerTabStrip = (PagerTabStrip) this.b;
                int[] iArr = PagerTabStrip.y;
                pagerTabStrip.getClass();
                ViewCompat.postInvalidateOnAnimation(pagerTabStrip);
                break;
            case 1:
                p23 p23Var = (p23) this.b;
                int[] iArr2 = p23.o;
                p23Var.b();
                ViewCompat.postInvalidateOnAnimation(p23Var);
                break;
            default:
                bv3 bv3Var = (bv3) this.b;
                int[] iArr3 = bv3.o;
                bv3Var.b();
                ViewCompat.postInvalidateOnAnimation(bv3Var);
                break;
        }
    }
}
