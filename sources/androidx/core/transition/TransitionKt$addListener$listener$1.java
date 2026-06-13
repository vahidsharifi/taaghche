package androidx.core.transition;

import android.transition.Transition;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    public final /* synthetic */ y31<Transition, jq3> $onCancel;
    public final /* synthetic */ y31<Transition, jq3> $onEnd;
    public final /* synthetic */ y31<Transition, jq3> $onPause;
    public final /* synthetic */ y31<Transition, jq3> $onResume;
    public final /* synthetic */ y31<Transition, jq3> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionKt$addListener$listener$1(y31<? super Transition, jq3> y31Var, y31<? super Transition, jq3> y31Var2, y31<? super Transition, jq3> y31Var3, y31<? super Transition, jq3> y31Var4, y31<? super Transition, jq3> y31Var5) {
        this.$onEnd = y31Var;
        this.$onResume = y31Var2;
        this.$onPause = y31Var3;
        this.$onCancel = y31Var4;
        this.$onStart = y31Var5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
        kb.f(transition, "transition");
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        kb.f(transition, "transition");
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
        kb.f(transition, "transition");
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
        kb.f(transition, "transition");
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        kb.f(transition, "transition");
        this.$onStart.invoke(transition);
    }
}
