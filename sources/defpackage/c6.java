package defpackage;

import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;
import carbon.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c6(Object obj, int i) {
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
                ((vt3) this.b).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                ut3 ut3Var = (ut3) this.b;
                int[] iArr = ut3.H;
                ut3Var.j();
                ViewCompat.postInvalidateOnAnimation(ut3Var);
                break;
            default:
                RecyclerView.a((RecyclerView) this.b);
                break;
        }
    }
}
