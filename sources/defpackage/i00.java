package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.checkInBox.CheckInBoxHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class i00 extends AnimatorListenerAdapter {
    public final /* synthetic */ CheckInBoxHolder a;

    public i00(CheckInBoxHolder checkInBoxHolder) {
        this.a = checkInBoxHolder;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        this.a.c.setVisibility(0);
        CheckInBoxHolder checkInBoxHolder = this.a;
        checkInBoxHolder.f.b(checkInBoxHolder.e);
    }
}
