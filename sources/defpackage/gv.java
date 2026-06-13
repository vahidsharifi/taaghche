package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.EditText;
import carbon.widget.PagerTabStrip;
import carbon.widget.ProgressBar;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gv implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gv(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((View) ((nl3) this.b)).postInvalidate();
                break;
            case 1:
                ProgressBar progressBar = (ProgressBar) ((vt3) this.b).a;
                float barWidth = progressBar.getBarWidth() + progressBar.getBarPadding();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                progressBar.setBarWidth(fFloatValue);
                progressBar.setBarPadding(barWidth - fFloatValue);
                break;
            case 2:
                EditText editText = (EditText) this.b;
                int[] iArr = EditText.o0;
                editText.m();
                ViewCompat.postInvalidateOnAnimation(editText);
                break;
            case 3:
                fe1 fe1Var = (fe1) this.b;
                int[] iArr2 = fe1.o;
                fe1Var.b();
                ViewCompat.postInvalidateOnAnimation(fe1Var);
                break;
            case 4:
                PagerTabStrip.a aVar = (PagerTabStrip.a) this.b;
                aVar.a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.a.postInvalidate();
                break;
            case 5:
                TextView.e((TextView) this.b);
                break;
            default:
                ti3 ti3Var = (ti3) this.b;
                ti3Var.q.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ti3Var.s.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
