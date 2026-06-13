package androidx.paging;

import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.paging.LoadState;
import androidx.paging.PagingSource;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ah0;
import defpackage.fi0;
import defpackage.fp1;
import defpackage.i50;
import defpackage.ie0;
import defpackage.j50;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.l80;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.p12;
import defpackage.ql0;
import defpackage.ta0;
import defpackage.v61;
import defpackage.wc0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.y31;
import defpackage.ya0;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public abstract class PagedList<T> extends AbstractList<T> {
    public static final Companion Companion = new Companion(null);
    private final List<WeakReference<Callback>> callbacks;
    private final Config config;
    private final xa0 coroutineScope;
    private final List<WeakReference<m41<LoadType, LoadState, jq3>>> loadStateListeners;
    private final ta0 notifyDispatcher;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private final PagingSource<?, T> pagingSource;
    private Runnable refreshRetryCallback;
    private final int requiredRemainder;
    private final PagedStorage<T> storage;

    @MainThread
    public static abstract class BoundaryCallback<T> {
        public void onItemAtEndLoaded(T t) {
            kb.f(t, "itemAtEnd");
        }

        public void onItemAtFrontLoaded(T t) {
            kb.f(t, "itemAtFront");
        }

        public void onZeroItemsLoaded() {
        }
    }

    public static abstract class Callback {
        public abstract void onChanged(int i, int i2);

        public abstract void onInserted(int i, int i2);

        public abstract void onRemoved(int i, int i2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class Companion {

        /* JADX INFO: Add missing generic type declarations: [K] */
        @ie0(c = "androidx.paging.PagedList$Companion$create$resolvedInitialPage$1", f = "PagedList.kt", l = {184}, m = "invokeSuspend")
        public static final class a<K> extends xh3 implements m41<xa0, x90<? super PagingSource.LoadResult.Page<K, T>>, Object> {
            public int a;
            public final /* synthetic */ PagingSource<K, T> b;
            public final /* synthetic */ PagingSource.LoadParams.Refresh<K> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagingSource<K, T> pagingSource, PagingSource.LoadParams.Refresh<K> refresh, x90<? super a> x90Var) {
                super(2, x90Var);
                this.b = pagingSource;
                this.c = refresh;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new a(this.b, this.c, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, Object obj) {
                return ((a) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    jk2.r(obj);
                    PagingSource<K, T> pagingSource = this.b;
                    PagingSource.LoadParams.Refresh<K> refresh = this.c;
                    this.a = 1;
                    obj = pagingSource.load(refresh, this);
                    if (obj == ya0Var) {
                        return ya0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jk2.r(obj);
                }
                PagingSource.LoadResult loadResult = (PagingSource.LoadResult) obj;
                if (loadResult instanceof PagingSource.LoadResult.Page) {
                    return (PagingSource.LoadResult.Page) loadResult;
                }
                if (loadResult instanceof PagingSource.LoadResult.Error) {
                    throw ((PagingSource.LoadResult.Error) loadResult).getThrowable();
                }
                if (loadResult instanceof PagingSource.LoadResult.Invalid) {
                    throw new IllegalStateException("Failed to create PagedList. The provided PagingSource returned LoadResult.Invalid, but a LoadResult.Page was expected. To use a PagingSource which supports invalidation, use a PagedList builder that accepts a factory method for PagingSource or DataSource.Factory, such as LivePagedList.");
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final <K, T> PagedList<T> create(PagingSource<K, T> pagingSource, PagingSource.LoadResult.Page<K, T> page, xa0 xa0Var, ta0 ta0Var, ta0 ta0Var2, BoundaryCallback<T> boundaryCallback, Config config, K k) {
            kb.f(pagingSource, "pagingSource");
            kb.f(xa0Var, "coroutineScope");
            kb.f(ta0Var, "notifyDispatcher");
            kb.f(ta0Var2, "fetchDispatcher");
            kb.f(config, "config");
            return new ContiguousPagedList(pagingSource, xa0Var, ta0Var, ta0Var2, boundaryCallback, config, page == null ? (PagingSource.LoadResult.Page) m80.i(new a(pagingSource, new PagingSource.LoadParams.Refresh(k, config.initialLoadSizeHint, config.enablePlaceholders), null)) : page, k);
        }

        public final void dispatchNaiveUpdatesSinceSnapshot$paging_common(int i, int i2, Callback callback) {
            kb.f(callback, "callback");
            if (i2 < i) {
                if (i2 > 0) {
                    callback.onChanged(0, i2);
                }
                int i3 = i - i2;
                if (i3 > 0) {
                    callback.onInserted(i2, i3);
                    return;
                }
                return;
            }
            if (i > 0) {
                callback.onChanged(0, i);
            }
            int i4 = i2 - i;
            if (i4 != 0) {
                callback.onRemoved(i, i4);
            }
        }
    }

    public static final class Config {
        public static final Companion Companion = new Companion(null);
        public static final int MAX_SIZE_UNBOUNDED = Integer.MAX_VALUE;
        public final boolean enablePlaceholders;
        public final int initialLoadSizeHint;
        public final int maxSize;
        public final int pageSize;
        public final int prefetchDistance;

        public static final class Builder {
            public static final Companion Companion = new Companion(null);
            public static final int DEFAULT_INITIAL_PAGE_MULTIPLIER = 3;
            private int pageSize = -1;
            private int prefetchDistance = -1;
            private int initialLoadSizeHint = -1;
            private boolean enablePlaceholders = true;
            private int maxSize = Integer.MAX_VALUE;

            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(ah0 ah0Var) {
                    this();
                }
            }

            public final Config build() {
                if (this.prefetchDistance < 0) {
                    this.prefetchDistance = this.pageSize;
                }
                if (this.initialLoadSizeHint < 0) {
                    this.initialLoadSizeHint = this.pageSize * 3;
                }
                if (!this.enablePlaceholders && this.prefetchDistance == 0) {
                    throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
                }
                int i = this.maxSize;
                if (i != Integer.MAX_VALUE) {
                    if (i < (this.prefetchDistance * 2) + this.pageSize) {
                        StringBuilder sbA = p12.a("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=");
                        sbA.append(this.pageSize);
                        sbA.append(", prefetchDist=");
                        sbA.append(this.prefetchDistance);
                        sbA.append(", maxSize=");
                        sbA.append(this.maxSize);
                        throw new IllegalArgumentException(sbA.toString());
                    }
                }
                return new Config(this.pageSize, this.prefetchDistance, this.enablePlaceholders, this.initialLoadSizeHint, this.maxSize);
            }

            public final Builder setEnablePlaceholders(boolean z) {
                this.enablePlaceholders = z;
                return this;
            }

            public final Builder setInitialLoadSizeHint(@IntRange(from = 1) int i) {
                this.initialLoadSizeHint = i;
                return this;
            }

            public final Builder setMaxSize(@IntRange(from = 2) int i) {
                this.maxSize = i;
                return this;
            }

            public final Builder setPageSize(@IntRange(from = 1) int i) {
                if (i < 1) {
                    throw new IllegalArgumentException("Page size must be a positive number");
                }
                this.pageSize = i;
                return this;
            }

            public final Builder setPrefetchDistance(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
                this.prefetchDistance = i;
                return this;
            }
        }

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(ah0 ah0Var) {
                this();
            }

            public static /* synthetic */ void getMAX_SIZE_UNBOUNDED$annotations() {
            }
        }

        public Config(int i, int i2, boolean z, int i3, int i4) {
            this.pageSize = i;
            this.prefetchDistance = i2;
            this.enablePlaceholders = z;
            this.initialLoadSizeHint = i3;
            this.maxSize = i4;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static abstract class LoadStateManager {
        private LoadState endState;
        private LoadState refreshState;
        private LoadState startState;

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

        public LoadStateManager() {
            LoadState.NotLoading.Companion companion = LoadState.NotLoading.Companion;
            this.refreshState = companion.getIncomplete$paging_common();
            this.startState = companion.getIncomplete$paging_common();
            this.endState = companion.getIncomplete$paging_common();
        }

        public final void dispatchCurrentLoadState(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
            kb.f(m41Var, "callback");
            m41Var.mo4invoke(LoadType.REFRESH, this.refreshState);
            m41Var.mo4invoke(LoadType.PREPEND, this.startState);
            m41Var.mo4invoke(LoadType.APPEND, this.endState);
        }

        public final LoadState getEndState() {
            return this.endState;
        }

        public final LoadState getRefreshState() {
            return this.refreshState;
        }

        public final LoadState getStartState() {
            return this.startState;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public abstract void onStateChanged(LoadType loadType, LoadState loadState);

        public final void setEndState(LoadState loadState) {
            kb.f(loadState, "<set-?>");
            this.endState = loadState;
        }

        public final void setRefreshState(LoadState loadState) {
            kb.f(loadState, "<set-?>");
            this.refreshState = loadState;
        }

        public final void setStartState(LoadState loadState) {
            kb.f(loadState, "<set-?>");
            this.startState = loadState;
        }

        public final void setState(LoadType loadType, LoadState loadState) {
            kb.f(loadType, "type");
            kb.f(loadState, "state");
            int i = WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (kb.a(this.endState, loadState)) {
                            return;
                        } else {
                            this.endState = loadState;
                        }
                    }
                } else if (kb.a(this.startState, loadState)) {
                    return;
                } else {
                    this.startState = loadState;
                }
            } else if (kb.a(this.refreshState, loadState)) {
                return;
            } else {
                this.refreshState = loadState;
            }
            onStateChanged(loadType, loadState);
        }
    }

    public static final class a extends fp1 implements y31<WeakReference<Callback>, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final Boolean invoke(WeakReference<Callback> weakReference) {
            WeakReference<Callback> weakReference2 = weakReference;
            kb.f(weakReference2, "it");
            return Boolean.valueOf(weakReference2.get() == null);
        }
    }

    public static final class b extends fp1 implements y31<WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>>, Boolean> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.y31
        public final Boolean invoke(WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>> weakReference) {
            WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>> weakReference2 = weakReference;
            kb.f(weakReference2, "it");
            return Boolean.valueOf(weakReference2.get() == null);
        }
    }

    @ie0(c = "androidx.paging.PagedList$dispatchStateChangeAsync$1", f = "PagedList.kt", l = {}, m = "invokeSuspend")
    public static final class c extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public final /* synthetic */ PagedList<T> a;
        public final /* synthetic */ LoadType b;
        public final /* synthetic */ LoadState c;

        public static final class a extends fp1 implements y31<WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>>, Boolean> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.y31
            public final Boolean invoke(WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>> weakReference) {
                WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>> weakReference2 = weakReference;
                kb.f(weakReference2, "it");
                return Boolean.valueOf(weakReference2.get() == null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PagedList<T> pagedList, LoadType loadType, LoadState loadState, x90<? super c> x90Var) {
            super(2, x90Var);
            this.a = pagedList;
            this.b = loadType;
            this.c = loadState;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new c(this.a, this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
            c cVar = (c) create(xa0Var, x90Var);
            jq3 jq3Var = jq3.a;
            cVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            i50.u(((PagedList) this.a).loadStateListeners, a.a);
            List list = ((PagedList) this.a).loadStateListeners;
            LoadType loadType = this.b;
            LoadState loadState = this.c;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m41 m41Var = (m41) ((WeakReference) it.next()).get();
                if (m41Var != null) {
                    m41Var.mo4invoke(loadType, loadState);
                }
            }
            return jq3.a;
        }
    }

    public static final class d extends fp1 implements y31<WeakReference<Callback>, Boolean> {
        public final /* synthetic */ Callback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Callback callback) {
            super(1);
            this.a = callback;
        }

        @Override // defpackage.y31
        public final Boolean invoke(WeakReference<Callback> weakReference) {
            WeakReference<Callback> weakReference2 = weakReference;
            kb.f(weakReference2, "it");
            return Boolean.valueOf(weakReference2.get() == null || weakReference2.get() == this.a);
        }
    }

    public static final class e extends fp1 implements y31<WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>>, Boolean> {
        public final /* synthetic */ m41<LoadType, LoadState, jq3> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
            super(1);
            this.a = m41Var;
        }

        @Override // defpackage.y31
        public final Boolean invoke(WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>> weakReference) {
            WeakReference<m41<? super LoadType, ? super LoadState, ? extends jq3>> weakReference2 = weakReference;
            kb.f(weakReference2, "it");
            return Boolean.valueOf(weakReference2.get() == null || weakReference2.get() == this.a);
        }
    }

    public PagedList(PagingSource<?, T> pagingSource, xa0 xa0Var, ta0 ta0Var, PagedStorage<T> pagedStorage, Config config) {
        kb.f(pagingSource, "pagingSource");
        kb.f(xa0Var, "coroutineScope");
        kb.f(ta0Var, "notifyDispatcher");
        kb.f(pagedStorage, "storage");
        kb.f(config, "config");
        this.pagingSource = pagingSource;
        this.coroutineScope = xa0Var;
        this.notifyDispatcher = ta0Var;
        this.storage = pagedStorage;
        this.config = config;
        this.requiredRemainder = (config.prefetchDistance * 2) + config.pageSize;
        this.callbacks = new ArrayList();
        this.loadStateListeners = new ArrayList();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <K, T> PagedList<T> create(PagingSource<K, T> pagingSource, PagingSource.LoadResult.Page<K, T> page, xa0 xa0Var, ta0 ta0Var, ta0 ta0Var2, BoundaryCallback<T> boundaryCallback, Config config, K k) {
        return Companion.create(pagingSource, page, xa0Var, ta0Var, ta0Var2, boundaryCallback, config, k);
    }

    public static /* synthetic */ void getDataSource$annotations() {
    }

    public final void addWeakCallback(List<? extends T> list, Callback callback) {
        kb.f(callback, "callback");
        if (list != null && list != this) {
            Companion.dispatchNaiveUpdatesSinceSnapshot$paging_common(size(), list.size(), callback);
        }
        addWeakCallback(callback);
    }

    public final void addWeakLoadStateListener(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        i50.u(this.loadStateListeners, b.a);
        this.loadStateListeners.add(new WeakReference<>(m41Var));
        dispatchCurrentLoadState(m41Var);
    }

    public abstract void detach();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public abstract void dispatchCurrentLoadState(m41<? super LoadType, ? super LoadState, jq3> m41Var);

    public final void dispatchStateChangeAsync$paging_common(LoadType loadType, LoadState loadState) {
        kb.f(loadType, "type");
        kb.f(loadState, "state");
        m80.f(this.coroutineScope, this.notifyDispatcher, 0, new c(this, loadType, loadState, null), 2);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.storage.get(i);
    }

    public final Config getConfig() {
        return this.config;
    }

    public final xa0 getCoroutineScope$paging_common() {
        return this.coroutineScope;
    }

    public final DataSource<?, T> getDataSource() {
        PagingSource<?, T> pagingSource = getPagingSource();
        if (pagingSource instanceof LegacyPagingSource) {
            return ((LegacyPagingSource) pagingSource).getDataSource$paging_common();
        }
        StringBuilder sbA = p12.a("Attempt to access dataSource on a PagedList that was instantiated with a ");
        sbA.append((Object) pagingSource.getClass().getSimpleName());
        sbA.append(" instead of a DataSource");
        throw new IllegalStateException(sbA.toString());
    }

    public abstract Object getLastKey();

    public final int getLoadedCount() {
        return this.storage.getStorageCount();
    }

    public final ta0 getNotifyDispatcher$paging_common() {
        return this.notifyDispatcher;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final NullPaddedList<T> getNullPaddedList() {
        return this.storage;
    }

    public PagingSource<?, T> getPagingSource() {
        return this.pagingSource;
    }

    public final int getPositionOffset() {
        return this.storage.getPositionOffset();
    }

    public final Runnable getRefreshRetryCallback$paging_common() {
        return this.refreshRetryCallback;
    }

    public final int getRequiredRemainder$paging_common() {
        return this.requiredRemainder;
    }

    public int getSize() {
        return this.storage.size();
    }

    public final PagedStorage<T> getStorage$paging_common() {
        return this.storage;
    }

    public abstract boolean isDetached();

    public boolean isImmutable() {
        return isDetached();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final int lastLoad() {
        return this.storage.getLastLoadAroundIndex();
    }

    public final void loadAround(int i) {
        if (i < 0 || i >= size()) {
            StringBuilder sbE = wc0.e("Index: ", i, ", Size: ");
            sbE.append(size());
            throw new IndexOutOfBoundsException(sbE.toString());
        }
        this.storage.setLastLoadAroundIndex(i);
        loadAroundInternal(i);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public abstract void loadAroundInternal(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void notifyChanged(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        Iterator<T> it = j50.C(this.callbacks).iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.onChanged(i, i2);
            }
        }
    }

    public final void notifyInserted$paging_common(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        Iterator<T> it = j50.C(this.callbacks).iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.onInserted(i, i2);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void notifyRemoved(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        Iterator<T> it = j50.C(this.callbacks).iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.onRemoved(i, i2);
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    public final void removeWeakCallback(Callback callback) {
        kb.f(callback, "callback");
        i50.u(this.callbacks, new d(callback));
    }

    public final void removeWeakLoadStateListener(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        i50.u(this.loadStateListeners, new e(m41Var));
    }

    public void retry() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setInitialLoadState(LoadType loadType, LoadState loadState) {
        kb.f(loadType, "loadType");
        kb.f(loadState, "loadState");
    }

    public final void setRefreshRetryCallback$paging_common(Runnable runnable) {
        this.refreshRetryCallback = runnable;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void setRetryCallback(Runnable runnable) {
        this.refreshRetryCallback = runnable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public final List<T> snapshot() {
        return isImmutable() ? this : new SnapshotPagedList(this);
    }

    public final void addWeakCallback(Callback callback) {
        kb.f(callback, "callback");
        i50.u(this.callbacks, a.a);
        this.callbacks.add(new WeakReference<>(callback));
    }

    public static final class Builder<Key, Value> {
        private BoundaryCallback<Value> boundaryCallback;
        private final Config config;
        private xa0 coroutineScope;
        private DataSource<Key, Value> dataSource;
        private ta0 fetchDispatcher;
        private Key initialKey;
        private final PagingSource.LoadResult.Page<Key, Value> initialPage;
        private ta0 notifyDispatcher;
        private final PagingSource<Key, Value> pagingSource;

        public Builder(DataSource<Key, Value> dataSource, Config config) {
            kb.f(dataSource, "dataSource");
            kb.f(config, "config");
            this.coroutineScope = v61.a;
            this.pagingSource = null;
            this.dataSource = dataSource;
            this.initialPage = null;
            this.config = config;
        }

        private static /* synthetic */ void getCoroutineScope$annotations() {
        }

        public final PagedList<Value> build() {
            PagingSource<Key, Value> legacyPagingSource;
            ta0 ta0Var = this.fetchDispatcher;
            if (ta0Var == null) {
                ta0Var = ql0.c;
            }
            ta0 ta0Var2 = ta0Var;
            PagingSource<Key, Value> pagingSource = this.pagingSource;
            if (pagingSource != null) {
                legacyPagingSource = pagingSource;
            } else {
                DataSource<Key, Value> dataSource = this.dataSource;
                if (dataSource == null) {
                    pagingSource = null;
                    legacyPagingSource = pagingSource;
                } else {
                    legacyPagingSource = new LegacyPagingSource(ta0Var2, dataSource);
                }
            }
            if (legacyPagingSource instanceof LegacyPagingSource) {
                ((LegacyPagingSource) legacyPagingSource).setPageSize(this.config.pageSize);
            }
            if (!(legacyPagingSource != null)) {
                throw new IllegalStateException("PagedList cannot be built without a PagingSource or DataSource".toString());
            }
            Companion companion = PagedList.Companion;
            PagingSource.LoadResult.Page<Key, Value> page = this.initialPage;
            xa0 xa0Var = this.coroutineScope;
            ta0 ta0VarN = this.notifyDispatcher;
            if (ta0VarN == null) {
                fi0 fi0Var = ql0.a;
                ta0VarN = lz1.a.N();
            }
            return companion.create(legacyPagingSource, page, xa0Var, ta0VarN, ta0Var2, this.boundaryCallback, this.config, this.initialKey);
        }

        public final Builder<Key, Value> setBoundaryCallback(BoundaryCallback<Value> boundaryCallback) {
            this.boundaryCallback = boundaryCallback;
            return this;
        }

        public final Builder<Key, Value> setCoroutineScope(xa0 xa0Var) {
            kb.f(xa0Var, "coroutineScope");
            this.coroutineScope = xa0Var;
            return this;
        }

        public final Builder<Key, Value> setFetchDispatcher(ta0 ta0Var) {
            kb.f(ta0Var, "fetchDispatcher");
            this.fetchDispatcher = ta0Var;
            return this;
        }

        public final Builder<Key, Value> setFetchExecutor(Executor executor) {
            kb.f(executor, "fetchExecutor");
            this.fetchDispatcher = l80.l(executor);
            return this;
        }

        public final Builder<Key, Value> setInitialKey(Key key) {
            this.initialKey = key;
            return this;
        }

        public final Builder<Key, Value> setNotifyDispatcher(ta0 ta0Var) {
            kb.f(ta0Var, "notifyDispatcher");
            this.notifyDispatcher = ta0Var;
            return this;
        }

        public final Builder<Key, Value> setNotifyExecutor(Executor executor) {
            kb.f(executor, "notifyExecutor");
            this.notifyDispatcher = l80.l(executor);
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(DataSource<Key, Value> dataSource, int i) {
            this(dataSource, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null));
            kb.f(dataSource, "dataSource");
        }

        public Builder(PagingSource<Key, Value> pagingSource, PagingSource.LoadResult.Page<Key, Value> page, Config config) {
            kb.f(pagingSource, "pagingSource");
            kb.f(page, "initialPage");
            kb.f(config, "config");
            this.coroutineScope = v61.a;
            this.pagingSource = pagingSource;
            this.dataSource = null;
            this.initialPage = page;
            this.config = config;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(PagingSource<Key, Value> pagingSource, PagingSource.LoadResult.Page<Key, Value> page, int i) {
            this(pagingSource, page, PagedListConfigKt.Config$default(i, 0, false, 0, 0, 30, null));
            kb.f(pagingSource, "pagingSource");
            kb.f(page, "initialPage");
        }
    }
}
