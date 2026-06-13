package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import carbon.widget.BottomBar;
import carbon.widget.EditText;
import carbon.widget.ImageView;
import defpackage.bv3;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ev implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ev(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((TextView) this.b).postInvalidate();
                break;
            case 1:
                b20 b20Var = (b20) this.b;
                b20Var.b = 1;
                b20Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue() * b20Var.q;
                b20Var.invalidateSelf();
                break;
            case 2:
                ImageView imageView = (ImageView) this.b;
                int i = BottomBar.b0;
                imageView.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                imageView.postInvalidate();
                break;
            case 3:
                EditText editText = (EditText) this.b;
                int[] iArr = EditText.o0;
                editText.m();
                ViewCompat.postInvalidateOnAnimation(editText);
                break;
            case 4:
                fe1 fe1Var = (fe1) this.b;
                int[] iArr2 = fe1.o;
                fe1Var.c();
                ViewCompat.postInvalidateOnAnimation(fe1Var);
                break;
            case 5:
                r53 r53Var = (r53) this.b;
                float f = r53.k0;
                r53Var.getClass();
                r53Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r53Var.postInvalidate();
                break;
            default:
                bv3.a aVar = (bv3.a) this.b;
                aVar.a.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.a.postInvalidate();
                break;
        }
    }
}
