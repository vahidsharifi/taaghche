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
public final class LivePagedListKt {
    public static final <Key, Value> LiveData<PagedList<Value>> toLiveData(DataSource.Factory<Key, Value> factory, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, Executor executor) {
        kb.f(factory, "<this>");
        kb.f(config, "config");
        kb.f(executor, "fetchExecutor");
        return new LivePagedListBuilder(factory, config).setInitialLoadKey(key).setBoundaryCallback(boundaryCallback).setFetchExecutor(executor).build();
    }

    public static /* synthetic */ LiveData toLiveData$default(DataSource.Factory factory, PagedList.Config config, Object obj, PagedList.BoundaryCallback boundaryCallback, Executor executor, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            boundaryCallback = null;
        }
        if ((i & 8) != 0) {
            executor = ArchTaskExecutor.getIOThreadExecutor();
            kb.e(executor, "getIOThreadExecutor()");
        }
        return toLiveData((DataSource.Factory<Object, Value>) factory, config, obj, boundaryCallback, executor);
    }

    public static /* synthetic */ LiveData toLiveData$default(DataSource.Factory factory, int i, Object obj, PagedList.BoundaryCallback boundaryCallback, Executor executor, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = null;
        }
        if ((i2 & 4) != 0) {
            boundaryCallback = null;
        }
        if ((i2 & 8) != 0) {
            executor = ArchTaskExecutor.getIOThreadExecutor();
            kb.e(executor, "getIOThreadExecutor()");
        }
        return toLiveData((DataSource.Factory<Object, Value>) factory, i, obj, boundaryCallback, executor);
    }

    public static /* synthetic */ LiveData toLiveData$default(w31 w31Var, PagedList.Config config, Object obj, PagedList.BoundaryCallback boundaryCallback, xa0 xa0Var, ta0 ta0Var, int i, Object obj2) {
        Object obj3 = (i & 2) != 0 ? null : obj;
        PagedList.BoundaryCallback boundaryCallback2 = (i & 4) != 0 ? null : boundaryCallback;
        if ((i & 8) != 0) {
            xa0Var = v61.a;
        }
        xa0 xa0Var2 = xa0Var;
        if ((i & 16) != 0) {
            Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
            kb.e(iOThreadExecutor, "getIOThreadExecutor()");
            ta0Var = l80.l(iOThreadExecutor);
        }
        return toLiveData((w31<? extends PagingSource<Object, Value>>) w31Var, config, obj3, boundaryCallback2, xa0Var2, ta0Var);
    }

    public static final <Key, Value> LiveData<PagedList<Value>> toLiveData(DataSource.Factory<Key, Value> factory, int i, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, Executor executor) {
        kb.f(factory, "<this>");
        kb.f(executor, "fetchExecutor");
        return new LivePagedListBuilder(factory, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null)).setInitialLoadKey(key).setBoundaryCallback(boundaryCallback).setFetchExecutor(executor).build();
    }

    public static /* synthetic */ LiveData toLiveData$default(w31 w31Var, int i, Object obj, PagedList.BoundaryCallback boundaryCallback, xa0 xa0Var, ta0 ta0Var, int i2, Object obj2) {
        Object obj3 = (i2 & 2) != 0 ? null : obj;
        PagedList.BoundaryCallback boundaryCallback2 = (i2 & 4) != 0 ? null : boundaryCallback;
        if ((i2 & 8) != 0) {
            xa0Var = v61.a;
        }
        xa0 xa0Var2 = xa0Var;
        if ((i2 & 16) != 0) {
            Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
            kb.e(iOThreadExecutor, "getIOThreadExecutor()");
            ta0Var = l80.l(iOThreadExecutor);
        }
        return toLiveData((w31<? extends PagingSource<Object, Value>>) w31Var, i, obj3, boundaryCallback2, xa0Var2, ta0Var);
    }

    public static final <Key, Value> LiveData<PagedList<Value>> toLiveData(w31<? extends PagingSource<Key, Value>> w31Var, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, xa0 xa0Var, ta0 ta0Var) {
        kb.f(w31Var, "<this>");
        kb.f(config, "config");
        kb.f(xa0Var, "coroutineScope");
        kb.f(ta0Var, "fetchDispatcher");
        Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
        kb.e(mainThreadExecutor, "getMainThreadExecutor()");
        return new LivePagedList(xa0Var, key, config, boundaryCallback, w31Var, l80.l(mainThreadExecutor), ta0Var);
    }

    public static final <Key, Value> LiveData<PagedList<Value>> toLiveData(w31<? extends PagingSource<Key, Value>> w31Var, int i, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, xa0 xa0Var, ta0 ta0Var) {
        kb.f(w31Var, "<this>");
        kb.f(xa0Var, "coroutineScope");
        kb.f(ta0Var, "fetchDispatcher");
        PagedList.Config configBuild = new PagedList.Config.Builder().setPageSize(i).build();
        Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
        kb.e(mainThreadExecutor, "getMainThreadExecutor()");
        return new LivePagedList(xa0Var, key, configBuild, boundaryCallback, w31Var, l80.l(mainThreadExecutor), ta0Var);
    }
}
