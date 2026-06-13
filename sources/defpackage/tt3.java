package defpackage;

import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;
import carbon.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tt3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tt3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ut3 ut3Var = (ut3) this.b;
                int[] iArr = ut3.H;
                ut3Var.j();
                ViewCompat.postInvalidateOnAnimation(ut3Var);
                break;
            case 1:
                RecyclerView.a((RecyclerView) this.b);
                break;
            case 2:
                yu3 yu3Var = (yu3) this.b;
                int[] iArr2 = yu3.p;
                yu3Var.c();
                ViewCompat.postInvalidateOnAnimation(yu3Var);
                break;
            default:
                ((w00) this.b).S.checkInBoxHolder.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
