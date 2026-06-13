package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends AnimatorListenerAdapter {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public i4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AddPhoneDialogFragment.B2(this.a);
        this.a.edtOtpInputLayout.requestFocus();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.otpLayout.setVisibility(0);
    }
}
