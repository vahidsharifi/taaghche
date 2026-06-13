package androidx.paging;

import androidx.paging.DataSource;
import androidx.paging.PagedList;
import defpackage.a11;
import defpackage.ai;
import defpackage.kb;
import defpackage.v13;
import defpackage.w31;
import defpackage.xa2;

/* JADX INFO: loaded from: classes.dex */
public final class RxPagedListKt {
    private static final <Key, Value> RxPagedListBuilder<Key, Value> createRxPagedListBuilder(DataSource.Factory<Key, Value> factory, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2) {
        RxPagedListBuilder<Key, Value> boundaryCallback2 = new RxPagedListBuilder(factory, config).setInitialLoadKey(key).setBoundaryCallback(boundaryCallback);
        if (v13Var != null) {
            boundaryCallback2.setFetchScheduler(v13Var);
        }
        if (v13Var2 != null) {
            boundaryCallback2.setNotifyScheduler(v13Var2);
        }
        return boundaryCallback2;
    }

    public static final <Key, Value> a11<PagedList<Value>> toFlowable(DataSource.Factory<Key, Value> factory, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2, ai aiVar) {
        kb.f(factory, "<this>");
        kb.f(config, "config");
        kb.f(aiVar, "backpressureStrategy");
        return createRxPagedListBuilder(factory, config, key, boundaryCallback, v13Var, v13Var2).buildFlowable(aiVar);
    }

    public static final <Key, Value> xa2<PagedList<Value>> toObservable(DataSource.Factory<Key, Value> factory, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2) {
        kb.f(factory, "<this>");
        kb.f(config, "config");
        return createRxPagedListBuilder(factory, config, key, boundaryCallback, v13Var, v13Var2).buildObservable();
    }

    public static final <Key, Value> a11<PagedList<Value>> toFlowable(DataSource.Factory<Key, Value> factory, int i, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2, ai aiVar) {
        kb.f(factory, "<this>");
        kb.f(aiVar, "backpressureStrategy");
        return createRxPagedListBuilder(factory, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null), key, boundaryCallback, v13Var, v13Var2).buildFlowable(aiVar);
    }

    public static final <Key, Value> xa2<PagedList<Value>> toObservable(DataSource.Factory<Key, Value> factory, int i, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2) {
        kb.f(factory, "<this>");
        return createRxPagedListBuilder(factory, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null), key, boundaryCallback, v13Var, v13Var2).buildObservable();
    }

    private static final <Key, Value> RxPagedListBuilder<Key, Value> createRxPagedListBuilder(w31<? extends PagingSource<Key, Value>> w31Var, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2) {
        RxPagedListBuilder<Key, Value> boundaryCallback2 = new RxPagedListBuilder(w31Var, config).setInitialLoadKey(key).setBoundaryCallback(boundaryCallback);
        if (v13Var != null) {
            boundaryCallback2.setFetchScheduler(v13Var);
        }
        if (v13Var2 != null) {
            boundaryCallback2.setNotifyScheduler(v13Var2);
        }
        return boundaryCallback2;
    }

    public static final <Key, Value> a11<PagedList<Value>> toFlowable(w31<? extends PagingSource<Key, Value>> w31Var, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2, ai aiVar) {
        kb.f(w31Var, "<this>");
        kb.f(config, "config");
        kb.f(aiVar, "backpressureStrategy");
        return createRxPagedListBuilder(w31Var, config, key, boundaryCallback, v13Var, v13Var2).buildFlowable(aiVar);
    }

    public static final <Key, Value> xa2<PagedList<Value>> toObservable(w31<? extends PagingSource<Key, Value>> w31Var, PagedList.Config config, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2) {
        kb.f(w31Var, "<this>");
        kb.f(config, "config");
        return createRxPagedListBuilder(w31Var, config, key, boundaryCallback, v13Var, v13Var2).buildObservable();
    }

    public static final <Key, Value> a11<PagedList<Value>> toFlowable(w31<? extends PagingSource<Key, Value>> w31Var, int i, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2, ai aiVar) {
        kb.f(w31Var, "<this>");
        kb.f(aiVar, "backpressureStrategy");
        return createRxPagedListBuilder(w31Var, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null), key, boundaryCallback, v13Var, v13Var2).buildFlowable(aiVar);
    }

    public static final <Key, Value> xa2<PagedList<Value>> toObservable(w31<? extends PagingSource<Key, Value>> w31Var, int i, Key key, PagedList.BoundaryCallback<Value> boundaryCallback, v13 v13Var, v13 v13Var2) {
        kb.f(w31Var, "<this>");
        return createRxPagedListBuilder(w31Var, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null), key, boundaryCallback, v13Var, v13Var2).buildObservable();
    }
}
