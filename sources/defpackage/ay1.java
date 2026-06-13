package defpackage;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import defpackage.hc;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ay1 implements hc.a, SwipeRefreshLayout.OnRefreshListener {
    public final /* synthetic */ Object a;

    public /* synthetic */ ay1(Object obj) {
        this.a = obj;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        sj sjVar = (sj) this.a;
        int i = sj.z;
        kb.f(sjVar, "this$0");
        sjVar.U2().swipeRefresh.setRefreshing(false);
        sjVar.b3();
    }
}
