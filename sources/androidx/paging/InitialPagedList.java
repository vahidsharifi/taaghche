package androidx.paging;

import androidx.annotation.RestrictTo;
import androidx.paging.PagedList;
import androidx.paging.PagingSource;
import defpackage.kb;
import defpackage.ta0;
import defpackage.xa0;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class InitialPagedList<K, V> extends ContiguousPagedList<K, V> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitialPagedList(xa0 xa0Var, ta0 ta0Var, ta0 ta0Var2, PagedList.Config config, K k) {
        super(new LegacyPagingSource(ta0Var, new InitialDataSource()), xa0Var, ta0Var, ta0Var2, null, config, PagingSource.LoadResult.Page.Companion.empty$paging_common(), k);
        kb.f(xa0Var, "coroutineScope");
        kb.f(ta0Var, "notifyDispatcher");
        kb.f(ta0Var2, "backgroundDispatcher");
        kb.f(config, "config");
    }
}
