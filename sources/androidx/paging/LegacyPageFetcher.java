package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PagedList;
import androidx.paging.PagingSource;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.ta0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class LegacyPageFetcher<K, V> {
    private final PagedList.Config config;
    private final AtomicBoolean detached;
    private final ta0 fetchDispatcher;
    private final KeyProvider<K> keyProvider;
    private PagedList.LoadStateManager loadStateManager;
    private final ta0 notifyDispatcher;
    private final PageConsumer<V> pageConsumer;
    private final xa0 pagedListScope;
    private final PagingSource<K, V> source;

    public interface KeyProvider<K> {
        K getNextKey();

        K getPrevKey();
    }

    public interface PageConsumer<V> {
        boolean onPageResult(LoadType loadType, PagingSource.LoadResult.Page<?, V> page);

        void onStateChanged(LoadType loadType, LoadState loadState);
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.PREPEND.ordinal()] = 1;
            iArr[LoadType.APPEND.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @ie0(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1", f = "LegacyPageFetcher.kt", l = {53}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ LegacyPageFetcher<K, V> c;
        public final /* synthetic */ PagingSource.LoadParams<K> d;
        public final /* synthetic */ LoadType e;

        /* JADX INFO: renamed from: androidx.paging.LegacyPageFetcher$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1$1", f = "LegacyPageFetcher.kt", l = {}, m = "invokeSuspend")
        public static final class C0033a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ PagingSource.LoadResult<K, V> a;
            public final /* synthetic */ LegacyPageFetcher<K, V> b;
            public final /* synthetic */ LoadType c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0033a(PagingSource.LoadResult<K, V> loadResult, LegacyPageFetcher<K, V> legacyPageFetcher, LoadType loadType, x90<? super C0033a> x90Var) {
                super(2, x90Var);
                this.a = loadResult;
                this.b = legacyPageFetcher;
                this.c = loadType;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new C0033a(this.a, this.b, this.c, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                C0033a c0033a = (C0033a) create(xa0Var, x90Var);
                jq3 jq3Var = jq3.a;
                c0033a.invokeSuspend(jq3Var);
                return jq3Var;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                PagingSource.LoadResult<K, V> loadResult = this.a;
                if (loadResult instanceof PagingSource.LoadResult.Page) {
                    this.b.onLoadSuccess(this.c, (PagingSource.LoadResult.Page) loadResult);
                } else if (loadResult instanceof PagingSource.LoadResult.Error) {
                    this.b.onLoadError(this.c, ((PagingSource.LoadResult.Error) loadResult).getThrowable());
                } else if (loadResult instanceof PagingSource.LoadResult.Invalid) {
                    this.b.onLoadInvalid();
                }
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LegacyPageFetcher<K, V> legacyPageFetcher, PagingSource.LoadParams<K> loadParams, LoadType loadType, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = legacyPageFetcher;
            this.d = loadParams;
            this.e = loadType;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, this.d, this.e, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            xa0 xa0Var;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                xa0 xa0Var2 = (xa0) this.b;
                PagingSource<K, V> source = this.c.getSource();
                PagingSource.LoadParams<K> loadParams = this.d;
                this.b = xa0Var2;
                this.a = 1;
                Object objLoad = source.load(loadParams, this);
                if (objLoad == ya0Var) {
                    return ya0Var;
                }
                xa0Var = xa0Var2;
                obj = objLoad;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xa0Var = (xa0) this.b;
                jk2.r(obj);
            }
            PagingSource.LoadResult loadResult = (PagingSource.LoadResult) obj;
            if (this.c.getSource().getInvalid()) {
                this.c.detach();
                return jq3.a;
            }
            m80.f(xa0Var, ((LegacyPageFetcher) this.c).notifyDispatcher, 0, new C0033a(loadResult, this.c, this.e, null), 2);
            return jq3.a;
        }
    }

    public LegacyPageFetcher(xa0 xa0Var, PagedList.Config config, PagingSource<K, V> pagingSource, ta0 ta0Var, ta0 ta0Var2, PageConsumer<V> pageConsumer, KeyProvider<K> keyProvider) {
        kb.f(xa0Var, "pagedListScope");
        kb.f(config, "config");
        kb.f(pagingSource, "source");
        kb.f(ta0Var, "notifyDispatcher");
        kb.f(ta0Var2, "fetchDispatcher");
        kb.f(pageConsumer, "pageConsumer");
        kb.f(keyProvider, "keyProvider");
        this.pagedListScope = xa0Var;
        this.config = config;
        this.source = pagingSource;
        this.notifyDispatcher = ta0Var;
        this.fetchDispatcher = ta0Var2;
        this.pageConsumer = pageConsumer;
        this.keyProvider = keyProvider;
        this.detached = new AtomicBoolean(false);
        this.loadStateManager = new PagedList.LoadStateManager(this) { // from class: androidx.paging.LegacyPageFetcher$loadStateManager$1
            public final /* synthetic */ LegacyPageFetcher<K, V> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.PagedList.LoadStateManager
            public void onStateChanged(LoadType loadType, LoadState loadState) {
                kb.f(loadType, "type");
                kb.f(loadState, "state");
                this.this$0.getPageConsumer().onStateChanged(loadType, loadState);
            }
        };
    }

    public static /* synthetic */ void getLoadStateManager$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadError(LoadType loadType, Throwable th) {
        if (isDetached()) {
            return;
        }
        this.loadStateManager.setState(loadType, new LoadState.Error(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadInvalid() {
        this.source.invalidate();
        detach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoadSuccess(LoadType loadType, PagingSource.LoadResult.Page<K, V> page) {
        if (isDetached()) {
            return;
        }
        if (!this.pageConsumer.onPageResult(loadType, page)) {
            this.loadStateManager.setState(loadType, page.getData().isEmpty() ? LoadState.NotLoading.Companion.getComplete$paging_common() : LoadState.NotLoading.Companion.getIncomplete$paging_common());
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()];
        if (i == 1) {
            schedulePrepend();
        } else {
            if (i != 2) {
                throw new IllegalStateException("Can only fetch more during append/prepend");
            }
            scheduleAppend();
        }
    }

    private final void scheduleAppend() {
        K nextKey = this.keyProvider.getNextKey();
        if (nextKey == null) {
            onLoadSuccess(LoadType.APPEND, PagingSource.LoadResult.Page.Companion.empty$paging_common());
            return;
        }
        PagedList.LoadStateManager loadStateManager = this.loadStateManager;
        LoadType loadType = LoadType.APPEND;
        loadStateManager.setState(loadType, LoadState.Loading.INSTANCE);
        PagedList.Config config = this.config;
        scheduleLoad(loadType, new PagingSource.LoadParams.Append(nextKey, config.pageSize, config.enablePlaceholders));
    }

    private final void scheduleLoad(LoadType loadType, PagingSource.LoadParams<K> loadParams) {
        m80.f(this.pagedListScope, this.fetchDispatcher, 0, new a(this, loadParams, loadType, null), 2);
    }

    private final void schedulePrepend() {
        K prevKey = this.keyProvider.getPrevKey();
        if (prevKey == null) {
            onLoadSuccess(LoadType.PREPEND, PagingSource.LoadResult.Page.Companion.empty$paging_common());
            return;
        }
        PagedList.LoadStateManager loadStateManager = this.loadStateManager;
        LoadType loadType = LoadType.PREPEND;
        loadStateManager.setState(loadType, LoadState.Loading.INSTANCE);
        PagedList.Config config = this.config;
        scheduleLoad(loadType, new PagingSource.LoadParams.Prepend(prevKey, config.pageSize, config.enablePlaceholders));
    }

    public final void detach() {
        this.detached.set(true);
    }

    public final PagedList.Config getConfig() {
        return this.config;
    }

    public final PagedList.LoadStateManager getLoadStateManager() {
        return this.loadStateManager;
    }

    public final PageConsumer<V> getPageConsumer() {
        return this.pageConsumer;
    }

    public final PagingSource<K, V> getSource() {
        return this.source;
    }

    public final boolean isDetached() {
        return this.detached.get();
    }

    public final void retry() {
        if (this.loadStateManager.getStartState() instanceof LoadState.Error) {
            schedulePrepend();
        }
        if (this.loadStateManager.getEndState() instanceof LoadState.Error) {
            scheduleAppend();
        }
    }

    public final void setLoadStateManager(PagedList.LoadStateManager loadStateManager) {
        kb.f(loadStateManager, "<set-?>");
        this.loadStateManager = loadStateManager;
    }

    public final void tryScheduleAppend() {
        LoadState endState = this.loadStateManager.getEndState();
        if (!(endState instanceof LoadState.NotLoading) || endState.getEndOfPaginationReached()) {
            return;
        }
        scheduleAppend();
    }

    public final void trySchedulePrepend() {
        LoadState startState = this.loadStateManager.getStartState();
        if (!(startState instanceof LoadState.NotLoading) || startState.getEndOfPaginationReached()) {
            return;
        }
        schedulePrepend();
    }
}
