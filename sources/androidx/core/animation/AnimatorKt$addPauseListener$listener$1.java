package androidx.core.animation;

import android.animation.Animator;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class AnimatorKt$addPauseListener$listener$1 implements Animator.AnimatorPauseListener {
    public final /* synthetic */ y31<Animator, jq3> $onPause;
    public final /* synthetic */ y31<Animator, jq3> $onResume;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addPauseListener$listener$1(y31<? super Animator, jq3> y31Var, y31<? super Animator, jq3> y31Var2) {
        this.$onPause = y31Var;
        this.$onResume = y31Var2;
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        kb.f(animator, "animator");
        this.$onPause.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        kb.f(animator, "animator");
        this.$onResume.invoke(animator);
    }
}
