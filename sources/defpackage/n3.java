package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class n3 extends AnimatorListenerAdapter {
    public final /* synthetic */ AddEmailDialogFragment a;

    public n3(AddEmailDialogFragment addEmailDialogFragment) {
        this.a = addEmailDialogFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.btnYes.b(true);
        this.a.btnNo.b(true);
        this.a.dialogLayout.setVisibility(0);
    }
}
