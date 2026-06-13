package androidx.paging;

import androidx.paging.PagedList;
import defpackage.kb;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class PagedListKt {
    public static final /* synthetic */ PagedList PagedList(DataSource dataSource, PagedList.Config config, Executor executor, Executor executor2, PagedList.BoundaryCallback boundaryCallback, Object obj) {
        kb.f(dataSource, "dataSource");
        kb.f(config, "config");
        kb.f(executor, "notifyExecutor");
        kb.f(executor2, "fetchExecutor");
        return new PagedList.Builder(dataSource, config).setNotifyExecutor(executor).setFetchExecutor(executor2).setBoundaryCallback(boundaryCallback).setInitialKey(obj).build();
    }
}
