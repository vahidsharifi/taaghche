package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.motion.widget.Key;
import carbon.widget.TextView;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;
import ir.mservices.mybook.dialogfragments.ChangeUsernameDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y2 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                AddEmailDialogFragment addEmailDialogFragment = (AddEmailDialogFragment) this.b;
                int i = AddEmailDialogFragment.s;
                addEmailDialogFragment.getClass();
                if (motionEvent.getAction() == 1) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(addEmailDialogFragment.btnYes, Key.SCALE_X, 0.0f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(addEmailDialogFragment.btnYes, Key.SCALE_Y, 0.0f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(addEmailDialogFragment.btnNo, Key.SCALE_X, 0.0f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(addEmailDialogFragment.btnNo, Key.SCALE_Y, 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat2.setDuration(300L);
                    objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat3.setDuration(300L);
                    objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
                    objectAnimatorOfFloat4.setDuration(300L);
                    objectAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(addEmailDialogFragment.removeLayout, Key.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat5.setDuration(200L);
                    objectAnimatorOfFloat5.addListener(new m3(addEmailDialogFragment));
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(addEmailDialogFragment.dialogLayout, Key.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat6.setDuration(200L);
                    objectAnimatorOfFloat6.addListener(new n3(addEmailDialogFragment));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat6).after(objectAnimatorOfFloat5);
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    animatorSet.start();
                }
                break;
            case 1:
                ChangeUsernameDialogFragment changeUsernameDialogFragment = (ChangeUsernameDialogFragment) this.b;
                int i2 = ChangeUsernameDialogFragment.n;
                changeUsernameDialogFragment.getClass();
                if (motionEvent.getAction() == 1) {
                    changeUsernameDialogFragment.C2();
                }
                break;
            default:
                TextView textView = (TextView) this.b;
                int i3 = p63.c;
                kb.f(textView, "$this_with");
                int action = motionEvent.getAction();
                if (action == 0) {
                    textView.setTypeface(b21.a(textView.getContext(), "NazanintarB"));
                } else if (action == 1 || action == 3) {
                    textView.setTypeface(b21.a(textView.getContext(), "Nazanintar"));
                }
                break;
        }
        return true;
    }
}
