package androidx.paging;

import androidx.annotation.IntRange;
import androidx.lifecycle.Lifecycle;
import androidx.paging.LoadState;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ah0;
import defpackage.fi0;
import defpackage.fp1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.ql0;
import defpackage.ta0;
import defpackage.tz0;
import defpackage.w31;
import defpackage.x90;
import defpackage.y31;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public abstract class PagingDataAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    private final AsyncPagingDataDiffer<T> differ;
    private final tz0<CombinedLoadStates> loadStateFlow;
    private final tz0<jq3> onPagesUpdatedFlow;
    private boolean userSetRestorationPolicy;

    public static final class a extends fp1 implements y31<CombinedLoadStates, jq3> {
        public final /* synthetic */ LoadStateAdapter<?> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LoadStateAdapter<?> loadStateAdapter) {
            super(1);
            this.a = loadStateAdapter;
        }

        @Override // defpackage.y31
        public final jq3 invoke(CombinedLoadStates combinedLoadStates) {
            CombinedLoadStates combinedLoadStates2 = combinedLoadStates;
            kb.f(combinedLoadStates2, "loadStates");
            this.a.setLoadState(combinedLoadStates2.getAppend());
            return jq3.a;
        }
    }

    public static final class b extends fp1 implements y31<CombinedLoadStates, jq3> {
        public final /* synthetic */ LoadStateAdapter<?> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LoadStateAdapter<?> loadStateAdapter) {
            super(1);
            this.a = loadStateAdapter;
        }

        @Override // defpackage.y31
        public final jq3 invoke(CombinedLoadStates combinedLoadStates) {
            CombinedLoadStates combinedLoadStates2 = combinedLoadStates;
            kb.f(combinedLoadStates2, "loadStates");
            this.a.setLoadState(combinedLoadStates2.getPrepend());
            return jq3.a;
        }
    }

    public static final class c extends fp1 implements y31<CombinedLoadStates, jq3> {
        public final /* synthetic */ LoadStateAdapter<?> a;
        public final /* synthetic */ LoadStateAdapter<?> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LoadStateAdapter<?> loadStateAdapter, LoadStateAdapter<?> loadStateAdapter2) {
            super(1);
            this.a = loadStateAdapter;
            this.b = loadStateAdapter2;
        }

        @Override // defpackage.y31
        public final jq3 invoke(CombinedLoadStates combinedLoadStates) {
            CombinedLoadStates combinedLoadStates2 = combinedLoadStates;
            kb.f(combinedLoadStates2, "loadStates");
            this.a.setLoadState(combinedLoadStates2.getPrepend());
            this.b.setLoadState(combinedLoadStates2.getAppend());
            return jq3.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PagingDataAdapter(DiffUtil.ItemCallback<T> itemCallback) {
        this(itemCallback, null, null, 6, null);
        kb.f(itemCallback, "diffCallback");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PagingDataAdapter(DiffUtil.ItemCallback<T> itemCallback, ta0 ta0Var) {
        this(itemCallback, ta0Var, null, 4, null);
        kb.f(itemCallback, "diffCallback");
        kb.f(ta0Var, "mainDispatcher");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PagingDataAdapter(DiffUtil.ItemCallback itemCallback, ta0 ta0Var, ta0 ta0Var2, int i, ah0 ah0Var) {
        if ((i & 2) != 0) {
            fi0 fi0Var = ql0.a;
            ta0Var = lz1.a;
        }
        this(itemCallback, ta0Var, (i & 4) != 0 ? ql0.a : ta0Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, VH extends RecyclerView.ViewHolder> void _init_$considerAllowingStateRestoration(PagingDataAdapter<T, VH> pagingDataAdapter) {
        if (pagingDataAdapter.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT || ((PagingDataAdapter) pagingDataAdapter).userSetRestorationPolicy) {
            return;
        }
        pagingDataAdapter.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.ALLOW);
    }

    public final void addLoadStateListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differ.addLoadStateListener(y31Var);
    }

    public final void addOnPagesUpdatedListener(w31<jq3> w31Var) {
        kb.f(w31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differ.addOnPagesUpdatedListener(w31Var);
    }

    public final T getItem(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        return this.differ.getItem(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.differ.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return super.getItemId(i);
    }

    public final tz0<CombinedLoadStates> getLoadStateFlow() {
        return this.loadStateFlow;
    }

    public final tz0<jq3> getOnPagesUpdatedFlow() {
        return this.onPagesUpdatedFlow;
    }

    public final T peek(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
        return this.differ.peek(i);
    }

    public final void refresh() {
        this.differ.refresh();
    }

    public final void removeLoadStateListener(y31<? super CombinedLoadStates, jq3> y31Var) {
        kb.f(y31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differ.removeLoadStateListener(y31Var);
    }

    public final void removeOnPagesUpdatedListener(w31<jq3> w31Var) {
        kb.f(w31Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differ.removeOnPagesUpdatedListener(w31Var);
    }

    public final void retry() {
        this.differ.retry();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable ids are unsupported on PagingDataAdapter.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        kb.f(stateRestorationPolicy, "strategy");
        this.userSetRestorationPolicy = true;
        super.setStateRestorationPolicy(stateRestorationPolicy);
    }

    public final ItemSnapshotList<T> snapshot() {
        return this.differ.snapshot();
    }

    public final Object submitData(PagingData<T> pagingData, x90<? super jq3> x90Var) {
        Object objSubmitData = this.differ.submitData(pagingData, x90Var);
        return objSubmitData == ya0.COROUTINE_SUSPENDED ? objSubmitData : jq3.a;
    }

    public final ConcatAdapter withLoadStateFooter(LoadStateAdapter<?> loadStateAdapter) {
        kb.f(loadStateAdapter, "footer");
        addLoadStateListener(new a(loadStateAdapter));
        return new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this, loadStateAdapter});
    }

    public final ConcatAdapter withLoadStateHeader(LoadStateAdapter<?> loadStateAdapter) {
        kb.f(loadStateAdapter, "header");
        addLoadStateListener(new b(loadStateAdapter));
        return new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{loadStateAdapter, this});
    }

    public final ConcatAdapter withLoadStateHeaderAndFooter(LoadStateAdapter<?> loadStateAdapter, LoadStateAdapter<?> loadStateAdapter2) {
        kb.f(loadStateAdapter, "header");
        kb.f(loadStateAdapter2, "footer");
        addLoadStateListener(new c(loadStateAdapter, loadStateAdapter2));
        return new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{loadStateAdapter, this, loadStateAdapter2});
    }

    public final void submitData(Lifecycle lifecycle, PagingData<T> pagingData) {
        kb.f(lifecycle, "lifecycle");
        kb.f(pagingData, "pagingData");
        this.differ.submitData(lifecycle, pagingData);
    }

    public PagingDataAdapter(DiffUtil.ItemCallback<T> itemCallback, ta0 ta0Var, ta0 ta0Var2) {
        kb.f(itemCallback, "diffCallback");
        kb.f(ta0Var, "mainDispatcher");
        kb.f(ta0Var2, "workerDispatcher");
        AsyncPagingDataDiffer<T> asyncPagingDataDiffer = new AsyncPagingDataDiffer<>(itemCallback, new AdapterListUpdateCallback(this), ta0Var, ta0Var2);
        this.differ = asyncPagingDataDiffer;
        super.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.PREVENT);
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver(this) { // from class: androidx.paging.PagingDataAdapter.1
            public final /* synthetic */ PagingDataAdapter<T, VH> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                PagingDataAdapter._init_$considerAllowingStateRestoration(this.this$0);
                this.this$0.unregisterAdapterDataObserver(this);
                super.onItemRangeInserted(i, i2);
            }
        });
        addLoadStateListener(new y31<CombinedLoadStates, jq3>(this) { // from class: androidx.paging.PagingDataAdapter.2
            private boolean ignoreNextEvent = true;
            public final /* synthetic */ PagingDataAdapter<T, VH> this$0;

            {
                this.this$0 = this;
            }

            @Override // defpackage.y31
            public /* bridge */ /* synthetic */ jq3 invoke(CombinedLoadStates combinedLoadStates) {
                invoke2(combinedLoadStates);
                return jq3.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public void invoke2(CombinedLoadStates combinedLoadStates) {
                kb.f(combinedLoadStates, "loadStates");
                if (this.ignoreNextEvent) {
                    this.ignoreNextEvent = false;
                } else if (combinedLoadStates.getSource().getRefresh() instanceof LoadState.NotLoading) {
                    PagingDataAdapter._init_$considerAllowingStateRestoration(this.this$0);
                    this.this$0.removeLoadStateListener(this);
                }
            }
        });
        this.loadStateFlow = asyncPagingDataDiffer.getLoadStateFlow();
        this.onPagesUpdatedFlow = asyncPagingDataDiffer.getOnPagesUpdatedFlow();
    }
}
