package defpackage;

import androidx.paging.PagingState;
import androidx.paging.rxjava2.RxPagingSource;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zj<Item> extends RxPagingSource<String, Item> {
    @Override // androidx.paging.PagingSource
    public final Object getRefreshKey(PagingState pagingState) {
        kb.f(pagingState, "state");
        return null;
    }
}
