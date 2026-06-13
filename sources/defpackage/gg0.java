package defpackage;

import androidx.paging.PagingSource;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;
import defpackage.dg1;
import defpackage.yc2;
import io.realm.l;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gg0 implements ListenerSet.IterationFinishedEvent, i41, l.a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gg0(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.i41
    public final Object apply(Object obj) {
        il1 il1Var = (il1) this.a;
        String str = (String) this.b;
        kl1 kl1Var = (kl1) obj;
        kb.f(il1Var, "this$0");
        kb.f(str, "$position");
        kb.f(kl1Var, "it");
        il1Var.b.invoke(Integer.valueOf(kl1Var.getTotalPrizeCount()));
        List<jl1> prizes = kl1Var.getPrizes();
        String nextOffset = (kb.a(str, "0") || kl1Var.getHasMore()) ? kl1Var.getNextOffset() : null;
        return new PagingSource.LoadResult.Page(prizes, null, nextOffset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.realm.l.a
    public final void e(l lVar) {
        he0 he0Var = (he0) this.a;
        dg1.d dVar = (dg1.d) this.b;
        int i = he0.f;
        he0Var.getClass();
        vr2 vr2VarM0 = lVar.m0(jp.class);
        vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 2);
        vr2VarM0.h(jp.COL_OWNERSHIP_STATE, 0);
        wr2 wr2VarM = vr2VarM0.m();
        vr2 vr2VarM02 = lVar.m0(jp.class);
        vr2VarM02.h(jp.COL_PRESENT_FILE_FILTER, 2);
        vr2VarM02.x(jp.COL_OWNERSHIP_STATE, 0);
        wr2 wr2VarM2 = vr2VarM02.m();
        yc2.a aVar = new yc2.a();
        while (aVar.hasNext()) {
            jp jpVar = (jp) aVar.next();
            vr2 vr2VarM03 = lVar.m0(Cdo.class);
            vr2VarM03.h("bookId", Integer.valueOf(jpVar.getId()));
            vr2VarM03.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
            vr2VarM03.m().a();
            if (dVar != null) {
                dVar.c(jpVar.getId());
            }
            jpVar.delete(he0Var.b);
        }
        yc2.a aVar2 = new yc2.a();
        while (aVar2.hasNext()) {
            jp jpVar2 = (jp) aVar2.next();
            jpVar2.deleteReaderFiles(he0Var.b);
            jpVar2.setHighlightVersionNumber("");
            vr2 vr2VarM04 = lVar.m0(Cdo.class);
            vr2VarM04.h("bookId", Integer.valueOf(jpVar2.getId()));
            vr2VarM04.g(Cdo.COL_IS_CHANGES_COMMITTED, Boolean.TRUE);
            vr2VarM04.m().a();
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public final void invoke(Object obj, FlagSet flagSet) {
        ((DefaultAnalyticsCollector) this.a).lambda$setPlayer$1((Player) this.b, (AnalyticsListener) obj, flagSet);
    }
}
