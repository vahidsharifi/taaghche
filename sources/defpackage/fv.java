package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import carbon.widget.BottomBar;
import carbon.widget.EditText;
import carbon.widget.ImageView;
import carbon.widget.PagerTabStrip;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fv implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv(Object obj, int i) {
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
                b20 b20Var = (b20) this.b;
                int i = b20.C;
                b20Var.invalidateSelf();
                break;
            case 2:
                ImageView imageView = (ImageView) this.b;
                int i2 = BottomBar.b0;
                imageView.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                imageView.postInvalidate();
                break;
            case 3:
                EditText editText = (EditText) this.b;
                int[] iArr = EditText.o0;
                editText.o();
                ViewCompat.postInvalidateOnAnimation(editText);
                break;
            case 4:
                fe1 fe1Var = (fe1) this.b;
                int[] iArr2 = fe1.o;
                fe1Var.c();
                ViewCompat.postInvalidateOnAnimation(fe1Var);
                break;
            case 5:
                PagerTabStrip pagerTabStrip = (PagerTabStrip) this.b;
                int[] iArr3 = PagerTabStrip.y;
                pagerTabStrip.c();
                ViewCompat.postInvalidateOnAnimation(pagerTabStrip);
                break;
            default:
                r53 r53Var = (r53) this.b;
                float f = r53.k0;
                r53Var.getClass();
                r53Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r53Var.postInvalidate();
                break;
        }
    }
}
