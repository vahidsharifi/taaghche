package defpackage;

import android.animation.ValueAnimator;
import carbon.widget.Button;
import carbon.widget.ImageView;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ps implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ps(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                Button button = (Button) this.b;
                int[] iArr = Button.S;
                button.setHintTextColor(button.getHintTextColors());
                break;
            case 1:
                ImageView.c((ImageView) this.b);
                break;
            case 2:
                no2 no2Var = (no2) this.b;
                float f = no2.n0;
                no2Var.getClass();
                no2Var.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no2Var.postInvalidate();
                break;
            case 3:
                TextView.e((TextView) this.b);
                break;
            default:
                ((w00) this.b).S.checkInBoxHolder.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
