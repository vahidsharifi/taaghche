package defpackage;

import android.view.ViewGroup;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import carbon.widget.c;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import defpackage.yc2;
import io.realm.l;
import ir.mservices.presentation.components.countDown.CountdownView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g6 implements dc2, sz2, ListenerSet.Event, CountdownView.a, SwipeRefreshLayout.OnRefreshListener, l.a {
    public final /* synthetic */ Object a;

    public /* synthetic */ g6(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        vt3Var.setFloatValues(0.0f, 1.0f);
        vt3Var.setDuration(800L);
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        c cVar = (c) this.a;
        int i = c.h0;
        cVar.getClass();
        return new c.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.realm.l.a
    public final void e(l lVar) {
        l lVar2 = (l) this.a;
        int i = he0.f;
        vr2 vr2VarM0 = lVar.m0(d92.class);
        vr2VarM0.t("????/0/*");
        yc2.a aVar = new yc2.a();
        while (aVar.hasNext()) {
            ((d92) aVar.next()).setCreationDate(" ");
        }
        vr2 vr2VarM02 = lVar2.m0(d92.class);
        vr2VarM02.t("????/?/?");
        vr2VarM02.y();
        vr2VarM02.t("????/?/??");
        vr2VarM02.y();
        vr2VarM02.t("????/??/?");
        yc2.a aVar2 = new yc2.a();
        while (aVar2.hasNext()) {
            d92 d92Var = (d92) aVar2.next();
            au auVar = new au(d92Var.getCreationDate());
            d92Var.setCreationDate(auVar.d + "/" + sd0.c(auVar.e) + "/" + sd0.b(auVar.f));
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDrmKeysLoaded((AnalyticsListener.EventTime) this.a);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        xq0 xq0Var = (xq0) this.a;
        int i = xq0.I;
        if (xq0Var.i3()) {
            return;
        }
        xq0Var.n3();
        xq0Var.j3();
    }
}
