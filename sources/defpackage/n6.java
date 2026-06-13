package defpackage;

import android.animation.ValueAnimator;
import carbon.widget.Button;
import carbon.widget.ImageView;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n6(Object obj, int i) {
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
                Button button = (Button) this.b;
                int[] iArr = Button.S;
                button.setHintTextColor(button.getHintTextColors());
                break;
            case 2:
                iw0 iw0Var = (iw0) this.b;
                iw0Var.U.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue() * 180.0f);
                iw0Var.U.postInvalidate();
                break;
            case 3:
                ImageView.a((ImageView) this.b);
                break;
            case 4:
                no2 no2Var = (no2) this.b;
                float f = no2.n0;
                no2Var.getClass();
                no2Var.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no2Var.postInvalidate();
                break;
            default:
                TextView.e((TextView) this.b);
                break;
        }
    }
}
