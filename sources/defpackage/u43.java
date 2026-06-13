package defpackage;

import android.view.animation.Animation;
import ir.taaghche.features.search.ui.SearchQuickLinksView;

/* JADX INFO: loaded from: classes3.dex */
public final class u43 implements Animation.AnimationListener {
    public final /* synthetic */ SearchQuickLinksView a;
    public final /* synthetic */ w31<jq3> b;

    public u43(SearchQuickLinksView searchQuickLinksView, w31<jq3> w31Var) {
        this.a = searchQuickLinksView;
        this.b = w31Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.d = null;
        w31<jq3> w31Var = this.b;
        if (w31Var != null) {
            w31Var.invoke();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
