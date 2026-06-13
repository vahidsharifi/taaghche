package defpackage;

import android.animation.ValueAnimator;
import carbon.widget.RecyclerView;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                ((e93) this.b).setTranslationZ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ((vt3) this.b).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                RecyclerView.a((RecyclerView) this.b);
                break;
            default:
                TextView textView = (TextView) this.b;
                textView.setHintTextColor(textView.getHintTextColors());
                break;
        }
    }
}
