package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class h4 extends AnimatorListenerAdapter {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public h4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.addPhoneLayout.setVisibility(8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
    }
}
