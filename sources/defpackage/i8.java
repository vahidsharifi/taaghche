package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: loaded from: classes3.dex */
public final class i8 {
    public static ObjectAnimator a(View view, float f, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, Key.TRANSLATION_X, 0.0f, f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(animatorListener);
        return objectAnimatorOfFloat;
    }

    public static ObjectAnimator b(View view, float f, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, Key.TRANSLATION_X, f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(animatorListener);
        return objectAnimatorOfFloat;
    }
}
