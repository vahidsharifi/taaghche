package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.Button;
import carbon.widget.ImageView;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z5(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                View view = ((vt3) this.b).a;
                view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                view.setTranslationY((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * Math.min(view.getHeight() / 2, view.getResources().getDimension(R.dimen.carbon_1dip) * 50.0f));
                break;
            case 1:
                Button button = (Button) this.b;
                int[] iArr = Button.S;
                button.k();
                ViewCompat.postInvalidateOnAnimation(button);
                break;
            case 2:
                ImageView.a((ImageView) this.b);
                break;
            case 3:
                no2 no2Var = (no2) this.b;
                float f = no2.n0;
                no2Var.getClass();
                no2Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no2Var.postInvalidate();
                break;
            case 4:
                TextView textView = (TextView) this.b;
                textView.setHintTextColor(textView.getHintTextColors());
                break;
            default:
                ((w00) this.b).S.checkInTimer.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
