package androidx.paging;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import androidx.paging.PositionalDataSource;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import defpackage.ah0;
import defpackage.g50;
import defpackage.je0;
import defpackage.kb;
import defpackage.uu;
import defpackage.x90;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PositionalDataSource<T> extends DataSource<Integer, T> {
    public static final Companion Companion = new Companion(null);
    private final boolean isContiguous;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }

        public final int computeInitialLoadPosition(LoadInitialParams loadInitialParams, int i) {
            kb.f(loadInitialParams, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
            int i2 = loadInitialParams.requestedStartPosition;
            int i3 = loadInitialParams.requestedLoadSize;
            int i4 = loadInitialParams.pageSize;
            return Math.max(0, Math.min(((((i - i3) + i4) - 1) / i4) * i4, (i2 / i4) * i4));
        }

        public final int computeInitialLoadSize(LoadInitialParams loadInitialParams, int i, int i2) {
            kb.f(loadInitialParams, CrashlyticsAnalyticsListener.EVENT_PARAMS_KEY);
            return Math.min(i2 - i, loadInitialParams.requestedLoadSize);
        }
    }

    public static abstract class LoadInitialCallback<T> {
        public abstract void onResult(List<? extends T> list, int i);

        public abstract void onResult(List<? extends T> list, int i, int i2);
    }

    public static class LoadInitialParams {
        public final int pageSize;
        public final boolean placeholdersEnabled;
        public final int requestedLoadSize;
        public final int requestedStartPosition;

        public LoadInitialParams(int i, int i2, int i3, boolean z) {
            this.requestedStartPosition = i;
            this.requestedLoadSize = i2;
            this.pageSize = i3;
            this.placeholdersEnabled = z;
            if (!(i >= 0)) {
                throw new IllegalStateException(kb.l("invalid start position: ", Integer.valueOf(i)).toString());
            }
            if (!(i2 >= 0)) {
                throw new IllegalStateException(kb.l("invalid load size: ", Integer.valueOf(i2)).toString());
            }
            if (!(i3 >= 0)) {
                throw new IllegalStateException(kb.l("invalid page size: ", Integer.valueOf(i3)).toString());
            }
        }
    }

    public static abstract class LoadRangeCallback<T> {
        public abstract void onResult(List<? extends T> list);
    }

    public static class LoadRangeParams {
        public final int loadSize;
        public final int startPosition;

        public LoadRangeParams(int i, int i2) {
            this.startPosition = i;
            this.loadSize = i2;
        }
    }

    public static final class a<I, O> implements Function {
        public final /* synthetic */ Function<T, V> a;

        public a(Function<T, V> function) {
            this.a = function;
        }

        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List list = (List) obj;
            kb.e(list, "list");
            Function<T, V> function = this.a;
            ArrayList arrayList = new ArrayList(g50.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(function.apply(it.next()));
            }
            return arrayList;
        }
    }

    public static final class b<I, O> implements Function {
        public final /* synthetic */ y31<T, V> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(y31<? super T, ? extends V> y31Var) {
            this.a = y31Var;
        }

        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List list = (List) obj;
            kb.e(list, "list");
            y31<T, V> y31Var = this.a;
            ArrayList arrayList = new ArrayList(g50.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(y31Var.invoke(it.next()));
            }
            return arrayList;
        }
    }

    public static final class c<I, O> implements Function {
        public final /* synthetic */ y31<List<? extends T>, List<V>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(y31<? super List<? extends T>, ? extends List<? extends V>> y31Var) {
            this.a = y31Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // androidx.arch.core.util.Function
        public final Object apply(Object obj) {
            List<? extends T> list = (List) obj;
            y31<List<? extends T>, List<V>> y31Var = this.a;
            kb.e(list, "it");
            return (List) y31Var.invoke(list);
        }
    }

    public PositionalDataSource() {
        super(DataSource.KeyType.POSITIONAL);
    }

    public static final int computeInitialLoadPosition(LoadInitialParams loadInitialParams, int i) {
        return Companion.computeInitialLoadPosition(loadInitialParams, i);
    }

    public static final int computeInitialLoadSize(LoadInitialParams loadInitialParams, int i, int i2) {
        return Companion.computeInitialLoadSize(loadInitialParams, i, i2);
    }

    public static /* synthetic */ void isContiguous$paging_common$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadRange(final LoadRangeParams loadRangeParams, x90<? super DataSource.BaseResult<T>> x90Var) {
        final uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadRange(loadRangeParams, new LoadRangeCallback<T>() { // from class: androidx.paging.PositionalDataSource$loadRange$2$1
            @Override // androidx.paging.PositionalDataSource.LoadRangeCallback
            public void onResult(List<? extends T> list) {
                kb.f(list, "data");
                int i = loadRangeParams.startPosition;
                Integer numValueOf = i == 0 ? null : Integer.valueOf(i);
                if (this.isInvalid()) {
                    uuVar.resumeWith(DataSource.BaseResult.Companion.empty$paging_common());
                } else {
                    uuVar.resumeWith(new DataSource.BaseResult(list, numValueOf, Integer.valueOf(list.size() + loadRangeParams.startPosition), 0, 0, 24, null));
                }
            }
        });
        return uuVar.t();
    }

    @Override // androidx.paging.DataSource
    public boolean isContiguous$paging_common() {
        return this.isContiguous;
    }

    @Override // androidx.paging.DataSource
    public final Object load$paging_common(DataSource.Params<Integer> params, x90<? super DataSource.BaseResult<T>> x90Var) {
        if (params.getType$paging_common() != LoadType.REFRESH) {
            Integer key = params.getKey();
            kb.c(key);
            int iIntValue = key.intValue();
            int pageSize = params.getPageSize();
            if (params.getType$paging_common() == LoadType.PREPEND) {
                pageSize = Math.min(pageSize, iIntValue);
                iIntValue -= pageSize;
            }
            return loadRange(new LoadRangeParams(iIntValue, pageSize), x90Var);
        }
        int initialLoadSize = params.getInitialLoadSize();
        int iMax = 0;
        if (params.getKey() != null) {
            int iIntValue2 = params.getKey().intValue();
            if (params.getPlaceholdersEnabled()) {
                initialLoadSize = Math.max(initialLoadSize / params.getPageSize(), 2) * params.getPageSize();
                iMax = Math.max(0, params.getPageSize() * ((iIntValue2 - (initialLoadSize / 2)) / params.getPageSize()));
            } else {
                iMax = Math.max(0, iIntValue2 - (initialLoadSize / 2));
            }
        }
        return loadInitial$paging_common(new LoadInitialParams(iMax, initialLoadSize, params.getPageSize(), params.getPlaceholdersEnabled()), x90Var);
    }

    @WorkerThread
    public abstract void loadInitial(LoadInitialParams loadInitialParams, LoadInitialCallback<T> loadInitialCallback);

    @VisibleForTesting
    public final Object loadInitial$paging_common(final LoadInitialParams loadInitialParams, x90<? super DataSource.BaseResult<T>> x90Var) {
        final uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        loadInitial(loadInitialParams, new LoadInitialCallback<T>(this) { // from class: androidx.paging.PositionalDataSource$loadInitial$2$1
            public final /* synthetic */ PositionalDataSource<T> this$0;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = this;
            }

            private final void resume(PositionalDataSource.LoadInitialParams loadInitialParams2, DataSource.BaseResult<T> baseResult) {
                if (loadInitialParams2.placeholdersEnabled) {
                    baseResult.validateForInitialTiling$paging_common(loadInitialParams2.pageSize);
                }
                uuVar.resumeWith(baseResult);
            }

            @Override // androidx.paging.PositionalDataSource.LoadInitialCallback
            public void onResult(List<? extends T> list, int i, int i2) {
                kb.f(list, "data");
                if (this.this$0.isInvalid()) {
                    uuVar.resumeWith(DataSource.BaseResult.Companion.empty$paging_common());
                } else {
                    int size = list.size() + i;
                    resume(loadInitialParams, new DataSource.BaseResult<>(list, i == 0 ? null : Integer.valueOf(i), size == i2 ? null : Integer.valueOf(size), i, (i2 - list.size()) - i));
                }
            }

            @Override // androidx.paging.PositionalDataSource.LoadInitialCallback
            public void onResult(List<? extends T> list, int i) {
                kb.f(list, "data");
                if (this.this$0.isInvalid()) {
                    uuVar.resumeWith(DataSource.BaseResult.Companion.empty$paging_common());
                } else {
                    resume(loadInitialParams, new DataSource.BaseResult<>(list, i == 0 ? null : Integer.valueOf(i), Integer.valueOf(list.size() + i), i, Integer.MIN_VALUE));
                }
            }
        });
        return uuVar.t();
    }

    @WorkerThread
    public abstract void loadRange(LoadRangeParams loadRangeParams, LoadRangeCallback<T> loadRangeCallback);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.paging.DataSource
    public final Integer getKeyInternal$paging_common(T t) {
        kb.f(t, "item");
        throw new IllegalStateException("Cannot get key by item in positionalDataSource");
    }

    @Override // androidx.paging.DataSource
    public final <V> PositionalDataSource<V> map(Function<T, V> function) {
        kb.f(function, "function");
        return mapByPage((Function) new a(function));
    }

    @Override // androidx.paging.DataSource
    public final <V> PositionalDataSource<V> mapByPage(Function<List<T>, List<V>> function) {
        kb.f(function, "function");
        return new WrapperPositionalDataSource(this, function);
    }

    @Override // androidx.paging.DataSource
    public final <V> PositionalDataSource<V> map(y31<? super T, ? extends V> y31Var) {
        kb.f(y31Var, "function");
        return mapByPage((Function) new b(y31Var));
    }

    @Override // androidx.paging.DataSource
    public final <V> PositionalDataSource<V> mapByPage(y31<? super List<? extends T>, ? extends List<? extends V>> y31Var) {
        kb.f(y31Var, "function");
        return mapByPage((Function) new c(y31Var));
    }
}
