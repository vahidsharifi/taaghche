package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageEvent;
import androidx.paging.PageFetcherSnapshotState;
import androidx.paging.PagingSource;
import defpackage.ah0;
import defpackage.d01;
import defpackage.fm1;
import defpackage.fp1;
import defpackage.ic;
import defpackage.ie0;
import defpackage.j50;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.l;
import defpackage.m41;
import defpackage.m80;
import defpackage.o41;
import defpackage.pz;
import defpackage.q60;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.w31;
import defpackage.x52;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.z90;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class PageFetcherSnapshot<Key, Value> {
    private final PagingConfig config;
    private final HintHandler hintHandler;
    private final Key initialKey;
    private final w31<jq3> invalidate;
    private final pz<PageEvent<Value>> pageEventCh;
    private final AtomicBoolean pageEventChCollected;
    private final q60 pageEventChannelFlowJob;
    private final tz0<PageEvent<Value>> pageEventFlow;
    private final PagingSource<Key, Value> pagingSource;
    private final PagingState<Key, Value> previousPagingState;
    private final RemoteMediatorConnection<Key, Value> remoteMediatorConnection;
    private final tz0<jq3> retryFlow;
    private final PageFetcherSnapshotState.Holder<Key, Value> stateHolder;
    private final boolean triggerRemoteRefresh;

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

    public static final class a extends fp1 implements w31<jq3> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final /* bridge */ /* synthetic */ jq3 invoke() {
            return jq3.a;
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", f = "PageFetcherSnapshot.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements o41<GenerationalViewportHint, GenerationalViewportHint, x90<? super GenerationalViewportHint>, Object> {
        public /* synthetic */ GenerationalViewportHint a;
        public /* synthetic */ GenerationalViewportHint b;
        public final /* synthetic */ LoadType c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LoadType loadType, x90<? super b> x90Var) {
            super(3, x90Var);
            this.c = loadType;
        }

        @Override // defpackage.o41
        public final Object invoke(GenerationalViewportHint generationalViewportHint, GenerationalViewportHint generationalViewportHint2, x90<? super GenerationalViewportHint> x90Var) {
            b bVar = new b(this.c, x90Var);
            bVar.a = generationalViewportHint;
            bVar.b = generationalViewportHint2;
            return bVar.invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            GenerationalViewportHint generationalViewportHint = this.a;
            GenerationalViewportHint generationalViewportHint2 = this.b;
            return PageFetcherSnapshotKt.shouldPrioritizeOver(generationalViewportHint2, generationalViewportHint, this.c) ? generationalViewportHint2 : generationalViewportHint;
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {608}, m = "currentPagingState")
    public static final class c extends z90 {
        public PageFetcherSnapshot a;
        public PageFetcherSnapshotState.Holder b;
        public x52 c;
        public /* synthetic */ Object d;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> e;
        public int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super c> x90Var) {
            super(x90Var);
            this.e = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return this.e.currentPagingState(this);
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {608, 280, 283, 619, 630, 317, 641, 652, 341}, m = "doInitialLoad")
    public static final class d extends z90 {
        public Object a;
        public Object b;
        public Object c;
        public x52 d;
        public /* synthetic */ Object e;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> f;
        public int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super d> x90Var) {
            super(x90Var);
            this.f = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return this.f.doInitialLoad(this);
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {609, 620, 398, 406, 631, 642, 448, 653, 470, 496, 664}, m = "doLoad")
    public static final class e extends z90 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public Object g;
        public Object h;
        public Object i;
        public Object j;
        public x52 k;
        public int l;
        public int m;
        public /* synthetic */ Object n;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> o;
        public int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super e> x90Var) {
            super(x90Var);
            this.o = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return this.o.doLoad(null, null, this);
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", f = "PageFetcherSnapshot.kt", l = {608, 174}, m = "invokeSuspend")
    public static final class f extends xh3 implements m41<vz0<? super PageEvent<Value>>, x90<? super jq3>, Object> {
        public x52 a;
        public vz0 b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super f> x90Var) {
            super(2, x90Var);
            this.e = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            f fVar = new f(this.e, x90Var);
            fVar.d = obj;
            return fVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((f) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            vz0 vz0Var;
            PageFetcherSnapshotState.Holder holder;
            x52 x52Var;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.c;
            try {
                if (i == 0) {
                    jk2.r(obj);
                    vz0Var = (vz0) this.d;
                    holder = ((PageFetcherSnapshot) this.e).stateHolder;
                    x52 x52Var2 = holder.lock;
                    this.d = holder;
                    this.a = x52Var2;
                    this.b = vz0Var;
                    this.c = 1;
                    if (x52Var2.a(this) == ya0Var) {
                        return ya0Var;
                    }
                    x52Var = x52Var2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jk2.r(obj);
                        return jq3.a;
                    }
                    vz0Var = this.b;
                    x52Var = this.a;
                    holder = (PageFetcherSnapshotState.Holder) this.d;
                    jk2.r(obj);
                }
                LoadStates loadStatesSnapshot = holder.state.getSourceLoadStates$paging_common().snapshot();
                x52Var.b(null);
                PageEvent.LoadStateUpdate loadStateUpdate = new PageEvent.LoadStateUpdate(loadStatesSnapshot, null, 2, null);
                this.d = null;
                this.a = null;
                this.b = null;
                this.c = 2;
                if (vz0Var.emit(loadStateUpdate, this) == ya0Var) {
                    return ya0Var;
                }
                return jq3.a;
            } catch (Throwable th) {
                x52Var.b(null);
                throw th;
            }
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", f = "PageFetcherSnapshot.kt", l = {608, 229}, m = "invokeSuspend")
    public static final class g extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public PageFetcherSnapshotState.Holder a;
        public x52 b;
        public PageFetcherSnapshot c;
        public int d;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super g> x90Var) {
            super(2, x90Var);
            this.e = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new g(this.e, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((g) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
            PageFetcherSnapshotState.Holder holder;
            x52 x52Var;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.d;
            try {
                if (i == 0) {
                    jk2.r(obj);
                    pageFetcherSnapshot = this.e;
                    holder = ((PageFetcherSnapshot) pageFetcherSnapshot).stateHolder;
                    x52 x52Var2 = holder.lock;
                    this.a = holder;
                    this.b = x52Var2;
                    this.c = pageFetcherSnapshot;
                    this.d = 1;
                    if (x52Var2.a(this) == ya0Var) {
                        return ya0Var;
                    }
                    x52Var = x52Var2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jk2.r(obj);
                        return jq3.a;
                    }
                    pageFetcherSnapshot = this.c;
                    x52Var = this.b;
                    holder = this.a;
                    jk2.r(obj);
                }
                tz0<Integer> tz0VarConsumePrependGenerationIdAsFlow = holder.state.consumePrependGenerationIdAsFlow();
                x52Var.b(null);
                LoadType loadType = LoadType.PREPEND;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = 2;
                if (pageFetcherSnapshot.collectAsGenerationalViewportHints(tz0VarConsumePrependGenerationIdAsFlow, loadType, this) == ya0Var) {
                    return ya0Var;
                }
                return jq3.a;
            } catch (Throwable th) {
                x52Var.b(null);
                throw th;
            }
        }
    }

    @ie0(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", f = "PageFetcherSnapshot.kt", l = {608, 234}, m = "invokeSuspend")
    public static final class h extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public PageFetcherSnapshotState.Holder a;
        public x52 b;
        public PageFetcherSnapshot c;
        public int d;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super h> x90Var) {
            super(2, x90Var);
            this.e = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new h(this.e, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((h) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            PageFetcherSnapshot<Key, Value> pageFetcherSnapshot;
            PageFetcherSnapshotState.Holder holder;
            x52 x52Var;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.d;
            try {
                if (i == 0) {
                    jk2.r(obj);
                    pageFetcherSnapshot = this.e;
                    holder = ((PageFetcherSnapshot) pageFetcherSnapshot).stateHolder;
                    x52 x52Var2 = holder.lock;
                    this.a = holder;
                    this.b = x52Var2;
                    this.c = pageFetcherSnapshot;
                    this.d = 1;
                    if (x52Var2.a(this) == ya0Var) {
                        return ya0Var;
                    }
                    x52Var = x52Var2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jk2.r(obj);
                        return jq3.a;
                    }
                    pageFetcherSnapshot = this.c;
                    x52Var = this.b;
                    holder = this.a;
                    jk2.r(obj);
                }
                tz0<Integer> tz0VarConsumeAppendGenerationIdAsFlow = holder.state.consumeAppendGenerationIdAsFlow();
                x52Var.b(null);
                LoadType loadType = LoadType.APPEND;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = 2;
                if (pageFetcherSnapshot.collectAsGenerationalViewportHints(tz0VarConsumeAppendGenerationIdAsFlow, loadType, this) == ya0Var) {
                    return ya0Var;
                }
                return jq3.a;
            } catch (Throwable th) {
                x52Var.b(null);
                throw th;
            }
        }
    }

    public PageFetcherSnapshot(Key key, PagingSource<Key, Value> pagingSource, PagingConfig pagingConfig, tz0<jq3> tz0Var, boolean z, RemoteMediatorConnection<Key, Value> remoteMediatorConnection, PagingState<Key, Value> pagingState, w31<jq3> w31Var) {
        kb.f(pagingSource, "pagingSource");
        kb.f(pagingConfig, "config");
        kb.f(tz0Var, "retryFlow");
        kb.f(w31Var, "invalidate");
        this.initialKey = key;
        this.pagingSource = pagingSource;
        this.config = pagingConfig;
        this.retryFlow = tz0Var;
        this.triggerRemoteRefresh = z;
        this.remoteMediatorConnection = remoteMediatorConnection;
        this.previousPagingState = pagingState;
        this.invalidate = w31Var;
        if (!(pagingConfig.jumpThreshold == Integer.MIN_VALUE || pagingSource.getJumpingSupported())) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.".toString());
        }
        this.hintHandler = new HintHandler();
        this.pageEventChCollected = new AtomicBoolean(false);
        this.pageEventCh = ic.a(-2, null, 6);
        this.stateHolder = new PageFetcherSnapshotState.Holder<>(pagingConfig);
        q60 q60VarB = l.b();
        this.pageEventChannelFlowJob = q60VarB;
        this.pageEventFlow = new d01(new f(this, null), CancelableChannelFlowKt.cancelableChannelFlow(q60VarB, new PageFetcherSnapshot$pageEventFlow$1(this, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectAsGenerationalViewportHints(tz0<Integer> tz0Var, final LoadType loadType, x90<? super jq3> x90Var) {
        Object objCollect = jk2.i(FlowExtKt.simpleRunningReduce(FlowExtKt.simpleTransformLatest(tz0Var, new PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1(null, this, loadType)), new b(loadType, null))).collect(new vz0<GenerationalViewportHint>() { // from class: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$collect$1
            @Override // defpackage.vz0
            public Object emit(GenerationalViewportHint generationalViewportHint, x90<? super jq3> x90Var2) throws Throwable {
                Object objDoLoad = this.this$0.doLoad(loadType, generationalViewportHint, x90Var2);
                return objDoLoad == ya0.COROUTINE_SUSPENDED ? objDoLoad : jq3.a;
            }
        }, x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014e A[Catch: all -> 0x0223, TryCatch #2 {all -> 0x0223, blocks: (B:46:0x012a, B:48:0x014e, B:49:0x015b, B:51:0x0164), top: B:118:0x012a }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0164 A[Catch: all -> 0x0223, TRY_LEAVE, TryCatch #2 {all -> 0x0223, blocks: (B:46:0x012a, B:48:0x014e, B:49:0x015b, B:51:0x0164), top: B:118:0x012a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0268 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0269  */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [x52] */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.paging.PagingSource] */
    /* JADX WARN: Type inference failed for: r2v2, types: [x52] */
    /* JADX WARN: Type inference failed for: r2v27, types: [x52] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doInitialLoad(defpackage.x90<? super defpackage.jq3> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.doInitialLoad(x90):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:191:0x05c4, B:194:0x05d0], limit reached: 249 */
    /* JADX WARN: Path cross not found for [B:197:0x05d6, B:200:0x05e0], limit reached: 249 */
    /* JADX WARN: Removed duplicated region for block: B:122:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0507 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x051b A[Catch: all -> 0x064d, TRY_LEAVE, TryCatch #8 {all -> 0x064d, blocks: (B:164:0x050a, B:167:0x051b), top: B:253:0x050a }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0563 A[Catch: all -> 0x00bd, TryCatch #7 {all -> 0x00bd, blocks: (B:172:0x054c, B:174:0x0563, B:176:0x056f, B:178:0x0577, B:180:0x0584, B:179:0x057e, B:181:0x0587, B:185:0x05a9, B:14:0x0085, B:17:0x00b8), top: B:251:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0577 A[Catch: all -> 0x00bd, TryCatch #7 {all -> 0x00bd, blocks: (B:172:0x054c, B:174:0x0563, B:176:0x056f, B:178:0x0577, B:180:0x0584, B:179:0x057e, B:181:0x0587, B:185:0x05a9, B:14:0x0085, B:17:0x00b8), top: B:251:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x057e A[Catch: all -> 0x00bd, TryCatch #7 {all -> 0x00bd, blocks: (B:172:0x054c, B:174:0x0563, B:176:0x056f, B:178:0x0577, B:180:0x0584, B:179:0x057e, B:181:0x0587, B:185:0x05a9, B:14:0x0085, B:17:0x00b8), top: B:251:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0612 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x065e A[Catch: all -> 0x0664, TRY_ENTER, TryCatch #0 {all -> 0x0664, blocks: (B:46:0x021f, B:53:0x0236, B:55:0x0247, B:56:0x0254, B:58:0x025e, B:62:0x027c, B:64:0x0295, B:67:0x02b4, B:230:0x065e, B:231:0x0663), top: B:238:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0321 A[Catch: all -> 0x0657, TRY_LEAVE, TryCatch #2 {all -> 0x0657, blocks: (B:75:0x0306, B:78:0x0321), top: B:241:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0383  */
    /* JADX WARN: Type inference failed for: r12v36, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r13v23, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [T] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [x52] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39, types: [x52] */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v84 */
    /* JADX WARN: Type inference failed for: r5v85 */
    /* JADX WARN: Type inference failed for: r5v86 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v46, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r9v52, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x05e5 -> B:214:0x063b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:204:0x05e9 -> B:214:0x063b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x0610 -> B:239:0x0613). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doLoad(androidx.paging.LoadType r18, androidx.paging.GenerationalViewportHint r19, defpackage.x90<? super defpackage.jq3> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.doLoad(androidx.paging.LoadType, androidx.paging.GenerationalViewportHint, x90):java.lang.Object");
    }

    private final PagingSource.LoadParams<Key> loadParams(LoadType loadType, Key key) {
        return PagingSource.LoadParams.Companion.create(loadType, key, loadType == LoadType.REFRESH ? this.config.initialLoadSize : this.config.pageSize, this.config.enablePlaceholders);
    }

    private final Key nextLoadKeyOrNull(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, int i, int i2) {
        if (i == pageFetcherSnapshotState.generationId$paging_common(loadType) && !(pageFetcherSnapshotState.getSourceLoadStates$paging_common().get(loadType) instanceof LoadState.Error) && i2 < this.config.prefetchDistance) {
            return loadType == LoadType.PREPEND ? (Key) ((PagingSource.LoadResult.Page) j50.v(pageFetcherSnapshotState.getPages$paging_common())).getPrevKey() : (Key) ((PagingSource.LoadResult.Page) j50.z(pageFetcherSnapshotState.getPages$paging_common())).getNextKey();
        }
        return null;
    }

    private final void onInvalidLoad() {
        close();
        this.pagingSource.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object retryLoadError(LoadType loadType, ViewportHint viewportHint, x90<? super jq3> x90Var) throws Throwable {
        if (WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()] == 1) {
            Object objDoInitialLoad = doInitialLoad(x90Var);
            return objDoInitialLoad == ya0.COROUTINE_SUSPENDED ? objDoInitialLoad : jq3.a;
        }
        if (!(viewportHint != null)) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint".toString());
        }
        this.hintHandler.forceSetHint(loadType, viewportHint);
        return jq3.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setError(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, LoadState.Error error, x90<? super jq3> x90Var) {
        if (kb.a(pageFetcherSnapshotState.getSourceLoadStates$paging_common().get(loadType), error)) {
            return jq3.a;
        }
        pageFetcherSnapshotState.getSourceLoadStates$paging_common().set(loadType, error);
        Object objSend = this.pageEventCh.send(new PageEvent.LoadStateUpdate(pageFetcherSnapshotState.getSourceLoadStates$paging_common().snapshot(), null), x90Var);
        return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setLoading(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, x90<? super jq3> x90Var) {
        LoadState loadState = pageFetcherSnapshotState.getSourceLoadStates$paging_common().get(loadType);
        LoadState.Loading loading = LoadState.Loading.INSTANCE;
        if (kb.a(loadState, loading)) {
            return jq3.a;
        }
        pageFetcherSnapshotState.getSourceLoadStates$paging_common().set(loadType, loading);
        Object objSend = this.pageEventCh.send(new PageEvent.LoadStateUpdate(pageFetcherSnapshotState.getSourceLoadStates$paging_common().snapshot(), null), x90Var);
        return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startConsumingHints(xa0 xa0Var) {
        if (this.config.jumpThreshold != Integer.MIN_VALUE) {
            Iterator it = fm1.m(LoadType.APPEND, LoadType.PREPEND).iterator();
            while (it.hasNext()) {
                m80.f(xa0Var, null, 0, new PageFetcherSnapshot$startConsumingHints$1$1(this, (LoadType) it.next(), null), 3);
            }
        }
        m80.f(xa0Var, null, 0, new g(this, null), 3);
        m80.f(xa0Var, null, 0, new h(this, null), 3);
    }

    public final void accessHint(ViewportHint viewportHint) {
        kb.f(viewportHint, "viewportHint");
        this.hintHandler.processHint(viewportHint);
    }

    public final void close() {
        this.pageEventChannelFlowJob.a(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object currentPagingState(defpackage.x90<? super androidx.paging.PagingState<Key, Value>> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcherSnapshot.c
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcherSnapshot$c r0 = (androidx.paging.PageFetcherSnapshot.c) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            androidx.paging.PageFetcherSnapshot$c r0 = new androidx.paging.PageFetcherSnapshot$c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.d
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            x52 r1 = r0.c
            androidx.paging.PageFetcherSnapshotState$Holder r2 = r0.b
            androidx.paging.PageFetcherSnapshot r0 = r0.a
            defpackage.jk2.r(r6)
            goto L50
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            defpackage.jk2.r(r6)
            androidx.paging.PageFetcherSnapshotState$Holder<Key, Value> r2 = r5.stateHolder
            x52 r6 = androidx.paging.PageFetcherSnapshotState.Holder.access$getLock$p(r2)
            r0.a = r5
            r0.b = r2
            r0.c = r6
            r0.f = r4
            java.lang.Object r0 = r6.a(r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            r0 = r5
            r1 = r6
        L50:
            androidx.paging.PageFetcherSnapshotState r6 = androidx.paging.PageFetcherSnapshotState.Holder.access$getState$p(r2)     // Catch: java.lang.Throwable -> L62
            androidx.paging.HintHandler r0 = r0.hintHandler     // Catch: java.lang.Throwable -> L62
            androidx.paging.ViewportHint$Access r0 = r0.getLastAccessHint()     // Catch: java.lang.Throwable -> L62
            androidx.paging.PagingState r6 = r6.currentPagingState$paging_common(r0)     // Catch: java.lang.Throwable -> L62
            r1.b(r3)
            return r6
        L62:
            r6 = move-exception
            r1.b(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.currentPagingState(x90):java.lang.Object");
    }

    public final Key getInitialKey$paging_common() {
        return this.initialKey;
    }

    public final tz0<PageEvent<Value>> getPageEventFlow() {
        return this.pageEventFlow;
    }

    public final PagingSource<Key, Value> getPagingSource$paging_common() {
        return this.pagingSource;
    }

    public final RemoteMediatorConnection<Key, Value> getRemoteMediatorConnection() {
        return this.remoteMediatorConnection;
    }

    public /* synthetic */ PageFetcherSnapshot(Object obj, PagingSource pagingSource, PagingConfig pagingConfig, tz0 tz0Var, boolean z, RemoteMediatorConnection remoteMediatorConnection, PagingState pagingState, w31 w31Var, int i, ah0 ah0Var) {
        this(obj, pagingSource, pagingConfig, tz0Var, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : remoteMediatorConnection, (i & 64) != 0 ? null : pagingState, (i & 128) != 0 ? a.a : w31Var);
    }
}
