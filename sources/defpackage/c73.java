package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.Animation;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class c73 implements Animation.AnimationListener {
    public final /* synthetic */ SendCommentNewFragment a;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: c73$a$a, reason: collision with other inner class name */
        public class C0057a extends AnimatorListenerAdapter {
            public C0057a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                c73.this.a.rootLayout2.setVisibility(8);
            }
        }

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c73.this.a.rootLayout2.animate().alpha(0.0f).setDuration(100L).setListener(new C0057a());
        }
    }

    public c73(SendCommentNewFragment sendCommentNewFragment) {
        this.a = sendCommentNewFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        SendCommentNewFragment sendCommentNewFragment = this.a;
        sendCommentNewFragment.sendButton.setText(sendCommentNewFragment.getString(R.string.add_comment));
        this.a.layout3.animate().alpha(1.0f).setDuration(100L).setListener(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.a.ratingBarL2.animate().alpha(0.0f).setDuration(100L);
        this.a.moreReviewL2.animate().alpha(0.0f).setDuration(100L);
        this.a.seeksLayoutL2.animate().alpha(0.0f).setDuration(100L);
        this.a.recommendationL2.animate().alpha(0.0f).setDuration(100L);
        this.a.recommendationAnswersL2.animate().alpha(0.0f).setDuration(100L);
    }
}
