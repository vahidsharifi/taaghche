package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import androidx.constraintlayout.motion.widget.Key;
import com.google.firebase.installations.FirebaseInstallations;
import ir.mservices.presentation.actionbar.CheckInActionbar;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xy0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xy0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((FirebaseInstallations) this.b).lambda$getId$0();
                break;
            case 1:
                ((m62) this.b).d();
                break;
            case 2:
                ks1 ks1Var = ks1.this;
                int i = ks1.H0;
                ks1Var.u3();
                break;
            case 3:
                CheckInActionbar checkInActionbar = ((w00) this.b).S.actionBar;
                checkInActionbar.a0.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(checkInActionbar.a0, Key.SCALE_X, 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(checkInActionbar.a0, Key.SCALE_Y, 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.addListener(new h00(checkInActionbar));
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(200L);
                animatorSet.start();
                break;
            case 4:
                mq2 mq2Var = (mq2) this.b;
                int i2 = mq2.l;
                kb.f(mq2Var, "this$0");
                mq2Var.c();
                break;
            default:
                ((xq0) this.b).k.setSelection(0);
                break;
        }
    }
}
