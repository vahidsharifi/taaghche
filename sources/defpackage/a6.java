package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.Button;
import carbon.widget.ImageView;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a6(Object obj, int i) {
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
                button.m();
                ViewCompat.postInvalidateOnAnimation(button);
                break;
            case 2:
                ImageView.a((ImageView) this.b);
                break;
            case 3:
                no2 no2Var = (no2) this.b;
                float f = no2.n0;
                no2Var.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no2Var.P = fFloatValue;
                float f2 = no2Var.R;
                int width = (int) ((((fFloatValue - f2) / (no2Var.S - f2)) * ((no2Var.getWidth() - no2Var.getPaddingLeft()) - no2Var.getPaddingRight())) + no2Var.getPaddingLeft());
                int height = no2Var.getHeight() / 2;
                int radius = no2Var.d.getRadius();
                no2Var.d.setBounds(width - radius, height - radius, width + radius, height + radius);
                no2Var.postInvalidate();
                break;
            case 4:
                TextView.d((TextView) this.b);
                break;
            default:
                ((w00) this.b).S.myLocation.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
