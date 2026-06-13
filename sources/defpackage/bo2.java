package defpackage;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import ir.mservices.mybook.viewholder.QuoteViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class bo2 implements Animation.AnimationListener {
    public final /* synthetic */ QuoteViewHolder a;

    public bo2(QuoteViewHolder quoteViewHolder) {
        this.a = quoteViewHolder;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.3f, 1.0f, 1.3f, 1.0f, this.a.likeImage.getWidth() / 2, this.a.likeImage.getHeight() / 2);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(150L);
        this.a.likeImage.startAnimation(scaleAnimation);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
