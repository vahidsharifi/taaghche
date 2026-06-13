package androidx.core.animation;

import android.animation.Animator;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    public final /* synthetic */ y31<Animator, jq3> $onCancel;
    public final /* synthetic */ y31<Animator, jq3> $onEnd;
    public final /* synthetic */ y31<Animator, jq3> $onRepeat;
    public final /* synthetic */ y31<Animator, jq3> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addListener$listener$1(y31<? super Animator, jq3> y31Var, y31<? super Animator, jq3> y31Var2, y31<? super Animator, jq3> y31Var3, y31<? super Animator, jq3> y31Var4) {
        this.$onRepeat = y31Var;
        this.$onEnd = y31Var2;
        this.$onCancel = y31Var3;
        this.$onStart = y31Var4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        kb.f(animator, "animator");
        this.$onCancel.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kb.f(animator, "animator");
        this.$onEnd.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        kb.f(animator, "animator");
        this.$onRepeat.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kb.f(animator, "animator");
        this.$onStart.invoke(animator);
    }
}
