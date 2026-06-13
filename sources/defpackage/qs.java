package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.Button;
import carbon.widget.EditText;
import carbon.widget.ImageView;
import carbon.widget.PagerTabStrip;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qs implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qs(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                Button button = (Button) this.b;
                int[] iArr = Button.S;
                button.m();
                ViewCompat.postInvalidateOnAnimation(button);
                break;
            case 1:
                EditText editText = (EditText) this.b;
                int[] iArr2 = EditText.o0;
                editText.setHintTextColor(editText.getHintTextColors());
                break;
            case 2:
                ImageView.c((ImageView) this.b);
                break;
            case 3:
                PagerTabStrip.a aVar = (PagerTabStrip.a) this.b;
                aVar.a.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.a.postInvalidate();
                break;
            case 4:
                TextView.d((TextView) this.b);
                break;
            case 5:
                View view = (View) this.b;
                kb.f(view, "$view");
                Object animatedValue = valueAnimator.getAnimatedValue();
                kb.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                view.setAlpha(((Float) animatedValue).floatValue());
                break;
            default:
                ti3 ti3Var = (ti3) this.b;
                ti3Var.q.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ti3Var.s.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
