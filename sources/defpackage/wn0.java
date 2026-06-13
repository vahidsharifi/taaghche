package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class wn0 extends AnimatorListenerAdapter {
    public final /* synthetic */ yn0 a;

    public wn0(yn0 yn0Var) {
        this.a = yn0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback>] */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        yn0 yn0Var = this.a;
        ?? r0 = yn0Var.f;
        if (r0 == 0 || yn0Var.g) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((Animatable2Compat.AnimationCallback) it.next()).onAnimationStart(yn0Var);
        }
    }
}
