package defpackage;

import androidx.paging.ActiveFlowTracker;
import androidx.paging.CachedPageEventFlow;
import androidx.paging.PagingData;

/* JADX INFO: loaded from: classes.dex */
public final class e52<T> {
    public final xa0 a;
    public final PagingData<T> b;
    public final ActiveFlowTracker c;
    public final CachedPageEventFlow<T> d;

    public e52(xa0 xa0Var, PagingData pagingData) {
        kb.f(xa0Var, "scope");
        kb.f(pagingData, "parent");
        this.a = xa0Var;
        this.b = pagingData;
        this.c = null;
        this.d = new CachedPageEventFlow<>(new c01(new d01(new c52(this, null), pagingData.getFlow$paging_common()), new d52(this, null)), xa0Var);
    }
}
