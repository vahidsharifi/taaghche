package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class a4 extends AnimatorListenerAdapter {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public a4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.btnYes.b(true);
        this.a.btnNo.b(true);
        this.a.dialogLayout.setVisibility(0);
    }
}
