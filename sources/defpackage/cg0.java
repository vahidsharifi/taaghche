package defpackage;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;
import defpackage.dg1;
import defpackage.ps1;
import io.realm.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cg0 implements ListenerSet.Event, l.a.b {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cg0(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadCanceled((AnalyticsListener.EventTime) this.a, (LoadEventInfo) this.b, (MediaLoadData) this.c);
    }

    @Override // io.realm.l.a.b
    public final void m() {
        gr1[] gr1VarArr;
        l lVar = (l) this.a;
        dg1.a aVar = (dg1.a) this.b;
        ur1 ur1Var = (ur1) this.c;
        int i = he0.f;
        lVar.close();
        if (aVar != null) {
            ((ns1) aVar).b.a.g.r(ur1Var.libraryVersionNumber);
        }
        if (ur1Var.items != null) {
            int i2 = 0;
            while (true) {
                gr1[] gr1VarArr2 = ur1Var.items;
                if (i2 >= gr1VarArr2.length) {
                    break;
                }
                if (aVar != null) {
                    ((ns1) aVar).b.a.f.a(gr1VarArr2[i2].book, true);
                }
                i2++;
            }
        }
        if (aVar != null) {
            ns1 ns1Var = (ns1) aVar;
            ur1 ur1Var2 = ns1Var.a;
            int[] iArr = ur1Var2.archivedBookIds;
            if ((iArr != null && iArr.length != 0) || (((gr1VarArr = ur1Var2.items) != null && gr1VarArr.length != 0) || ur1Var2.activeBorrowedBookId >= 0)) {
                ns1Var.b.a.a = true;
            }
            if (ur1Var2.hasMore) {
                ps1 ps1Var = ns1Var.b.a;
                ps1Var.b = true;
                ps1Var.e.b.A(new os1(ps1Var));
                return;
            }
            ps1 ps1Var2 = ns1Var.b.a;
            ps1Var2.c = true;
            ps1Var2.b = false;
            boolean z = ps1Var2.a;
            Iterator<ps1.a> it = ps1Var2.d.iterator();
            while (it.hasNext()) {
                it.next().q0(z);
            }
        }
    }
}
