package androidx.paging;

import androidx.lifecycle.LiveData;
import androidx.paging.LoadState;
import androidx.paging.PagedList;
import defpackage.fp1;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.ta0;
import defpackage.um1;
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;

/* JADX INFO: loaded from: classes.dex */
public final class LivePagedList<Key, Value> extends LiveData<PagedList<Value>> {
    private final PagedList.BoundaryCallback<Value> boundaryCallback;
    private final w31<jq3> callback;
    private final PagedList.Config config;
    private final xa0 coroutineScope;
    private PagedList<Value> currentData;
    private um1 currentJob;
    private final ta0 fetchDispatcher;
    private final ta0 notifyDispatcher;
    private final w31<PagingSource<Key, Value>> pagingSourceFactory;
    private final Runnable refreshRetryCallback;

    public static final class a extends fp1 implements w31<jq3> {
        public final /* synthetic */ LivePagedList<Key, Value> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LivePagedList<Key, Value> livePagedList) {
            super(0);
            this.a = livePagedList;
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            this.a.invalidate(true);
            return jq3.a;
        }
    }

    @ie0(c = "androidx.paging.LivePagedList$invalidate$1", f = "LivePagedList.kt", l = {82, 90}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public PagingSource a;
        public Object b;
        public int c;
        public final /* synthetic */ LivePagedList<Key, Value> d;

        @ie0(c = "androidx.paging.LivePagedList$invalidate$1$1", f = "LivePagedList.kt", l = {}, m = "invokeSuspend")
        public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ LivePagedList<Key, Value> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LivePagedList<Key, Value> livePagedList, x90<? super a> x90Var) {
                super(2, x90Var);
                this.a = livePagedList;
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
                ((LivePagedList) this.a).currentData.setInitialLoadState(LoadType.REFRESH, LoadState.Loading.INSTANCE);
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LivePagedList<Key, Value> livePagedList, x90<? super b> x90Var) {
            super(2, x90Var);
            this.d = livePagedList;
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

        /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 277
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.LivePagedList.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class c implements Runnable {
        public final /* synthetic */ LivePagedList<Key, Value> a;

        public c(LivePagedList<Key, Value> livePagedList) {
            this.a = livePagedList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invalidate(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LivePagedList(xa0 xa0Var, Key key, PagedList.Config config, PagedList.BoundaryCallback<Value> boundaryCallback, w31<? extends PagingSource<Key, Value>> w31Var, ta0 ta0Var, ta0 ta0Var2) {
        super(new InitialPagedList(xa0Var, ta0Var, ta0Var2, config, key));
        kb.f(xa0Var, "coroutineScope");
        kb.f(config, "config");
        kb.f(w31Var, "pagingSourceFactory");
        kb.f(ta0Var, "notifyDispatcher");
        kb.f(ta0Var2, "fetchDispatcher");
        this.coroutineScope = xa0Var;
        this.config = config;
        this.boundaryCallback = boundaryCallback;
        this.pagingSourceFactory = w31Var;
        this.notifyDispatcher = ta0Var;
        this.fetchDispatcher = ta0Var2;
        this.callback = new a(this);
        c cVar = new c(this);
        this.refreshRetryCallback = cVar;
        PagedList<Value> value = getValue();
        kb.c(value);
        PagedList<Value> pagedList = value;
        this.currentData = pagedList;
        pagedList.setRetryCallback(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidate(boolean z) {
        um1 um1Var = this.currentJob;
        if (um1Var == null || z) {
            if (um1Var != null) {
                um1Var.a(null);
            }
            this.currentJob = m80.f(this.coroutineScope, this.fetchDispatcher, 0, new b(this, null), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemUpdate(PagedList<Value> pagedList, PagedList<Value> pagedList2) {
        pagedList.setRetryCallback(null);
        pagedList2.setRetryCallback(this.refreshRetryCallback);
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        invalidate(false);
    }
}
