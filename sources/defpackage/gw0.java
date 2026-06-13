package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import carbon.widget.RecyclerView;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ gw0(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                iw0 iw0Var = (iw0) this.b;
                iw0Var.U.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue() * 180.0f);
                iw0Var.U.postInvalidate();
                break;
            case 1:
                RecyclerView.c((RecyclerView) this.b);
                break;
            default:
                TextView.d((TextView) this.b);
                break;
        }
    }
}
