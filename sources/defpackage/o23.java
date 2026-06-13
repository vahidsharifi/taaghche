package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o23 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ o23(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                p23 p23Var = (p23) this.b;
                int[] iArr = p23.o;
                p23Var.c();
                ViewCompat.postInvalidateOnAnimation(p23Var);
                break;
            default:
                bv3 bv3Var = (bv3) this.b;
                int[] iArr2 = bv3.o;
                bv3Var.c();
                ViewCompat.postInvalidateOnAnimation(bv3Var);
                break;
        }
    }
}
