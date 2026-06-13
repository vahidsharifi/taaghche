package defpackage;

import android.animation.Animator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import carbon.widget.LinearLayout;
import com.google.android.exoplayer2.offline.DownloadHelper;
import ir.mservices.mybook.R;
import ir.mservices.presentation.SwitchButton;
import ir.taaghche.features.search.databinding.FragmentSearchBinding;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qz0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qz0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewFlipper viewFlipper;
        switch (this.a) {
            case 0:
                LinearLayout linearLayout = (LinearLayout) this.b;
                if (linearLayout.getVisibility() == 0 && linearLayout.s == null) {
                    linearLayout.setVisibility(0);
                } else {
                    Animator animator = linearLayout.s;
                    if (animator != null) {
                        animator.cancel();
                    }
                    Animator animator2 = linearLayout.q;
                    if (animator2 != null) {
                        linearLayout.s = animator2;
                        animator2.addListener(new ft1(linearLayout));
                        linearLayout.s.start();
                    }
                    linearLayout.setVisibility(0);
                }
                break;
            case 1:
                ((DownloadHelper) this.b).lambda$onMediaPrepared$4();
                break;
            case 2:
                qw0 qw0Var = (qw0) this.b;
                qw0Var.P2(qw0Var.s);
                qw0Var.s = null;
                break;
            case 3:
                sq0 sq0Var = (sq0) this.b;
                kb.f(sq0Var, "this$0");
                sq0Var.notifyDataSetChanged();
                break;
            case 4:
                je.a((je) this.b);
                break;
            case 5:
                oa3 oa3Var = (oa3) this.b;
                int i = oa3.m;
                kb.f(oa3Var, "this$0");
                oa3Var.y2();
                break;
            case 6:
                SwitchButton.a((SwitchButton) this.b);
                break;
            case 7:
                vf0 vf0Var = (vf0) ((lm3) this.b).e;
                fc2 fc2Var = (fc2) vf0Var.a;
                lm3 lm3Var = (lm3) vf0Var.b;
                kb.f(fc2Var, "this$0");
                kb.f(lm3Var, "$bounce");
                fc2Var.b().removeView(lm3Var);
                break;
            case 8:
                o33 o33Var = (o33) this.b;
                kb.f(o33Var, "this$0");
                int i2 = o33.B;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(o33Var.h, R.anim.slide_in_from_right);
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(o33Var.h, R.anim.slide_out_to_left);
                FragmentSearchBinding fragmentSearchBinding = o33Var.r;
                ViewFlipper viewFlipper2 = fragmentSearchBinding != null ? fragmentSearchBinding.flipper : null;
                if (viewFlipper2 != null) {
                    viewFlipper2.setInAnimation(animationLoadAnimation);
                }
                FragmentSearchBinding fragmentSearchBinding2 = o33Var.r;
                ViewFlipper viewFlipper3 = fragmentSearchBinding2 != null ? fragmentSearchBinding2.flipper : null;
                if (viewFlipper3 != null) {
                    viewFlipper3.setOutAnimation(animationLoadAnimation2);
                }
                FragmentSearchBinding fragmentSearchBinding3 = o33Var.r;
                if (fragmentSearchBinding3 != null && (viewFlipper = fragmentSearchBinding3.flipper) != null) {
                    viewFlipper.showNext();
                    break;
                }
                break;
            default:
                hl.this.y.a0();
                break;
        }
    }
}
