package androidx.paging;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.LiveData;
import androidx.paging.DataSource;
import androidx.paging.PagedList;
import defpackage.kb;
import defpackage.l80;
import defpackage.ta0;
import defpackage.v61;
import defpackage.w31;
import defpackage.xa0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class LivePagedListBuilder<Key, Value> {
    private PagedList.BoundaryCallback<Value> boundaryCallback;
    private final PagedList.Config config;
    private xa0 coroutineScope;
    private final DataSource.Factory<Key, Value> dataSourceFactory;
    private ta0 fetchDispatcher;
    private Key initialLoadKey;
    private final w31<PagingSource<Key, Value>> pagingSourceFactory;

    public LivePagedListBuilder(DataSource.Factory<Key, Value> factory, PagedList.Config config) {
        kb.f(factory, "dataSourceFactory");
        kb.f(config, "config");
        this.coroutineScope = v61.a;
        Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
        kb.e(iOThreadExecutor, "getIOThreadExecutor()");
        this.fetchDispatcher = l80.l(iOThreadExecutor);
        this.pagingSourceFactory = null;
        this.dataSourceFactory = factory;
        this.config = config;
    }

    private static /* synthetic */ void getBoundaryCallback$annotations() {
    }

    private static /* synthetic */ void getConfig$annotations() {
    }

    private static /* synthetic */ void getCoroutineScope$annotations() {
    }

    public final LiveData<PagedList<Value>> build() {
        w31<PagingSource<Key, Value>> w31VarAsPagingSourceFactory = this.pagingSourceFactory;
        if (w31VarAsPagingSourceFactory == null) {
            DataSource.Factory<Key, Value> factory = this.dataSourceFactory;
            w31VarAsPagingSourceFactory = factory == null ? null : factory.asPagingSourceFactory(this.fetchDispatcher);
        }
        w31<PagingSource<Key, Value>> w31Var = w31VarAsPagingSourceFactory;
        if (!(w31Var != null)) {
            throw new IllegalStateException("LivePagedList cannot be built without a PagingSourceFactory or DataSource.Factory".toString());
        }
        xa0 xa0Var = this.coroutineScope;
        Key key = this.initialLoadKey;
        PagedList.Config config = this.config;
        PagedList.BoundaryCallback<Value> boundaryCallback = this.boundaryCallback;
        Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
        kb.e(mainThreadExecutor, "getMainThreadExecutor()");
        return new LivePagedList(xa0Var, key, config, boundaryCallback, w31Var, l80.l(mainThreadExecutor), this.fetchDispatcher);
    }

    public final LivePagedListBuilder<Key, Value> setBoundaryCallback(PagedList.BoundaryCallback<Value> boundaryCallback) {
        this.boundaryCallback = boundaryCallback;
        return this;
    }

    public final LivePagedListBuilder<Key, Value> setCoroutineScope(xa0 xa0Var) {
        kb.f(xa0Var, "coroutineScope");
        this.coroutineScope = xa0Var;
        return this;
    }

    public final LivePagedListBuilder<Key, Value> setFetchExecutor(Executor executor) {
        kb.f(executor, "fetchExecutor");
        this.fetchDispatcher = l80.l(executor);
        return this;
    }

    public final LivePagedListBuilder<Key, Value> setInitialLoadKey(Key key) {
        this.initialLoadKey = key;
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LivePagedListBuilder(DataSource.Factory<Key, Value> factory, int i) {
        this(factory, new PagedList.Config.Builder().setPageSize(i).build());
        kb.f(factory, "dataSourceFactory");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePagedListBuilder(w31<? extends PagingSource<Key, Value>> w31Var, PagedList.Config config) {
        kb.f(w31Var, "pagingSourceFactory");
        kb.f(config, "config");
        this.coroutineScope = v61.a;
        Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
        kb.e(iOThreadExecutor, "getIOThreadExecutor()");
        this.fetchDispatcher = l80.l(iOThreadExecutor);
        this.pagingSourceFactory = w31Var;
        this.dataSourceFactory = null;
        this.config = config;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LivePagedListBuilder(w31<? extends PagingSource<Key, Value>> w31Var, int i) {
        this(w31Var, new PagedList.Config.Builder().setPageSize(i).build());
        kb.f(w31Var, "pagingSourceFactory");
    }
}
