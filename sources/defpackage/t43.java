package defpackage;

import android.view.animation.Animation;
import ir.taaghche.features.search.ui.SearchQuickLinksView;

/* JADX INFO: loaded from: classes3.dex */
public final class t43 implements Animation.AnimationListener {
    public final /* synthetic */ SearchQuickLinksView a;

    public t43(SearchQuickLinksView searchQuickLinksView) {
        this.a = searchQuickLinksView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.e = null;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
