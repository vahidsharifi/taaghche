package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class i3 extends AnimatorListenerAdapter {
    public final /* synthetic */ AddEmailDialogFragment a;

    public i3(AddEmailDialogFragment addEmailDialogFragment) {
        this.a = addEmailDialogFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AddEmailDialogFragment.D2(this.a);
        this.a.edtOtpInputLayout.requestFocus();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.otpLayout.setVisibility(0);
    }
}
