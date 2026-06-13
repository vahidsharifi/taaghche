package ir.mservices.mybook.fragments;

import android.view.animation.Animation;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Animation.AnimationListener {
    public final /* synthetic */ SendCommentNewFragment a;

    public g(SendCommentNewFragment sendCommentNewFragment) {
        this.a = sendCommentNewFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        SendCommentNewFragment sendCommentNewFragment = this.a;
        sendCommentNewFragment.sendButton.setText(sendCommentNewFragment.getString(R.string.continue_str));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.a.ratingBarL2.animate().alpha(1.0f).setDuration(100L);
        this.a.moreReviewL2.animate().alpha(1.0f).setDuration(100L);
        this.a.seeksLayoutL2.animate().alpha(1.0f).setDuration(100L);
        this.a.recommendationL2.animate().alpha(1.0f).setDuration(100L);
        this.a.recommendationAnswersL2.animate().alpha(1.0f).setDuration(100L);
    }
}
