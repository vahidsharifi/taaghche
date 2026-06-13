package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class f73 implements Animation.AnimationListener {
    public final /* synthetic */ SendCommentNewFragment a;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            f73.this.a.sendButton.setAlpha(1.0f);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            f73.this.a.rootLayout1.setVisibility(8);
        }
    }

    public f73(SendCommentNewFragment sendCommentNewFragment) {
        this.a = sendCommentNewFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        SendCommentNewFragment sendCommentNewFragment = this.a;
        sendCommentNewFragment.sendButton.setText(sendCommentNewFragment.getString(R.string.continue_str));
        this.a.rootLayout2.animate().alpha(1.0f).setDuration(100L).setListener(new b());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.a.titleL1.animate().alpha(0.0f).setDuration(100L);
        this.a.subtitleL1.animate().alpha(0.0f).setDuration(100L);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.a.getResources().getDimension(R.dimen.height_btn), 0.0f);
        translateAnimation.setStartOffset(300L);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new a());
        this.a.sendButton.setVisibility(0);
        this.a.sendButton.setAlpha(0.0f);
        this.a.sendButton.startAnimation(translateAnimation);
    }
}
