package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import ir.mservices.mybook.R;
import ir.taaghche.features.search.databinding.FragmentSearchBinding;
import ir.taaghche.features.search.ui.SearchQuickLinksView;

/* JADX INFO: loaded from: classes3.dex */
public final class r33 implements SearchQuickLinksView.b {
    public final /* synthetic */ o33 a;

    public r33(o33 o33Var) {
        this.a = o33Var;
    }

    @Override // ir.taaghche.features.search.ui.SearchQuickLinksView.b
    public final void a(boolean z, hy hyVar) {
        ViewFlipper viewFlipper;
        kb.f(hyVar, "category");
        o33.Q2(this.a, z, hyVar);
        o33 o33Var = this.a;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(o33Var.h, R.anim.slide_in_from_left);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(o33Var.h, R.anim.slide_out_to_right);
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
        if (fragmentSearchBinding3 == null || (viewFlipper = fragmentSearchBinding3.flipper) == null) {
            return;
        }
        viewFlipper.showPrevious();
    }

    @Override // ir.taaghche.features.search.ui.SearchQuickLinksView.b
    public final void b() {
    }
}
