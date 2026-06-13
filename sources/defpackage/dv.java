package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.BottomBar;
import carbon.widget.EditText;
import carbon.widget.PagerTabStrip;
import carbon.widget.ProgressBar;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dv implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((View) this.b).postInvalidate();
                break;
            case 1:
                ProgressBar progressBar = (ProgressBar) ((vt3) this.b).a;
                float barWidth = progressBar.getBarWidth() + progressBar.getBarPadding();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                progressBar.setBarWidth(fFloatValue);
                progressBar.setBarPadding(barWidth - fFloatValue);
                break;
            case 2:
                b20 b20Var = (b20) this.b;
                int i = b20.C;
                b20Var.invalidateSelf();
                break;
            case 3:
                TextView textView = (TextView) this.b;
                int i2 = BottomBar.b0;
                textView.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView.postInvalidate();
                break;
            case 4:
                EditText editText = (EditText) this.b;
                int[] iArr = EditText.o0;
                editText.setHintTextColor(editText.getHintTextColors());
                break;
            case 5:
                fe1 fe1Var = (fe1) this.b;
                int[] iArr2 = fe1.o;
                fe1Var.b();
                ViewCompat.postInvalidateOnAnimation(fe1Var);
                break;
            case 6:
                PagerTabStrip pagerTabStrip = (PagerTabStrip) this.b;
                int[] iArr3 = PagerTabStrip.y;
                pagerTabStrip.getClass();
                ViewCompat.postInvalidateOnAnimation(pagerTabStrip);
                break;
            default:
                r53 r53Var = (r53) this.b;
                float f = r53.k0;
                r53Var.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r53Var.P = fFloatValue2;
                float f2 = r53Var.Q;
                int width = (int) ((((fFloatValue2 - f2) / (r53Var.R - f2)) * ((r53Var.getWidth() - r53Var.getPaddingLeft()) - r53Var.getPaddingRight())) + r53Var.getPaddingLeft());
                int height = r53Var.getHeight() / 2;
                int radius = r53Var.d.getRadius();
                r53Var.d.setBounds(width - radius, height - radius, width + radius, height + radius);
                r53Var.postInvalidate();
                break;
        }
    }
}
