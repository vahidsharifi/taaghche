package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import defpackage.y30;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ y30 a;

    public c(y30 y30Var) {
        this.a = y30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y30.d revealInfo = this.a.getRevealInfo();
        revealInfo.c = Float.MAX_VALUE;
        this.a.setRevealInfo(revealInfo);
    }
}
