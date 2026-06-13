package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import defpackage.g50;
import defpackage.je0;
import defpackage.kb;
import defpackage.tu;
import defpackage.uu;
import defpackage.x90;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PageKeyedDataSource<Key, Value> extends DataSource<Key, Value> {
    private final boolean supportsPageDropping;

    public static abstract class LoadCallback<Key, Value> {
        public abstract void onResult(List<? extends Value> list, Key key);
    }

    public static abstract class LoadInitialCallback<Key, Value> {
        public abstract void onResult(List<? extends Value> list, int i, int i2, Key key, Key key2);

        public abstract void onResult(List<? extends Value> list, Key key, Key key2);
    }

    public static class LoadInitialParams<Key> {
        public final boolean placeholdersEnabled;
        public final int requestedLoadSize;

        public LoadInitialParams(int i, boolean z) {
            this.requestedLoadSize = i;
            this.placeholdersEnabled = z;
        }
    }

    public static class LoadParams<Key> {
        public final Key key;
        public final int requestedLoadSize;

        public LoadParams(Key key, int i) {
            kb.f(key, "key");
            this.key = key;
            this.requestedLoadSize = i;
        }
    }

    public static final class a<I, O> implements Function {
        public final /* synthetic */ Function<Value, ToValue> a;

        public a(Function<Value, ToValue> function) {
            this.a = function;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List list = (List) obj;
            kb.e(list, "list");
            Function<Value, ToValue> function = this.a;
            ArrayList arrayList = new ArrayList(g50.s(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(function.apply((Value) it.next()));
            }
            return arrayList;
        }
    }

    public static final class b<I, O> implements Function {
        public final /* synthetic */ y31<Value, ToValue> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(y31<? super Value, ? extends ToValue> y31Var) {
            this.a = y31Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List list = (List) obj;
            kb.e(list, "list");
            y31<Value, ToValue> y31Var = this.a;
            ArrayList arrayList = new ArrayList(g50.s(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(y31Var.invoke((Value) it.next()));
            }
            return arrayList;
        }
    }

    public static final class c<I, O> implements Function {
        public final /* synthetic */ y31<List<? extends Value>, List<ToValue>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(y31<? super List<? extends Value>, ? extends List<? extends ToValue>> y31Var) {
            this.a = y31Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List<? extends Value> list = (List) obj;
            y31<List<? extends Value>, List<ToValue>> y31Var = this.a;
            kb.e(list, "it");
            return (List) y31Var.invoke(list);
        }
    }

    public PageKeyedDataSource() {
        super(DataSource.KeyType.PAGE_KEYED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadCallback<Key, Value> continuationAsCallback(final tu<? super DataSource.BaseResult<Value>> tuVar, final boolean z) {
        return new LoadCallback<Key, Value>() { // from class: androidx.paging.PageKeyedDataSource.continuationAsCallback.1
            @Override // androidx.paging.PageKeyedDataSource.LoadCallback
            public void onResult(List<? extends Value> list, Key key) {
                kb.f(list, "data");
                tu<DataSource.BaseResult<Value>> tuVar2 = tuVar;
                boolean z2 = z;
                tuVar2.resumeWith(new DataSource.BaseResult(list, z2 ? null : key, z2 ? key : null, 0, 0, 24, null));
            }
        };
    }

    public static /* synthetic */ void getSupportsPageDropping$paging_common$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadAfter(LoadParams<Key> loadParams, x90<? super DataSource.BaseResult<Value>> x90Var) {
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadAfter(loadParams, continuationAsCallback(uuVar, true));
        return uuVar.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadBefore(LoadParams<Key> loadParams, x90<? super DataSource.BaseResult<Value>> x90Var) {
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadBefore(loadParams, continuationAsCallback(uuVar, false));
        return uuVar.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadInitial(LoadInitialParams<Key> loadInitialParams, x90<? super DataSource.BaseResult<Value>> x90Var) {
        final uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadInitial(loadInitialParams, new LoadInitialCallback<Key, Value>() { // from class: androidx.paging.PageKeyedDataSource$loadInitial$2$1
            @Override // androidx.paging.PageKeyedDataSource.LoadInitialCallback
            public void onResult(List<? extends Value> list, int i, int i2, Key key, Key key2) {
                kb.f(list, "data");
                uuVar.resumeWith(new DataSource.BaseResult(list, key, key2, i, (i2 - list.size()) - i));
            }

            @Override // androidx.paging.PageKeyedDataSource.LoadInitialCallback
            public void onResult(List<? extends Value> list, Key key, Key key2) {
                kb.f(list, "data");
                uuVar.resumeWith(new DataSource.BaseResult(list, key, key2, 0, 0, 24, null));
            }
        });
        return uuVar.t();
    }

    @Override // androidx.paging.DataSource
    public Key getKeyInternal$paging_common(Value value) {
        kb.f(value, "item");
        throw new IllegalStateException("Cannot get key by item in pageKeyedDataSource");
    }

    @Override // androidx.paging.DataSource
    public boolean getSupportsPageDropping$paging_common() {
        return this.supportsPageDropping;
    }

    @Override // androidx.paging.DataSource
    public final Object load$paging_common(DataSource.Params<Key> params, x90<? super DataSource.BaseResult<Value>> x90Var) {
        if (params.getType$paging_common() == LoadType.REFRESH) {
            return loadInitial(new LoadInitialParams<>(params.getInitialLoadSize(), params.getPlaceholdersEnabled()), x90Var);
        }
        if (params.getKey() == null) {
            return DataSource.BaseResult.Companion.empty$paging_common();
        }
        if (params.getType$paging_common() == LoadType.PREPEND) {
            return loadBefore(new LoadParams<>(params.getKey(), params.getPageSize()), x90Var);
        }
        if (params.getType$paging_common() == LoadType.APPEND) {
            return loadAfter(new LoadParams<>(params.getKey(), params.getPageSize()), x90Var);
        }
        throw new IllegalArgumentException(kb.l("Unsupported type ", params.getType$paging_common()));
    }

    public abstract void loadAfter(LoadParams<Key> loadParams, LoadCallback<Key, Value> loadCallback);

    public abstract void loadBefore(LoadParams<Key> loadParams, LoadCallback<Key, Value> loadCallback);

    public abstract void loadInitial(LoadInitialParams<Key> loadInitialParams, LoadInitialCallback<Key, Value> loadInitialCallback);

    @Override // androidx.paging.DataSource
    public final <ToValue> PageKeyedDataSource<Key, ToValue> map(Function<Value, ToValue> function) {
        kb.f(function, "function");
        return mapByPage((Function) new a(function));
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> PageKeyedDataSource<Key, ToValue> mapByPage(Function<List<Value>, List<ToValue>> function) {
        kb.f(function, "function");
        return new WrapperPageKeyedDataSource(this, function);
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> PageKeyedDataSource<Key, ToValue> map(y31<? super Value, ? extends ToValue> y31Var) {
        kb.f(y31Var, "function");
        return mapByPage((Function) new b(y31Var));
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> PageKeyedDataSource<Key, ToValue> mapByPage(y31<? super List<? extends Value>, ? extends List<? extends ToValue>> y31Var) {
        kb.f(y31Var, "function");
        return mapByPage((Function) new c(y31Var));
    }
}
