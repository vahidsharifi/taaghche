package androidx.paging;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.ah0;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.tz0;
import defpackage.um1;
import defpackage.vz0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xh3;
import defpackage.y31;
import defpackage.ya0;
import defpackage.z41;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class PageFetcher<Key, Value> {
    private final PagingConfig config;
    private final tz0<PagingData<Value>> flow;
    private final Key initialKey;
    private final y31<x90<? super PagingSource<Key, Value>>, Object> pagingSourceFactory;
    private final ConflatedEventBus<Boolean> refreshEvents;
    private final ConflatedEventBus<jq3> retryEvents;

    public final class PagerUiReceiver<Key, Value> implements UiReceiver {
        private final PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
        private final ConflatedEventBus<jq3> retryEventBus;
        public final /* synthetic */ PageFetcher<Key, Value> this$0;

        public PagerUiReceiver(@VisibleForTesting(otherwise = 2) PageFetcher pageFetcher, PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, ConflatedEventBus<jq3> conflatedEventBus) {
            kb.f(pageFetcher, "this$0");
            kb.f(pageFetcherSnapshot, "pageFetcherSnapshot");
            kb.f(conflatedEventBus, "retryEventBus");
            this.this$0 = pageFetcher;
            this.pageFetcherSnapshot = pageFetcherSnapshot;
            this.retryEventBus = conflatedEventBus;
        }

        @Override // androidx.paging.UiReceiver
        public void accessHint(ViewportHint viewportHint) {
            kb.f(viewportHint, "viewportHint");
            this.pageFetcherSnapshot.accessHint(viewportHint);
        }

        public final PageFetcherSnapshot<Key, Value> getPageFetcherSnapshot$paging_common() {
            return this.pageFetcherSnapshot;
        }

        @Override // androidx.paging.UiReceiver
        public void refresh() {
            this.this$0.refresh();
        }

        @Override // androidx.paging.UiReceiver
        public void retry() {
            this.retryEventBus.send(jq3.a);
        }
    }

    public static final class a<Key, Value> {
        public final PageFetcherSnapshot<Key, Value> a;
        public final PagingState<Key, Value> b;
        public final um1 c;

        public a(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, PagingState<Key, Value> pagingState, um1 um1Var) {
            this.a = pageFetcherSnapshot;
            this.b = pagingState;
            this.c = um1Var;
        }
    }

    @ie0(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", l = {TsExtractor.TS_PACKET_SIZE}, m = "generateNewPagingSource")
    public static final class b extends z90 {
        public PageFetcher a;
        public PagingSource b;
        public /* synthetic */ Object c;
        public final /* synthetic */ PageFetcher<Key, Value> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PageFetcher<Key, Value> pageFetcher, x90<? super b> x90Var) {
            super(x90Var);
            this.d = pageFetcher;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.generateNewPagingSource(null, this);
        }
    }

    public /* synthetic */ class c extends z41 implements w31<jq3> {
        public c(Object obj) {
            super(0, obj, PageFetcher.class, "invalidate", "invalidate()V");
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            ((PageFetcher) this.b).invalidate();
            return jq3.a;
        }
    }

    public /* synthetic */ class d extends z41 implements w31<jq3> {
        public d(Object obj) {
            super(0, obj, PageFetcher.class, "invalidate", "invalidate()V");
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            ((PageFetcher) this.b).invalidate();
            return jq3.a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1, reason: invalid class name */
    @ie0(c = "androidx.paging.PageFetcher$injectRemoteEvents$1", f = "PageFetcher.kt", l = {233}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends xh3 implements m41<SimpleProducerScope<PageEvent<Value>>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ RemoteMediatorAccessor<Key, Value> c;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> d;
        public final /* synthetic */ MutableLoadStateCollection e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RemoteMediatorAccessor<Key, Value> remoteMediatorAccessor, PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, MutableLoadStateCollection mutableLoadStateCollection, x90<? super AnonymousClass1> x90Var) {
            super(2, x90Var);
            this.c = remoteMediatorAccessor;
            this.d = pageFetcherSnapshot;
            this.e = mutableLoadStateCollection;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.c, this.d, this.e, x90Var);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((AnonymousClass1) create((SimpleProducerScope) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                final SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.b;
                tz0 tz0VarSimpleChannelFlow = SimpleChannelFlowKt.simpleChannelFlow(new PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1(this.c.getState(), this.d.getPageEventFlow(), null, this.e));
                vz0<PageEvent<Value>> vz0Var = new vz0<PageEvent<Value>>() { // from class: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1
                    @Override // defpackage.vz0
                    public Object emit(PageEvent<Value> pageEvent, x90<? super jq3> x90Var) {
                        Object objSend = simpleProducerScope.send(pageEvent, x90Var);
                        return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
                    }
                };
                this.a = 1;
                if (tz0VarSimpleChannelFlow.collect(vz0Var, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageFetcher(y31<? super x90<? super PagingSource<Key, Value>>, ? extends Object> y31Var, Key key, PagingConfig pagingConfig, RemoteMediator<Key, Value> remoteMediator) {
        kb.f(y31Var, "pagingSourceFactory");
        kb.f(pagingConfig, "config");
        this.pagingSourceFactory = y31Var;
        this.initialKey = key;
        this.config = pagingConfig;
        this.refreshEvents = new ConflatedEventBus<>(null, 1, null);
        this.retryEvents = new ConflatedEventBus<>(null, 1, null);
        this.flow = SimpleChannelFlowKt.simpleChannelFlow(new PageFetcher$flow$1(remoteMediator, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object generateNewPagingSource(androidx.paging.PagingSource<Key, Value> r5, defpackage.x90<? super androidx.paging.PagingSource<Key, Value>> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcher.b
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcher$b r0 = (androidx.paging.PageFetcher.b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            androidx.paging.PageFetcher$b r0 = new androidx.paging.PageFetcher$b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            androidx.paging.PagingSource r5 = r0.b
            androidx.paging.PageFetcher r0 = r0.a
            defpackage.jk2.r(r6)
            goto L46
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            defpackage.jk2.r(r6)
            y31<x90<? super androidx.paging.PagingSource<Key, Value>>, java.lang.Object> r6 = r4.pagingSourceFactory
            r0.a = r4
            r0.b = r5
            r0.e = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            androidx.paging.PagingSource r6 = (androidx.paging.PagingSource) r6
            boolean r1 = r6 instanceof androidx.paging.LegacyPagingSource
            if (r1 == 0) goto L56
            r1 = r6
            androidx.paging.LegacyPagingSource r1 = (androidx.paging.LegacyPagingSource) r1
            androidx.paging.PagingConfig r2 = r0.config
            int r2 = r2.pageSize
            r1.setPageSize(r2)
        L56:
            if (r6 == r5) goto L59
            goto L5a
        L59:
            r3 = 0
        L5a:
            if (r3 == 0) goto L76
            androidx.paging.PageFetcher$c r1 = new androidx.paging.PageFetcher$c
            r1.<init>(r0)
            r6.registerInvalidatedCallback(r1)
            if (r5 != 0) goto L67
            goto L6f
        L67:
            androidx.paging.PageFetcher$d r1 = new androidx.paging.PageFetcher$d
            r1.<init>(r0)
            r5.unregisterInvalidatedCallback(r1)
        L6f:
            if (r5 != 0) goto L72
            goto L75
        L72:
            r5.invalidate()
        L75:
            return r6
        L76:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher.generateNewPagingSource(androidx.paging.PagingSource, x90):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tz0<PageEvent<Value>> injectRemoteEvents(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, um1 um1Var, RemoteMediatorAccessor<Key, Value> remoteMediatorAccessor) {
        return remoteMediatorAccessor == null ? pageFetcherSnapshot.getPageEventFlow() : CancelableChannelFlowKt.cancelableChannelFlow(um1Var, new AnonymousClass1(remoteMediatorAccessor, pageFetcherSnapshot, new MutableLoadStateCollection(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidate() {
        this.refreshEvents.send(Boolean.FALSE);
    }

    public final tz0<PagingData<Value>> getFlow() {
        return this.flow;
    }

    public final void refresh() {
        this.refreshEvents.send(Boolean.TRUE);
    }

    public /* synthetic */ PageFetcher(y31 y31Var, Object obj, PagingConfig pagingConfig, RemoteMediator remoteMediator, int i, ah0 ah0Var) {
        this(y31Var, obj, pagingConfig, (i & 8) != 0 ? null : remoteMediator);
    }
}
