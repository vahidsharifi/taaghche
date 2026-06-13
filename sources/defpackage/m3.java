package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class m3 extends AnimatorListenerAdapter {
    public final /* synthetic */ AddEmailDialogFragment a;

    public m3(AddEmailDialogFragment addEmailDialogFragment) {
        this.a = addEmailDialogFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.removeLayout.setVisibility(8);
    }
}
