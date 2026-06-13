package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.presentation.actionbar.CheckInActionbar;

/* JADX INFO: loaded from: classes2.dex */
public final class h00 extends AnimatorListenerAdapter {
    public final /* synthetic */ CheckInActionbar a;

    public h00(CheckInActionbar checkInActionbar) {
        this.a = checkInActionbar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        this.a.a0.setVisibility(0);
    }
}
