package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class xn0 extends AnimatorListenerAdapter {
    public final /* synthetic */ yn0 a;

    public xn0(yn0 yn0Var) {
        this.a = yn0Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback>] */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
        yn0 yn0Var = this.a;
        ?? r0 = yn0Var.f;
        if (r0 == 0 || yn0Var.g) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((Animatable2Compat.AnimationCallback) it.next()).onAnimationEnd(yn0Var);
        }
    }
}
