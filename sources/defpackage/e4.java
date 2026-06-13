package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.motion.widget.Key;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class e4 implements View.OnTouchListener {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public e4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            AddPhoneDialogFragment addPhoneDialogFragment = this.a;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(addPhoneDialogFragment.btnYes, Key.SCALE_X, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(addPhoneDialogFragment.btnYes, Key.SCALE_Y, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(addPhoneDialogFragment.btnNo, Key.SCALE_X, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(addPhoneDialogFragment.btnNo, Key.SCALE_Y, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(addPhoneDialogFragment.removeLayout, Key.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat5.setDuration(200L);
            objectAnimatorOfFloat5.addListener(new j4(addPhoneDialogFragment));
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(addPhoneDialogFragment.dialogLayout, Key.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat6.setDuration(200L);
            objectAnimatorOfFloat6.addListener(new a4(addPhoneDialogFragment));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat6).after(objectAnimatorOfFloat5);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.start();
        }
        return true;
    }
}
