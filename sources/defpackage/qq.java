package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes2.dex */
public final class qq extends AnimatorListenerAdapter {
    public final /* synthetic */ BottomAppBar a;

    public qq(BottomAppBar bottomAppBar) {
        this.a = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.s.onAnimationStart(animator);
        FloatingActionButton floatingActionButtonI = this.a.i();
        if (floatingActionButtonI != null) {
            floatingActionButtonI.setTranslationX(this.a.getFabTranslationX());
        }
    }
}
