package androidx.paging;

import androidx.annotation.IntRange;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ah0;
import defpackage.fi0;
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
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.y31;
import defpackage.ya0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncPagingDataDiffer<T> {
    private final DiffUtil.ItemCallback<T> diffCallback;
    private final AsyncPagingDataDiffer$differBase$1 differBase;
    private final DifferCallback differCallback;
    private boolean inGetItem;
    private final tz0<CombinedLoadStates> loadStateFlow;
    private final ta0 mainDispatcher;
    private final tz0<jq3> onPagesUpdatedFlow;
    private final AtomicInteger submitDataId;
    private final ListUpdateCallback updateCallback;
    private final ta0 workerDispatcher;

    @ie0(c = "androidx.paging.AsyncPagingDataDiffer$submitData$2", f = "AsyncPagingDataDiffer.kt", l = {163}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ AsyncPagingDataDiffer<T> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ PagingData<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AsyncPagingDataDiffer<T> asyncPagingDataDiffer, int i, PagingData<T> pagingData, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = asyncPagingDataDiffer;
            this.c = i;
            this.d = pagingData;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.b, this.c, this.d, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                if (((AsyncPagingDataDiffer) this.b).submitDataId.get() == this.c) {
                    AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1 = ((AsyncPagingDataDiffer) this.b).differBase;
                    PagingData<T> pagingData = this.d;
                    this.a = 1;
                    if (asyncPagingDataDiffer$differBase$1.collectFrom(pagingData, this) == ya0Var) {
                        return ya0Var;
                    }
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncPagingDataDiffer(DiffUtil.ItemCallback<T> itemCallback, ListUpdateCallback listUpdateCallback) {
        this(itemCallback, listUpdateCallback, null, null, 12, null);
        kb.f(itemCallback, "diffCallback");
        kb.f(listUpdateCallback, "updateCallback");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncPagingDataDiffer(DiffUtil.ItemCallback<T> itemCallback, ListUpdateCallback listUpdateCallback, ta0 ta0Var) {
        this(itemCallback, listUpdateCallback, ta0Var, null, 8, null);
        kb.f(itemCallback, "diffCallback");
        kb.f(listUpdateCallback, "updateCallback");
        kb.f(ta0Var, "mainDispatcher");
    }

    public AsyncPagingDataDiffer(DiffUtil.ItemCallback<T> itemCallback, ListUpdateCallback listUpdateCallback, ta0 ta0Var, ta0 ta0Var2) {
        kb.f(itemCallback, "diffCallback");
        kb.f(listUpdateCallback, "updateCallback");
        kb.f(ta0Var, "mainDispatcher");
        kb.f(ta0Var2, "workerDispatcher");
        this.diffCallback = itemCallback;
        this.updateCallback = listUpdateCallback;
        this.mainDispatcher = ta0Var;
        this.workerDispatcher = ta0Var2;
        DifferCallback differCallback = new DifferCallback(this) { // from class: androidx.paging.AsyncPagingDataDiffer$differCallback$1
            public final /* synthetic */ AsyncPagingDataDiffer<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.DifferCallback
            public void onChanged(int i, int i2) {
                if (i2 > 0) {
                    ((AsyncPagingDataDiffer) this.this$0).updateCallback.onChanged(i, i2, null);
                }
            }

            @Override // androidx.paging.DifferCallback
            public void onInserted(int i, int i2) {
                if (i2 > 0) {
                    ((AsyncPagingDataDiffer) this.this$0).updateCallback.onInserted(i, i2);
                }
            }

            @Override // androidx.paging.DifferCallback
            public void onRemoved(int i, int i2) {
                if (i2 > 0) {
                    ((AsyncPagingDataDiffer) this.this$0).updateCallback.onRemoved(i, i2);
                }
            }
        };
        this.differCallback = differCallback;
        AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1 = new AsyncPagingDataDiffer$differBase$1(this, differCallback, ta0Var);
        this.differBase = asyncPagingDataDiffer$differBase$1;
        this.submitDataId = new AtomicInteger(0);
        this.loadStateFlow = asyncPagingDataDiffer$differBase$1.getLoadStateFlow();
        this.onPagesUpdatedFlow = asyncPagingDataDiffer$differBase$1.getOnPagesUpdatedFlow();
    }

    public static /* synthetic */ void getDifferCallback$paging_runtime_release$annotations() {
    }

    public static /* synthetic */ void getInGetItem$paging_runtime_release$annotations() {
    }

    public final void addLoadStateListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differBase.addLoadStateListener(y31Var);
    }

    public final void addOnPagesUpdatedListener(w31<jq3> w31Var) {
        kb.f(w31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differBase.addOnPagesUpdatedListener(w31Var);
    }

    public final DifferCallback getDifferCallback$paging_runtime_release() {
        return this.differCallback;
    }

    public final boolean getInGetItem$paging_runtime_release() {
        return this.inGetItem;
    }

    public final T getItem(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        try {
            this.inGetItem = true;
            return this.differBase.get(i);
        } finally {
            this.inGetItem = false;
        }
    }

    public final int getItemCount() {
        return this.differBase.getSize();
    }

    public final tz0<CombinedLoadStates> getLoadStateFlow() {
        return this.loadStateFlow;
    }

    public final tz0<jq3> getOnPagesUpdatedFlow() {
        return this.onPagesUpdatedFlow;
    }

    public final T peek(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        return this.differBase.peek(i);
    }

    public final void refresh() {
        this.differBase.refresh();
    }

    public final void removeLoadStateListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differBase.removeLoadStateListener(y31Var);
    }

    public final void removeOnPagesUpdatedListener(w31<jq3> w31Var) {
        kb.f(w31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differBase.removeOnPagesUpdatedListener(w31Var);
    }

    public final void retry() {
        this.differBase.retry();
    }

    public final void setInGetItem$paging_runtime_release(boolean z) {
        this.inGetItem = z;
    }

    public final ItemSnapshotList<T> snapshot() {
        return this.differBase.snapshot();
    }

    public final Object submitData(PagingData<T> pagingData, x90<? super jq3> x90Var) {
        this.submitDataId.incrementAndGet();
        Object objCollectFrom = this.differBase.collectFrom(pagingData, x90Var);
        return objCollectFrom == ya0.COROUTINE_SUSPENDED ? objCollectFrom : jq3.a;
    }

    public final void submitData(Lifecycle lifecycle, PagingData<T> pagingData) {
        kb.f(lifecycle, "lifecycle");
        kb.f(pagingData, "pagingData");
        m80.f(LifecycleKt.getCoroutineScope(lifecycle), null, 0, new a(this, this.submitDataId.incrementAndGet(), pagingData, null), 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AsyncPagingDataDiffer(DiffUtil.ItemCallback itemCallback, ListUpdateCallback listUpdateCallback, ta0 ta0Var, ta0 ta0Var2, int i, ah0 ah0Var) {
        if ((i & 4) != 0) {
            fi0 fi0Var = ql0.a;
            ta0Var = lz1.a;
        }
        this(itemCallback, listUpdateCallback, ta0Var, (i & 8) != 0 ? ql0.a : ta0Var2);
    }
}
