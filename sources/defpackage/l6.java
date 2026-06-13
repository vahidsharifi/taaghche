package defpackage;

import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((vt3) this.b).a.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ut3 ut3Var = (ut3) this.b;
                int[] iArr = ut3.H;
                ut3Var.h();
                ViewCompat.postInvalidateOnAnimation(ut3Var);
                break;
            case 2:
                yu3 yu3Var = (yu3) this.b;
                int[] iArr2 = yu3.p;
                yu3Var.b();
                ViewCompat.postInvalidateOnAnimation(yu3Var);
                break;
            default:
                ((w00) this.b).S.myLocation.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
