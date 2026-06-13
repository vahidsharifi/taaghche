package defpackage;

import android.os.Handler;
import android.os.Looper;
import ir.taaghche.features.search.ui.SearchQuickLinksView;

/* JADX INFO: loaded from: classes3.dex */
public final class i33 implements SearchQuickLinksView.b {
    public final /* synthetic */ o33 a;

    public i33(o33 o33Var) {
        this.a = o33Var;
    }

    @Override // ir.taaghche.features.search.ui.SearchQuickLinksView.b
    public final void a(boolean z, hy hyVar) {
        kb.f(hyVar, "category");
        o33.Q2(this.a, z, hyVar);
        new Handler(Looper.getMainLooper()).postDelayed(new qz0(this.a, 8), 50L);
    }

    @Override // ir.taaghche.features.search.ui.SearchQuickLinksView.b
    public final void b() {
    }
}
