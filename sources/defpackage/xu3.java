package defpackage;

import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xu3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xu3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                yu3 yu3Var = (yu3) this.b;
                int[] iArr = yu3.p;
                yu3Var.c();
                ViewCompat.postInvalidateOnAnimation(yu3Var);
                break;
            default:
                ((w00) this.b).S.myLocation.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
