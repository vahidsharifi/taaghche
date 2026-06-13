package androidx.paging;

import androidx.annotation.VisibleForTesting;
import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import defpackage.g50;
import defpackage.j50;
import defpackage.je0;
import defpackage.kb;
import defpackage.tu;
import defpackage.uu;
import defpackage.x90;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ItemKeyedDataSource<Key, Value> extends DataSource<Key, Value> {

    public static abstract class LoadCallback<Value> {
        public abstract void onResult(List<? extends Value> list);
    }

    public static abstract class LoadInitialCallback<Value> extends LoadCallback<Value> {
        public abstract void onResult(List<? extends Value> list, int i, int i2);
    }

    public static class LoadInitialParams<Key> {
        public final boolean placeholdersEnabled;
        public final Key requestedInitialKey;
        public final int requestedLoadSize;

        public LoadInitialParams(Key key, int i, boolean z) {
            this.requestedInitialKey = key;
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

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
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

    public ItemKeyedDataSource() {
        super(DataSource.KeyType.ITEM_KEYED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnonymousClass1 asCallback(final tu<? super DataSource.BaseResult<Value>> tuVar) {
        return new LoadCallback<Value>() { // from class: androidx.paging.ItemKeyedDataSource.asCallback.1
            @Override // androidx.paging.ItemKeyedDataSource.LoadCallback
            public void onResult(List<? extends Value> list) {
                kb.f(list, "data");
                tuVar.resumeWith(new DataSource.BaseResult(list, this.getPrevKey$paging_common(list), this.getNextKey$paging_common(list), 0, 0, 24, null));
            }
        };
    }

    public abstract Key getKey(Value value);

    @Override // androidx.paging.DataSource
    public Key getKeyInternal$paging_common(Value value) {
        kb.f(value, "item");
        return getKey(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Key getNextKey$paging_common(List<? extends Value> list) {
        kb.f(list, "<this>");
        Object objA = j50.A(list);
        if (objA == null) {
            return null;
        }
        return (Key) getKey(objA);
    }

    public final Key getPrevKey$paging_common(List<? extends Value> list) {
        kb.f(list, "<this>");
        Value value = list.isEmpty() ? null : list.get(0);
        if (value == null) {
            return null;
        }
        return getKey(value);
    }

    @Override // androidx.paging.DataSource
    public final Object load$paging_common(DataSource.Params<Key> params, x90<? super DataSource.BaseResult<Value>> x90Var) {
        int i = WhenMappings.$EnumSwitchMapping$0[params.getType$paging_common().ordinal()];
        if (i == 1) {
            return loadInitial$paging_common(new LoadInitialParams<>(params.getKey(), params.getInitialLoadSize(), params.getPlaceholdersEnabled()), x90Var);
        }
        if (i == 2) {
            Key key = params.getKey();
            kb.c(key);
            return loadBefore$paging_common(new LoadParams<>(key, params.getPageSize()), x90Var);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Key key2 = params.getKey();
        kb.c(key2);
        return loadAfter$paging_common(new LoadParams<>(key2, params.getPageSize()), x90Var);
    }

    public abstract void loadAfter(LoadParams<Key> loadParams, LoadCallback<Value> loadCallback);

    @VisibleForTesting
    public final Object loadAfter$paging_common(LoadParams<Key> loadParams, x90<? super DataSource.BaseResult<Value>> x90Var) {
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadAfter(loadParams, asCallback(uuVar));
        return uuVar.t();
    }

    public abstract void loadBefore(LoadParams<Key> loadParams, LoadCallback<Value> loadCallback);

    @VisibleForTesting
    public final Object loadBefore$paging_common(LoadParams<Key> loadParams, x90<? super DataSource.BaseResult<Value>> x90Var) {
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadBefore(loadParams, asCallback(uuVar));
        return uuVar.t();
    }

    public abstract void loadInitial(LoadInitialParams<Key> loadInitialParams, LoadInitialCallback<Value> loadInitialCallback);

    @VisibleForTesting
    public final Object loadInitial$paging_common(LoadInitialParams<Key> loadInitialParams, x90<? super DataSource.BaseResult<Value>> x90Var) {
        final uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadInitial(loadInitialParams, new LoadInitialCallback<Value>() { // from class: androidx.paging.ItemKeyedDataSource$loadInitial$2$1
            @Override // androidx.paging.ItemKeyedDataSource.LoadInitialCallback
            public void onResult(List<? extends Value> list, int i, int i2) {
                kb.f(list, "data");
                uuVar.resumeWith(new DataSource.BaseResult(list, this.getPrevKey$paging_common(list), this.getNextKey$paging_common(list), i, (i2 - list.size()) - i));
            }

            @Override // androidx.paging.ItemKeyedDataSource.LoadCallback
            public void onResult(List<? extends Value> list) {
                kb.f(list, "data");
                uuVar.resumeWith(new DataSource.BaseResult(list, this.getPrevKey$paging_common(list), this.getNextKey$paging_common(list), 0, 0, 24, null));
            }
        });
        return uuVar.t();
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> ItemKeyedDataSource<Key, ToValue> map(Function<Value, ToValue> function) {
        kb.f(function, "function");
        return mapByPage((Function) new a(function));
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> ItemKeyedDataSource<Key, ToValue> mapByPage(Function<List<Value>, List<ToValue>> function) {
        kb.f(function, "function");
        return new WrapperItemKeyedDataSource(this, function);
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> ItemKeyedDataSource<Key, ToValue> map(y31<? super Value, ? extends ToValue> y31Var) {
        kb.f(y31Var, "function");
        return mapByPage((Function) new b(y31Var));
    }

    @Override // androidx.paging.DataSource
    public final <ToValue> ItemKeyedDataSource<Key, ToValue> mapByPage(y31<? super List<? extends Value>, ? extends List<? extends ToValue>> y31Var) {
        kb.f(y31Var, "function");
        return mapByPage((Function) new c(y31Var));
    }
}
