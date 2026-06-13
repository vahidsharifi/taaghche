package androidx.paging;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.paging.DataSource;
import androidx.paging.LoadState;
import androidx.paging.PagedList;
import defpackage.a11;
import defpackage.ai;
import defpackage.bb2;
import defpackage.fb2;
import defpackage.fp1;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.su;
import defpackage.ta0;
import defpackage.um1;
import defpackage.v13;
import defpackage.v61;
import defpackage.vl0;
import defpackage.vu;
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xa2;
import defpackage.xh3;
import defpackage.ya2;
import defpackage.z13;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class RxPagedListBuilder<Key, Value> {
    private PagedList.BoundaryCallback<Value> boundaryCallback;
    private final PagedList.Config config;
    private final DataSource.Factory<Key, Value> dataSourceFactory;
    private z13 fetchDispatcher;
    private v13 fetchScheduler;
    private Key initialLoadKey;
    private z13 notifyDispatcher;
    private v13 notifyScheduler;
    private final w31<PagingSource<Key, Value>> pagingSourceFactory;

    public static final class PagingObservableOnSubscribe<Key, Value> implements fb2<PagedList<Value>>, su {
        private final PagedList.BoundaryCallback<Value> boundaryCallback;
        private final w31<jq3> callback;
        private final PagedList.Config config;
        private PagedList<Value> currentData;
        private um1 currentJob;
        private bb2<PagedList<Value>> emitter;
        private final ta0 fetchDispatcher;
        private boolean firstSubscribe;
        private final ta0 notifyDispatcher;
        private final w31<PagingSource<Key, Value>> pagingSourceFactory;
        private final Runnable refreshRetryCallback;

        public static final class a extends fp1 implements w31<jq3> {
            public final /* synthetic */ PagingObservableOnSubscribe<Key, Value> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagingObservableOnSubscribe<Key, Value> pagingObservableOnSubscribe) {
                super(0);
                this.a = pagingObservableOnSubscribe;
            }

            @Override // defpackage.w31
            public final jq3 invoke() {
                this.a.invalidate(true);
                return jq3.a;
            }
        }

        @ie0(c = "androidx.paging.RxPagedListBuilder$PagingObservableOnSubscribe$invalidate$1", f = "RxPagedListBuilder.kt", l = {399, 406}, m = "invokeSuspend")
        public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public PagingSource a;
            public Object b;
            public int c;
            public final /* synthetic */ PagingObservableOnSubscribe<Key, Value> d;

            @ie0(c = "androidx.paging.RxPagedListBuilder$PagingObservableOnSubscribe$invalidate$1$1", f = "RxPagedListBuilder.kt", l = {}, m = "invokeSuspend")
            public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
                public final /* synthetic */ PagingObservableOnSubscribe<Key, Value> a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagingObservableOnSubscribe<Key, Value> pagingObservableOnSubscribe, x90<? super a> x90Var) {
                    super(2, x90Var);
                    this.a = pagingObservableOnSubscribe;
                }

                @Override // defpackage.zi
                public final x90<jq3> create(Object obj, x90<?> x90Var) {
                    return new a(this.a, x90Var);
                }

                @Override // defpackage.m41
                /* JADX INFO: renamed from: invoke */
                public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                    a aVar = (a) create(xa0Var, x90Var);
                    jq3 jq3Var = jq3.a;
                    aVar.invokeSuspend(jq3Var);
                    return jq3Var;
                }

                @Override // defpackage.zi
                public final Object invokeSuspend(Object obj) throws Throwable {
                    jk2.r(obj);
                    ((PagingObservableOnSubscribe) this.a).currentData.setInitialLoadState(LoadType.REFRESH, LoadState.Loading.INSTANCE);
                    return jq3.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PagingObservableOnSubscribe<Key, Value> pagingObservableOnSubscribe, x90<? super b> x90Var) {
                super(2, x90Var);
                this.d = pagingObservableOnSubscribe;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new b(this.d, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
            @Override // defpackage.zi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 290
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RxPagedListBuilder.PagingObservableOnSubscribe.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public static final class c implements Runnable {
            public final /* synthetic */ PagingObservableOnSubscribe<Key, Value> a;

            public c(PagingObservableOnSubscribe<Key, Value> pagingObservableOnSubscribe) {
                this.a = pagingObservableOnSubscribe;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.invalidate(true);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PagingObservableOnSubscribe(Key key, PagedList.Config config, PagedList.BoundaryCallback<Value> boundaryCallback, w31<? extends PagingSource<Key, Value>> w31Var, ta0 ta0Var, ta0 ta0Var2) {
            kb.f(config, "config");
            kb.f(w31Var, "pagingSourceFactory");
            kb.f(ta0Var, "notifyDispatcher");
            kb.f(ta0Var2, "fetchDispatcher");
            this.config = config;
            this.boundaryCallback = boundaryCallback;
            this.pagingSourceFactory = w31Var;
            this.notifyDispatcher = ta0Var;
            this.fetchDispatcher = ta0Var2;
            this.firstSubscribe = true;
            this.callback = new a(this);
            c cVar = new c(this);
            this.refreshRetryCallback = cVar;
            InitialPagedList initialPagedList = new InitialPagedList(v61.a, ta0Var, ta0Var2, config, key);
            this.currentData = initialPagedList;
            initialPagedList.setRetryCallback(cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void invalidate(boolean z) {
            um1 um1Var = this.currentJob;
            if (um1Var == null || z) {
                if (um1Var != null) {
                    um1Var.a(null);
                }
                this.currentJob = m80.f(v61.a, this.fetchDispatcher, 0, new b(this, null), 2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onItemUpdate(PagedList<Value> pagedList, PagedList<Value> pagedList2) {
            pagedList.setRetryCallback(null);
            pagedList2.setRetryCallback(this.refreshRetryCallback);
        }

        @Override // defpackage.su
        public void cancel() {
            this.currentData.getPagingSource().unregisterInvalidatedCallback(this.callback);
        }

        @Override // defpackage.fb2
        public void subscribe(bb2<PagedList<Value>> bb2Var) {
            kb.f(bb2Var, "emitter");
            this.emitter = bb2Var;
            ya2.a aVar = (ya2.a) bb2Var;
            vl0.d(aVar, new vu(this));
            if (this.firstSubscribe) {
                aVar.b(this.currentData);
                this.firstSubscribe = false;
            }
            invalidate(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RxPagedListBuilder(w31<? extends PagingSource<Key, Value>> w31Var, PagedList.Config config) {
        kb.f(w31Var, "pagingSourceFactory");
        kb.f(config, "config");
        this.pagingSourceFactory = w31Var;
        this.dataSourceFactory = null;
        this.config = config;
    }

    private static /* synthetic */ void getBoundaryCallback$annotations() {
    }

    private static /* synthetic */ void getConfig$annotations() {
    }

    public final a11<PagedList<Value>> buildFlowable(ai aiVar) {
        kb.f(aiVar, "backpressureStrategy");
        return buildObservable().j(aiVar);
    }

    public final xa2<PagedList<Value>> buildObservable() {
        v13 scheduledExecutor = this.notifyScheduler;
        if (scheduledExecutor == null) {
            Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
            kb.e(mainThreadExecutor, "getMainThreadExecutor()");
            scheduledExecutor = new ScheduledExecutor(mainThreadExecutor);
        }
        z13 z13Var = this.notifyDispatcher;
        if (z13Var == null) {
            z13Var = new z13(scheduledExecutor);
        }
        z13 z13Var2 = z13Var;
        v13 scheduledExecutor2 = this.fetchScheduler;
        if (scheduledExecutor2 == null) {
            Executor iOThreadExecutor = ArchTaskExecutor.getIOThreadExecutor();
            kb.e(iOThreadExecutor, "getIOThreadExecutor()");
            scheduledExecutor2 = new ScheduledExecutor(iOThreadExecutor);
        }
        z13 z13Var3 = this.fetchDispatcher;
        if (z13Var3 == null) {
            z13Var3 = new z13(scheduledExecutor2);
        }
        z13 z13Var4 = z13Var3;
        w31<PagingSource<Key, Value>> w31VarAsPagingSourceFactory = this.pagingSourceFactory;
        if (w31VarAsPagingSourceFactory == null) {
            DataSource.Factory<Key, Value> factory = this.dataSourceFactory;
            w31VarAsPagingSourceFactory = factory == null ? null : factory.asPagingSourceFactory(z13Var4);
        }
        w31<PagingSource<Key, Value>> w31Var = w31VarAsPagingSourceFactory;
        if (w31Var != null) {
            return xa2.c(new PagingObservableOnSubscribe(this.initialLoadKey, this.config, this.boundaryCallback, w31Var, z13Var2, z13Var4)).d(scheduledExecutor).h(scheduledExecutor2);
        }
        throw new IllegalStateException("RxPagedList cannot be built without a PagingSourceFactory or DataSource.Factory".toString());
    }

    public final RxPagedListBuilder<Key, Value> setBoundaryCallback(PagedList.BoundaryCallback<Value> boundaryCallback) {
        this.boundaryCallback = boundaryCallback;
        return this;
    }

    public final RxPagedListBuilder<Key, Value> setFetchScheduler(v13 v13Var) {
        kb.f(v13Var, "scheduler");
        this.fetchScheduler = v13Var;
        this.fetchDispatcher = new z13(v13Var);
        return this;
    }

    public final RxPagedListBuilder<Key, Value> setInitialLoadKey(Key key) {
        this.initialLoadKey = key;
        return this;
    }

    public final RxPagedListBuilder<Key, Value> setNotifyScheduler(v13 v13Var) {
        kb.f(v13Var, "scheduler");
        this.notifyScheduler = v13Var;
        this.notifyDispatcher = new z13(v13Var);
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RxPagedListBuilder(w31<? extends PagingSource<Key, Value>> w31Var, int i) {
        this(w31Var, new PagedList.Config.Builder().setPageSize(i).build());
        kb.f(w31Var, "pagingSourceFactory");
    }

    public RxPagedListBuilder(DataSource.Factory<Key, Value> factory, PagedList.Config config) {
        kb.f(factory, "dataSourceFactory");
        kb.f(config, "config");
        this.pagingSourceFactory = null;
        this.dataSourceFactory = factory;
        this.config = config;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RxPagedListBuilder(DataSource.Factory<Key, Value> factory, int i) {
        this(factory, new PagedList.Config.Builder().setPageSize(i).build());
        kb.f(factory, "dataSourceFactory");
    }
}
