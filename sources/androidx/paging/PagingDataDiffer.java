package androidx.paging;

import androidx.annotation.IntRange;
import androidx.annotation.RestrictTo;
import androidx.paging.PagePresenter;
import androidx.paging.PagingDataDiffer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ah0;
import defpackage.fi0;
import defpackage.fp1;
import defpackage.gs;
import defpackage.ia3;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.ql0;
import defpackage.ta0;
import defpackage.tz0;
import defpackage.v52;
import defpackage.vz0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.xs2;
import defpackage.y31;
import defpackage.ya0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class PagingDataDiffer<T> {
    private final v52<jq3> _onPagesUpdatedFlow;
    private final SingleRunner collectFromRunner;
    private final MutableCombinedLoadStateCollection combinedLoadStatesCollection;
    private final DifferCallback differCallback;
    private volatile int lastAccessedIndex;
    private volatile boolean lastAccessedIndexUnfulfilled;
    private final tz0<CombinedLoadStates> loadStateFlow;
    private final ta0 mainDispatcher;
    private final CopyOnWriteArrayList<w31<jq3>> onPagesUpdatedListeners;
    private PagePresenter<T> presenter;
    private final PagingDataDiffer$processPageEventCallback$1 processPageEventCallback;
    private UiReceiver receiver;

    public static final class a extends fp1 implements w31<jq3> {
        public final /* synthetic */ PagingDataDiffer<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagingDataDiffer<T> pagingDataDiffer) {
            super(0);
            this.a = pagingDataDiffer;
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            v52 v52Var = ((PagingDataDiffer) this.a)._onPagesUpdatedFlow;
            jq3 jq3Var = jq3.a;
            v52Var.c(jq3Var);
            return jq3Var;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PagingDataDiffer$collectFrom$2, reason: invalid class name */
    @ie0(c = "androidx.paging.PagingDataDiffer$collectFrom$2", f = "PagingDataDiffer.kt", l = {467}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends xh3 implements y31<x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ PagingDataDiffer<T> b;
        public final /* synthetic */ PagingData<T> c;

        /* JADX INFO: renamed from: androidx.paging.PagingDataDiffer$collectFrom$2$a */
        @ie0(c = "androidx.paging.PagingDataDiffer$collectFrom$2$1$1", f = "PagingDataDiffer.kt", l = {151, 193}, m = "invokeSuspend")
        public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public PagePresenter a;
            public xs2 b;
            public int c;
            public final /* synthetic */ PageEvent<T> d;
            public final /* synthetic */ PagingDataDiffer<T> e;

            /* JADX INFO: renamed from: androidx.paging.PagingDataDiffer$collectFrom$2$a$a, reason: collision with other inner class name */
            public static final class C0035a extends fp1 implements w31<jq3> {
                public final /* synthetic */ PagingDataDiffer<T> a;
                public final /* synthetic */ PagePresenter<T> b;
                public final /* synthetic */ xs2 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0035a(PagingDataDiffer<T> pagingDataDiffer, PagePresenter<T> pagePresenter, xs2 xs2Var) {
                    super(0);
                    this.a = pagingDataDiffer;
                    this.b = pagePresenter;
                    this.c = xs2Var;
                }

                @Override // defpackage.w31
                public final jq3 invoke() {
                    ((PagingDataDiffer) this.a).presenter = this.b;
                    this.c.a = true;
                    return jq3.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PageEvent<T> pageEvent, PagingDataDiffer<T> pagingDataDiffer, x90<? super a> x90Var) {
                super(2, x90Var);
                this.d = pageEvent;
                this.e = pagingDataDiffer;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new a(this.d, this.e, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0177  */
            @Override // defpackage.zi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 511
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataDiffer.AnonymousClass2.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PagingDataDiffer<T> pagingDataDiffer, PagingData<T> pagingData, x90<? super AnonymousClass2> x90Var) {
            super(1, x90Var);
            this.b = pagingDataDiffer;
            this.c = pagingData;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new AnonymousClass2(this.b, this.c, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) {
            return ((AnonymousClass2) create(x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                ((PagingDataDiffer) this.b).receiver = this.c.getReceiver$paging_common();
                tz0<PageEvent<T>> flow$paging_common = this.c.getFlow$paging_common();
                final PagingDataDiffer<T> pagingDataDiffer = this.b;
                vz0<PageEvent<T>> vz0Var = new vz0<PageEvent<T>>() { // from class: androidx.paging.PagingDataDiffer$collectFrom$2$invokeSuspend$$inlined$collect$1
                    @Override // defpackage.vz0
                    public Object emit(PageEvent<T> pageEvent, x90<? super jq3> x90Var) {
                        Object objK = m80.k(pagingDataDiffer.mainDispatcher, new PagingDataDiffer.AnonymousClass2.a(pageEvent, pagingDataDiffer, null), x90Var);
                        return objK == ya0.COROUTINE_SUSPENDED ? objK : jq3.a;
                    }
                };
                this.a = 1;
                if (flow$paging_common.collect(vz0Var, this) == ya0Var) {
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

    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.paging.PagingDataDiffer$processPageEventCallback$1] */
    public PagingDataDiffer(DifferCallback differCallback, ta0 ta0Var) {
        kb.f(differCallback, "differCallback");
        kb.f(ta0Var, "mainDispatcher");
        this.differCallback = differCallback;
        this.mainDispatcher = ta0Var;
        this.presenter = PagePresenter.Companion.initial$paging_common();
        MutableCombinedLoadStateCollection mutableCombinedLoadStateCollection = new MutableCombinedLoadStateCollection();
        this.combinedLoadStatesCollection = mutableCombinedLoadStateCollection;
        this.onPagesUpdatedListeners = new CopyOnWriteArrayList<>();
        this.collectFromRunner = new SingleRunner(false, 1, null);
        this.processPageEventCallback = new PagePresenter.ProcessPageEventCallback(this) { // from class: androidx.paging.PagingDataDiffer$processPageEventCallback$1
            public final /* synthetic */ PagingDataDiffer<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
            public void onChanged(int i, int i2) {
                ((PagingDataDiffer) this.this$0).differCallback.onChanged(i, i2);
            }

            @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
            public void onInserted(int i, int i2) {
                ((PagingDataDiffer) this.this$0).differCallback.onInserted(i, i2);
            }

            @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
            public void onRemoved(int i, int i2) {
                ((PagingDataDiffer) this.this$0).differCallback.onRemoved(i, i2);
            }

            @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
            public void onStateUpdate(LoadStates loadStates, LoadStates loadStates2) {
                kb.f(loadStates, "source");
                this.this$0.dispatchLoadStates$paging_common(loadStates, loadStates2);
            }

            @Override // androidx.paging.PagePresenter.ProcessPageEventCallback
            public void onStateUpdate(LoadType loadType, boolean z, LoadState loadState) {
                kb.f(loadType, "loadType");
                kb.f(loadState, "loadState");
                if (kb.a(((PagingDataDiffer) this.this$0).combinedLoadStatesCollection.get(loadType, z), loadState)) {
                    return;
                }
                ((PagingDataDiffer) this.this$0).combinedLoadStatesCollection.set(loadType, z, loadState);
            }
        };
        this.loadStateFlow = mutableCombinedLoadStateCollection.getFlow();
        this._onPagesUpdatedFlow = ia3.a(0, 64, gs.DROP_OLDEST);
        addOnPagesUpdatedListener(new a(this));
    }

    public final void addLoadStateListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.combinedLoadStatesCollection.addListener(y31Var);
    }

    public final void addOnPagesUpdatedListener(w31<jq3> w31Var) {
        kb.f(w31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onPagesUpdatedListeners.add(w31Var);
    }

    public final Object collectFrom(PagingData<T> pagingData, x90<? super jq3> x90Var) {
        Object objRunInIsolation$default = SingleRunner.runInIsolation$default(this.collectFromRunner, 0, new AnonymousClass2(this, pagingData, null), x90Var, 1, null);
        return objRunInIsolation$default == ya0.COROUTINE_SUSPENDED ? objRunInIsolation$default : jq3.a;
    }

    public final void dispatchLoadStates$paging_common(LoadStates loadStates, LoadStates loadStates2) {
        kb.f(loadStates, "source");
        if (kb.a(this.combinedLoadStatesCollection.getSource(), loadStates) && kb.a(this.combinedLoadStatesCollection.getMediator(), loadStates2)) {
            return;
        }
        this.combinedLoadStatesCollection.set(loadStates, loadStates2);
    }

    public final T get(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        this.lastAccessedIndexUnfulfilled = true;
        this.lastAccessedIndex = i;
        UiReceiver uiReceiver = this.receiver;
        if (uiReceiver != null) {
            uiReceiver.accessHint(this.presenter.accessHintForPresenterIndex(i));
        }
        return this.presenter.get(i);
    }

    public final tz0<CombinedLoadStates> getLoadStateFlow() {
        return this.loadStateFlow;
    }

    public final tz0<jq3> getOnPagesUpdatedFlow() {
        return jk2.a(this._onPagesUpdatedFlow);
    }

    public final int getSize() {
        return this.presenter.getSize();
    }

    public final T peek(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        return this.presenter.get(i);
    }

    public boolean postEvents() {
        return false;
    }

    public abstract Object presentNewList(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, int i, w31<jq3> w31Var, x90<? super Integer> x90Var);

    public final void refresh() {
        UiReceiver uiReceiver = this.receiver;
        if (uiReceiver == null) {
            return;
        }
        uiReceiver.refresh();
    }

    public final void removeLoadStateListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.combinedLoadStatesCollection.removeListener(y31Var);
    }

    public final void removeOnPagesUpdatedListener(w31<jq3> w31Var) {
        kb.f(w31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onPagesUpdatedListeners.remove(w31Var);
    }

    public final void retry() {
        UiReceiver uiReceiver = this.receiver;
        if (uiReceiver == null) {
            return;
        }
        uiReceiver.retry();
    }

    public final ItemSnapshotList<T> snapshot() {
        return this.presenter.snapshot();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PagingDataDiffer(DifferCallback differCallback, ta0 ta0Var, int i, ah0 ah0Var) {
        if ((i & 2) != 0) {
            fi0 fi0Var = ql0.a;
            ta0Var = lz1.a;
        }
        this(differCallback, ta0Var);
    }
}
