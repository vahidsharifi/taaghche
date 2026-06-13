package defpackage;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.core.content.ContextCompat;
import carbon.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.driving.PlayerDrivingModeFragment$rightSwipeAnimation$1", f = "PlayerDrivingModeFragment.kt", l = {}, m = "invokeSuspend")
public final class ai2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ xh2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai2(xh2 xh2Var, x90<? super ai2> x90Var) {
        super(1, x90Var);
        this.a = xh2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new ai2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        ai2 ai2Var = (ai2) create(x90Var);
        jq3 jq3Var = jq3.a;
        ai2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        Animation animationLoadAnimation;
        jk2.r(obj);
        if (this.a.isAdded()) {
            lp1 lp1Var = this.a.A;
            kb.c(lp1Var);
            FrameLayout frameLayout = lp1Var.f;
            AudioPlayerActivity audioPlayerActivity = this.a.i;
            kb.c(audioPlayerActivity);
            frameLayout.setBackground(ContextCompat.getDrawable(audioPlayerActivity, R.drawable.bg_driving_control_swipe));
            lp1 lp1Var2 = this.a.A;
            kb.c(lp1Var2);
            View[] viewArr = {lp1Var2.f};
            View view = viewArr[0];
            Context context = view != null ? view.getContext() : null;
            if (context != null && (animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in_fast)) != null) {
                animationLoadAnimation.setFillAfter(true);
                for (View view2 : viewArr) {
                    if (view2 != null) {
                        view2.startAnimation(animationLoadAnimation);
                    }
                }
            }
            lp1 lp1Var3 = this.a.A;
            kb.c(lp1Var3);
            lp1Var3.f.animate().alpha(0.2f).setDuration(50L);
        }
        return jq3.a;
    }
}
