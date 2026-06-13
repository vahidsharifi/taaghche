package androidx.paging;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.fp1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;

/* JADX INFO: loaded from: classes.dex */
public abstract class PagedListAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    private final AsyncPagedListDiffer<T> differ;
    private final m41<PagedList<T>, PagedList<T>, jq3> listener;

    public static final class a extends fp1 implements m41<PagedList<T>, PagedList<T>, jq3> {
        public final /* synthetic */ PagedListAdapter<T, VH> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PagedListAdapter<T, VH> pagedListAdapter) {
            super(2);
            this.a = pagedListAdapter;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(Object obj, Object obj2) {
            PagedList<T> pagedList = (PagedList) obj2;
            this.a.onCurrentListChanged(pagedList);
            this.a.onCurrentListChanged((PagedList) obj, pagedList);
            return jq3.a;
        }
    }

    public static final class b extends fp1 implements m41<LoadType, LoadState, jq3> {
        public final /* synthetic */ LoadStateAdapter<?> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LoadStateAdapter<?> loadStateAdapter) {
            super(2);
            this.a = loadStateAdapter;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(LoadType loadType, LoadState loadState) {
            LoadType loadType2 = loadType;
            LoadState loadState2 = loadState;
            kb.f(loadType2, "loadType");
            kb.f(loadState2, "loadState");
            if (loadType2 == LoadType.APPEND) {
                this.a.setLoadState(loadState2);
            }
            return jq3.a;
        }
    }

    public static final class c extends fp1 implements m41<LoadType, LoadState, jq3> {
        public final /* synthetic */ LoadStateAdapter<?> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LoadStateAdapter<?> loadStateAdapter) {
            super(2);
            this.a = loadStateAdapter;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(LoadType loadType, LoadState loadState) {
            LoadType loadType2 = loadType;
            LoadState loadState2 = loadState;
            kb.f(loadType2, "loadType");
            kb.f(loadState2, "loadState");
            if (loadType2 == LoadType.PREPEND) {
                this.a.setLoadState(loadState2);
            }
            return jq3.a;
        }
    }

    public static final class d extends fp1 implements m41<LoadType, LoadState, jq3> {
        public final /* synthetic */ LoadStateAdapter<?> a;
        public final /* synthetic */ LoadStateAdapter<?> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LoadStateAdapter<?> loadStateAdapter, LoadStateAdapter<?> loadStateAdapter2) {
            super(2);
            this.a = loadStateAdapter;
            this.b = loadStateAdapter2;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(LoadType loadType, LoadState loadState) {
            LoadType loadType2 = loadType;
            LoadState loadState2 = loadState;
            kb.f(loadType2, "loadType");
            kb.f(loadState2, "loadState");
            if (loadType2 == LoadType.PREPEND) {
                this.a.setLoadState(loadState2);
            } else if (loadType2 == LoadType.APPEND) {
                this.b.setLoadState(loadState2);
            }
            return jq3.a;
        }
    }

    public PagedListAdapter(DiffUtil.ItemCallback<T> itemCallback) {
        kb.f(itemCallback, "diffCallback");
        a aVar = new a(this);
        this.listener = aVar;
        AsyncPagedListDiffer<T> asyncPagedListDiffer = new AsyncPagedListDiffer<>(this, itemCallback);
        this.differ = asyncPagedListDiffer;
        asyncPagedListDiffer.addPagedListListener(aVar);
    }

    public static /* synthetic */ void getCurrentList$annotations() {
    }

    public static /* synthetic */ void getDiffer$paging_runtime_release$annotations() {
    }

    private static /* synthetic */ void getListener$annotations() {
    }

    public void addLoadStateListener(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differ.addLoadStateListener(m41Var);
    }

    public PagedList<T> getCurrentList() {
        return this.differ.getCurrentList();
    }

    public final AsyncPagedListDiffer<T> getDiffer$paging_runtime_release() {
        return this.differ;
    }

    public T getItem(int i) {
        return this.differ.getItem(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.differ.getItemCount();
    }

    public void onCurrentListChanged(PagedList<T> pagedList) {
    }

    public void onCurrentListChanged(PagedList<T> pagedList, PagedList<T> pagedList2) {
    }

    public void removeLoadStateListener(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.differ.removeLoadStateListener(m41Var);
    }

    public void submitList(PagedList<T> pagedList) {
        this.differ.submitList(pagedList);
    }

    public final ConcatAdapter withLoadStateFooter(LoadStateAdapter<?> loadStateAdapter) {
        kb.f(loadStateAdapter, "footer");
        addLoadStateListener(new b(loadStateAdapter));
        return new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this, loadStateAdapter});
    }

    public final ConcatAdapter withLoadStateHeader(LoadStateAdapter<?> loadStateAdapter) {
        kb.f(loadStateAdapter, "header");
        addLoadStateListener(new c(loadStateAdapter));
        return new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{loadStateAdapter, this});
    }

    public final ConcatAdapter withLoadStateHeaderAndFooter(LoadStateAdapter<?> loadStateAdapter, LoadStateAdapter<?> loadStateAdapter2) {
        kb.f(loadStateAdapter, "header");
        kb.f(loadStateAdapter2, "footer");
        addLoadStateListener(new d(loadStateAdapter, loadStateAdapter2));
        return new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{loadStateAdapter, this, loadStateAdapter2});
    }

    public void submitList(PagedList<T> pagedList, Runnable runnable) {
        this.differ.submitList(pagedList, runnable);
    }

    public PagedListAdapter(AsyncDifferConfig<T> asyncDifferConfig) {
        kb.f(asyncDifferConfig, "config");
        a aVar = new a(this);
        this.listener = aVar;
        AsyncPagedListDiffer<T> asyncPagedListDiffer = new AsyncPagedListDiffer<>(new AdapterListUpdateCallback(this), asyncDifferConfig);
        this.differ = asyncPagedListDiffer;
        asyncPagedListDiffer.addPagedListListener(aVar);
    }
}
