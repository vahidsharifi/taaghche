package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.BottomBar;
import carbon.widget.EditText;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cv implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cv(Object obj, int i) {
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
                b20 b20Var = (b20) this.b;
                b20Var.b = 0;
                b20Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue() * b20Var.q;
                b20Var.invalidateSelf();
                break;
            case 2:
                TextView textView = (TextView) this.b;
                int i = BottomBar.b0;
                textView.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                textView.postInvalidate();
                break;
            case 3:
                EditText editText = (EditText) this.b;
                int[] iArr = EditText.o0;
                editText.o();
                ViewCompat.postInvalidateOnAnimation(editText);
                break;
            case 4:
                p23 p23Var = (p23) this.b;
                int[] iArr2 = p23.o;
                p23Var.b();
                ViewCompat.postInvalidateOnAnimation(p23Var);
                break;
            default:
                bv3 bv3Var = (bv3) this.b;
                int[] iArr3 = bv3.o;
                bv3Var.b();
                ViewCompat.postInvalidateOnAnimation(bv3Var);
                break;
        }
    }
}
