package defpackage;

import android.animation.ValueAnimator;
import ir.mservices.presentation.components.expandableLayout.ExpandableLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class wv0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ExpandableLayout a;

    public wv0(ExpandableLayout expandableLayout) {
        this.a = expandableLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.setExpansion(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
