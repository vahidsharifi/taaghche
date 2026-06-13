package defpackage;

import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;
import carbon.widget.Button;
import carbon.widget.ImageView;
import carbon.widget.TextView;
import ir.mservices.presentation.components.progress.CircularProgressBar;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rs implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rs(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                Button button = (Button) this.b;
                int[] iArr = Button.S;
                button.k();
                ViewCompat.postInvalidateOnAnimation(button);
                break;
            case 1:
                ImageView.c((ImageView) this.b);
                break;
            case 2:
                no2 no2Var = (no2) this.b;
                float f = no2.n0;
                no2Var.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no2Var.Q = fFloatValue;
                float f2 = no2Var.R;
                int width = (int) ((((fFloatValue - f2) / (no2Var.S - f2)) * ((no2Var.getWidth() - no2Var.getPaddingLeft()) - no2Var.getPaddingRight())) + no2Var.getPaddingLeft());
                int height = no2Var.getHeight() / 2;
                int radius = no2Var.d.getRadius();
                no2Var.d.setBounds(width - radius, height - radius, width + radius, height + radius);
                no2Var.postInvalidate();
                break;
            case 3:
                TextView textView = (TextView) this.b;
                textView.setHintTextColor(textView.getHintTextColors());
                break;
            case 4:
                ((w00) this.b).S.myLocation.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                CircularProgressBar.b((CircularProgressBar) this.b, valueAnimator);
                break;
        }
    }
}
