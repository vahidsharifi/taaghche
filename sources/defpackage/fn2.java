package defpackage;

import android.view.animation.TranslateAnimation;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class fn2 implements Runnable {
    public final /* synthetic */ QuoteCommentsListFragment a;

    public fn2(QuoteCommentsListFragment quoteCommentsListFragment) {
        this.a = quoteCommentsListFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (int) this.a.getResources().getDimension(R.dimen.action_bar_height), 0.0f);
        translateAnimation.setDuration(200L);
        this.a.replyView.setVisibility(0);
        this.a.replyView.startAnimation(translateAnimation);
    }
}
