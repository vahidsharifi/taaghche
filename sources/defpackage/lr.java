package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class lr implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ View a;

    public lr(View view) {
        this.a = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.a.setScaleX(fFloatValue);
        this.a.setScaleY(fFloatValue);
    }
}
