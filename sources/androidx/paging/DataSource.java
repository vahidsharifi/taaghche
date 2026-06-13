package androidx.paging;

import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import defpackage.ah0;
import defpackage.bq0;
import defpackage.fp1;
import defpackage.g50;
import defpackage.jq3;
import defpackage.kb;
import defpackage.p12;
import defpackage.ql0;
import defpackage.ta0;
import defpackage.w31;
import defpackage.x90;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class DataSource<Key, Value> {
    public static final Companion Companion = new Companion(null);
    private final InvalidateCallbackTracker<InvalidatedCallback> invalidateCallbackTracker;
    private final boolean isContiguous;
    private final boolean supportsPageDropping;
    private final KeyType type;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <A, B> List<B> convert$paging_common(Function<List<A>, List<B>> function, List<? extends A> list) {
            kb.f(function, "function");
            kb.f(list, "source");
            List<B> listApply = function.apply(list);
            if (listApply.size() == list.size()) {
                return listApply;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }
    }

    public static abstract class Factory<Key, Value> {

        public static final class a extends fp1 implements w31<PagingSource<Key, Value>> {
            public final /* synthetic */ ta0 a;
            public final /* synthetic */ Factory<Key, Value> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ta0 ta0Var, Factory<Key, Value> factory) {
                super(0);
                this.a = ta0Var;
                this.b = factory;
            }

            @Override // defpackage.w31
            public final Object invoke() {
                return new LegacyPagingSource(this.a, this.b.create());
            }
        }

        public static final class b<I, O> implements Function {
            public final /* synthetic */ Function<Value, ToValue> a;

            public b(Function<Value, ToValue> function) {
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

        public static final class c<I, O> implements Function {
            public final /* synthetic */ y31 a;

            public c(y31 y31Var) {
                this.a = y31Var;
            }

            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                List list = (List) obj;
                kb.e(list, "list");
                y31 y31Var = this.a;
                ArrayList arrayList = new ArrayList(g50.s(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(y31Var.invoke(it.next()));
                }
                return arrayList;
            }
        }

        public static final class d<I, O> implements Function {
            public final /* synthetic */ y31 a;

            public d(y31 y31Var) {
                this.a = y31Var;
            }

            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                List list = (List) obj;
                y31 y31Var = this.a;
                kb.e(list, "it");
                return (List) y31Var.invoke(list);
            }
        }

        public static w31 asPagingSourceFactory$default(Factory factory, ta0 ta0Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asPagingSourceFactory");
            }
            if ((i & 1) != 0) {
                ta0Var = ql0.c;
            }
            return factory.asPagingSourceFactory(ta0Var);
        }

        public final w31<PagingSource<Key, Value>> asPagingSourceFactory() {
            return asPagingSourceFactory$default(this, null, 1, null);
        }

        public final w31<PagingSource<Key, Value>> asPagingSourceFactory(ta0 ta0Var) {
            kb.f(ta0Var, "fetchDispatcher");
            return new SuspendingPagingSourceFactory(ta0Var, new a(ta0Var, this));
        }

        public abstract DataSource<Key, Value> create();

        public <ToValue> Factory<Key, ToValue> map(Function<Value, ToValue> function) {
            kb.f(function, "function");
            return mapByPage(new b(function));
        }

        public <ToValue> Factory<Key, ToValue> mapByPage(final Function<List<Value>, List<ToValue>> function) {
            kb.f(function, "function");
            return new Factory<Key, ToValue>(this) { // from class: androidx.paging.DataSource$Factory$mapByPage$1
                public final /* synthetic */ DataSource.Factory<Key, Value> this$0;

                {
                    this.this$0 = this;
                }

                @Override // androidx.paging.DataSource.Factory
                public DataSource<Key, ToValue> create() {
                    return this.this$0.create().mapByPage((Function) function);
                }
            };
        }

        public /* synthetic */ Factory map(y31 y31Var) {
            kb.f(y31Var, "function");
            return mapByPage(new c(y31Var));
        }

        public /* synthetic */ Factory mapByPage(y31 y31Var) {
            kb.f(y31Var, "function");
            return mapByPage(new d(y31Var));
        }
    }

    public interface InvalidatedCallback {
        @AnyThread
        void onInvalidated();
    }

    public enum KeyType {
        POSITIONAL,
        PAGE_KEYED,
        ITEM_KEYED
    }

    public static final class Params<K> {
        private final int initialLoadSize;
        private final K key;
        private final int pageSize;
        private final boolean placeholdersEnabled;
        private final LoadType type;

        public Params(LoadType loadType, K k, int i, boolean z, int i2) {
            kb.f(loadType, "type");
            this.type = loadType;
            this.key = k;
            this.initialLoadSize = i;
            this.placeholdersEnabled = z;
            this.pageSize = i2;
            if (loadType != LoadType.REFRESH && k == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }

        public final int getInitialLoadSize() {
            return this.initialLoadSize;
        }

        public final K getKey() {
            return this.key;
        }

        public final int getPageSize() {
            return this.pageSize;
        }

        public final boolean getPlaceholdersEnabled() {
            return this.placeholdersEnabled;
        }

        public final LoadType getType$paging_common() {
            return this.type;
        }
    }

    public static final class a extends fp1 implements y31<InvalidatedCallback, jq3> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(InvalidatedCallback invalidatedCallback) {
            InvalidatedCallback invalidatedCallback2 = invalidatedCallback;
            kb.f(invalidatedCallback2, "it");
            invalidatedCallback2.onInvalidated();
            return jq3.a;
        }
    }

    public static final class b extends fp1 implements w31<Boolean> {
        public final /* synthetic */ DataSource<Key, Value> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DataSource<Key, Value> dataSource) {
            super(0);
            this.a = dataSource;
        }

        @Override // defpackage.w31
        public final Boolean invoke() {
            return Boolean.valueOf(this.a.isInvalid());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [ToValue] */
    public static final class c<ToValue> extends fp1 implements y31<List<? extends Value>, List<? extends ToValue>> {
        public final /* synthetic */ Function<Value, ToValue> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function<Value, ToValue> function) {
            super(1);
            this.a = function;
        }

        @Override // defpackage.y31
        public final Object invoke(Object obj) {
            List list = (List) obj;
            kb.f(list, "list");
            Function<Value, ToValue> function = this.a;
            ArrayList arrayList = new ArrayList(g50.s(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(function.apply((Value) it.next()));
            }
            return arrayList;
        }
    }

    public static final class d<I, O> implements Function {
        public final /* synthetic */ y31 a;

        public d(y31 y31Var) {
            this.a = y31Var;
        }

        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            y31 y31Var = this.a;
            kb.e(obj, "it");
            return y31Var.invoke(obj);
        }
    }

    public static final class e<I, O> implements Function {
        public final /* synthetic */ y31 a;

        public e(y31 y31Var) {
            this.a = y31Var;
        }

        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List list = (List) obj;
            y31 y31Var = this.a;
            kb.e(list, "it");
            return (List) y31Var.invoke(list);
        }
    }

    public DataSource(KeyType keyType) {
        kb.f(keyType, "type");
        this.type = keyType;
        this.invalidateCallbackTracker = new InvalidateCallbackTracker<>(a.a, new b(this));
        this.isContiguous = true;
        this.supportsPageDropping = true;
    }

    @AnyThread
    public void addInvalidatedCallback(InvalidatedCallback invalidatedCallback) {
        kb.f(invalidatedCallback, "onInvalidatedCallback");
        this.invalidateCallbackTracker.registerInvalidatedCallback$paging_common(invalidatedCallback);
    }

    @VisibleForTesting
    public final int getInvalidateCallbackCount$paging_common() {
        return this.invalidateCallbackTracker.callbackCount$paging_common();
    }

    public abstract Key getKeyInternal$paging_common(Value value);

    public boolean getSupportsPageDropping$paging_common() {
        return this.supportsPageDropping;
    }

    public final KeyType getType$paging_common() {
        return this.type;
    }

    @AnyThread
    public void invalidate() {
        this.invalidateCallbackTracker.invalidate$paging_common();
    }

    public boolean isContiguous$paging_common() {
        return this.isContiguous;
    }

    @WorkerThread
    public boolean isInvalid() {
        return this.invalidateCallbackTracker.getInvalid$paging_common();
    }

    public abstract Object load$paging_common(Params<Key> params, x90<? super BaseResult<Value>> x90Var);

    public <ToValue> DataSource<Key, ToValue> map(Function<Value, ToValue> function) {
        kb.f(function, "function");
        return mapByPage(new c(function));
    }

    public <ToValue> DataSource<Key, ToValue> mapByPage(Function<List<Value>, List<ToValue>> function) {
        kb.f(function, "function");
        return new WrapperDataSource(this, function);
    }

    @AnyThread
    public void removeInvalidatedCallback(InvalidatedCallback invalidatedCallback) {
        kb.f(invalidatedCallback, "onInvalidatedCallback");
        this.invalidateCallbackTracker.unregisterInvalidatedCallback$paging_common(invalidatedCallback);
    }

    public /* synthetic */ DataSource map(y31 y31Var) {
        kb.f(y31Var, "function");
        return map(new d(y31Var));
    }

    public /* synthetic */ DataSource mapByPage(y31 y31Var) {
        kb.f(y31Var, "function");
        return mapByPage(new e(y31Var));
    }

    public static final class BaseResult<Value> {
        public static final Companion Companion = new Companion(null);
        public final List<Value> data;
        private final int itemsAfter;
        private final int itemsBefore;
        private final Object nextKey;
        private final Object prevKey;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(ah0 ah0Var) {
                this();
            }

            public final <ToValue, Value> BaseResult<Value> convert$paging_common(BaseResult<ToValue> baseResult, Function<List<ToValue>, List<Value>> function) {
                kb.f(baseResult, "result");
                kb.f(function, "function");
                return new BaseResult<>(DataSource.Companion.convert$paging_common(function, baseResult.data), baseResult.getPrevKey(), baseResult.getNextKey(), baseResult.getItemsBefore(), baseResult.getItemsAfter());
            }

            public final <T> BaseResult<T> empty$paging_common() {
                return new BaseResult<>(bq0.a, null, null, 0, 0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BaseResult(List<? extends Value> list, Object obj, Object obj2, int i, int i2) {
            kb.f(list, "data");
            this.data = list;
            this.prevKey = obj;
            this.nextKey = obj2;
            this.itemsBefore = i;
            this.itemsAfter = i2;
            if (i < 0 && i != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Position must be non-negative");
            }
            if (list.isEmpty() && (i > 0 || i2 > 0)) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            }
            if (i2 < 0 && i2 != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof BaseResult)) {
                return false;
            }
            BaseResult baseResult = (BaseResult) obj;
            return kb.a(this.data, baseResult.data) && kb.a(this.prevKey, baseResult.prevKey) && kb.a(this.nextKey, baseResult.nextKey) && this.itemsBefore == baseResult.itemsBefore && this.itemsAfter == baseResult.itemsAfter;
        }

        public final int getItemsAfter() {
            return this.itemsAfter;
        }

        public final int getItemsBefore() {
            return this.itemsBefore;
        }

        public final Object getNextKey() {
            return this.nextKey;
        }

        public final Object getPrevKey() {
            return this.prevKey;
        }

        public final void validateForInitialTiling$paging_common(int i) {
            int i2;
            if (this.itemsBefore == Integer.MIN_VALUE || (i2 = this.itemsAfter) == Integer.MIN_VALUE) {
                throw new IllegalStateException("Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config");
            }
            if (i2 <= 0 || this.data.size() % i == 0) {
                if (this.itemsBefore % i == 0) {
                    return;
                }
                StringBuilder sbA = p12.a("Initial load must be pageSize aligned.Position = ");
                sbA.append(this.itemsBefore);
                sbA.append(", pageSize = ");
                sbA.append(i);
                throw new IllegalArgumentException(sbA.toString());
            }
            int size = this.data.size() + this.itemsBefore + this.itemsAfter;
            StringBuilder sbA2 = p12.a("PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize ");
            sbA2.append(this.data.size());
            sbA2.append(", position ");
            sbA2.append(this.itemsBefore);
            sbA2.append(", totalCount ");
            sbA2.append(size);
            sbA2.append(", pageSize ");
            sbA2.append(i);
            throw new IllegalArgumentException(sbA2.toString());
        }

        public /* synthetic */ BaseResult(List list, Object obj, Object obj2, int i, int i2, int i3, ah0 ah0Var) {
            this(list, obj, obj2, (i3 & 8) != 0 ? Integer.MIN_VALUE : i, (i3 & 16) != 0 ? Integer.MIN_VALUE : i2);
        }
    }
}
