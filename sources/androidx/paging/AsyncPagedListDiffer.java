package androidx.paging;

import androidx.annotation.VisibleForTesting;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.paging.LoadState;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.fp1;
import defpackage.i50;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.oa0;
import defpackage.wn1;
import defpackage.y31;
import defpackage.z41;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class AsyncPagedListDiffer<T> {
    private final AsyncDifferConfig<T> config;
    private final CopyOnWriteArrayList<PagedListListener<T>> listeners;
    private final wn1<jq3> loadStateListener;
    private final List<m41<LoadType, LoadState, jq3>> loadStateListeners;
    private final PagedList.LoadStateManager loadStateManager;
    private Executor mainThreadExecutor;
    private int maxScheduledGeneration;
    private PagedList<T> pagedList;
    private final PagedList.Callback pagedListCallback;
    private PagedList<T> snapshot;
    public ListUpdateCallback updateCallback;

    public interface PagedListListener<T> {
        void onCurrentListChanged(PagedList<T> pagedList, PagedList<T> pagedList2);
    }

    public static final class a<T> implements PagedListListener<T> {
        public final m41<PagedList<T>, PagedList<T>, jq3> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(m41<? super PagedList<T>, ? super PagedList<T>, jq3> m41Var) {
            kb.f(m41Var, "callback");
            this.a = m41Var;
        }

        @Override // androidx.paging.AsyncPagedListDiffer.PagedListListener
        public final void onCurrentListChanged(PagedList<T> pagedList, PagedList<T> pagedList2) {
            this.a.mo4invoke(pagedList, pagedList2);
        }
    }

    public /* synthetic */ class b extends z41 implements m41<LoadType, LoadState, jq3> {
        public b(Object obj) {
            super(2, obj, PagedList.LoadStateManager.class, "setState", "setState(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V");
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(LoadType loadType, LoadState loadState) {
            LoadType loadType2 = loadType;
            LoadState loadState2 = loadState;
            kb.f(loadType2, "p0");
            kb.f(loadState2, "p1");
            ((PagedList.LoadStateManager) this.b).setState(loadType2, loadState2);
            return jq3.a;
        }
    }

    public static final class c extends fp1 implements y31<PagedListListener<T>, Boolean> {
        public final /* synthetic */ m41<PagedList<T>, PagedList<T>, jq3> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(m41<? super PagedList<T>, ? super PagedList<T>, jq3> m41Var) {
            super(1);
            this.a = m41Var;
        }

        @Override // defpackage.y31
        public final Boolean invoke(Object obj) {
            PagedListListener pagedListListener = (PagedListListener) obj;
            return Boolean.valueOf((pagedListListener instanceof a) && ((a) pagedListListener).a == this.a);
        }
    }

    public static final class d implements Runnable {
        public final /* synthetic */ PagedList<T> a;
        public final /* synthetic */ PagedList<T> b;
        public final /* synthetic */ AsyncPagedListDiffer<T> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ PagedList<T> e;
        public final /* synthetic */ RecordingCallback f;
        public final /* synthetic */ Runnable g;

        public static final class a implements Runnable {
            public final /* synthetic */ AsyncPagedListDiffer<T> a;
            public final /* synthetic */ int b;
            public final /* synthetic */ PagedList<T> c;
            public final /* synthetic */ PagedList<T> d;
            public final /* synthetic */ NullPaddedDiffResult e;
            public final /* synthetic */ RecordingCallback f;
            public final /* synthetic */ PagedList<T> g;
            public final /* synthetic */ Runnable h;

            public a(AsyncPagedListDiffer<T> asyncPagedListDiffer, int i, PagedList<T> pagedList, PagedList<T> pagedList2, NullPaddedDiffResult nullPaddedDiffResult, RecordingCallback recordingCallback, PagedList<T> pagedList3, Runnable runnable) {
                this.a = asyncPagedListDiffer;
                this.b = i;
                this.c = pagedList;
                this.d = pagedList2;
                this.e = nullPaddedDiffResult;
                this.f = recordingCallback;
                this.g = pagedList3;
                this.h = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getMaxScheduledGeneration$paging_runtime_release() == this.b) {
                    this.a.latchPagedList$paging_runtime_release(this.c, this.d, this.e, this.f, this.g.lastLoad(), this.h);
                }
            }
        }

        public d(PagedList<T> pagedList, PagedList<T> pagedList2, AsyncPagedListDiffer<T> asyncPagedListDiffer, int i, PagedList<T> pagedList3, RecordingCallback recordingCallback, Runnable runnable) {
            this.a = pagedList;
            this.b = pagedList2;
            this.c = asyncPagedListDiffer;
            this.d = i;
            this.e = pagedList3;
            this.f = recordingCallback;
            this.g = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NullPaddedList<T> nullPaddedList = this.a.getNullPaddedList();
            NullPaddedList<T> nullPaddedList2 = this.b.getNullPaddedList();
            DiffUtil.ItemCallback<T> diffCallback = this.c.getConfig$paging_runtime_release().getDiffCallback();
            kb.e(diffCallback, "config.diffCallback");
            this.c.getMainThreadExecutor$paging_runtime_release().execute(new a(this.c, this.d, this.e, this.b, NullPaddedListDiffHelperKt.computeDiff(nullPaddedList, nullPaddedList2, diffCallback), this.f, this.a, this.g));
        }
    }

    public AsyncPagedListDiffer(RecyclerView.Adapter<?> adapter, DiffUtil.ItemCallback<T> itemCallback) {
        kb.f(adapter, "adapter");
        kb.f(itemCallback, "diffCallback");
        Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
        kb.e(mainThreadExecutor, "getMainThreadExecutor()");
        this.mainThreadExecutor = mainThreadExecutor;
        this.listeners = new CopyOnWriteArrayList<>();
        PagedList.LoadStateManager loadStateManager = new PagedList.LoadStateManager(this) { // from class: androidx.paging.AsyncPagedListDiffer$loadStateManager$1
            public final /* synthetic */ AsyncPagedListDiffer<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.PagedList.LoadStateManager
            public void onStateChanged(LoadType loadType, LoadState loadState) {
                kb.f(loadType, "type");
                kb.f(loadState, "state");
                Iterator<T> it = this.this$0.getLoadStateListeners$paging_runtime_release().iterator();
                while (it.hasNext()) {
                    ((m41) it.next()).mo4invoke(loadType, loadState);
                }
            }
        };
        this.loadStateManager = loadStateManager;
        this.loadStateListener = new b(loadStateManager);
        this.loadStateListeners = new CopyOnWriteArrayList();
        this.pagedListCallback = new PagedList.Callback(this) { // from class: androidx.paging.AsyncPagedListDiffer$pagedListCallback$1
            public final /* synthetic */ AsyncPagedListDiffer<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.PagedList.Callback
            public void onChanged(int i, int i2) {
                this.this$0.getUpdateCallback$paging_runtime_release().onChanged(i, i2, null);
            }

            @Override // androidx.paging.PagedList.Callback
            public void onInserted(int i, int i2) {
                this.this$0.getUpdateCallback$paging_runtime_release().onInserted(i, i2);
            }

            @Override // androidx.paging.PagedList.Callback
            public void onRemoved(int i, int i2) {
                this.this$0.getUpdateCallback$paging_runtime_release().onRemoved(i, i2);
            }
        };
        setUpdateCallback$paging_runtime_release(new AdapterListUpdateCallback(adapter));
        AsyncDifferConfig<T> asyncDifferConfigBuild = new AsyncDifferConfig.Builder(itemCallback).build();
        kb.e(asyncDifferConfigBuild, "Builder(diffCallback).build()");
        this.config = asyncDifferConfigBuild;
    }

    public static /* synthetic */ void getConfig$paging_runtime_release$annotations() {
    }

    public static /* synthetic */ void getCurrentList$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getListeners$paging_runtime_release$annotations() {
    }

    private static /* synthetic */ void getLoadStateManager$annotations() {
    }

    public static /* synthetic */ void getMaxScheduledGeneration$paging_runtime_release$annotations() {
    }

    private static /* synthetic */ void getPagedList$annotations() {
    }

    private static /* synthetic */ void getPagedListCallback$annotations() {
    }

    private static /* synthetic */ void getSnapshot$annotations() {
    }

    private final void onCurrentListChanged(PagedList<T> pagedList, PagedList<T> pagedList2, Runnable runnable) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((PagedListListener) it.next()).onCurrentListChanged(pagedList, pagedList2);
        }
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    public void addLoadStateListener(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PagedList<T> pagedList = this.pagedList;
        if (pagedList != null) {
            pagedList.addWeakLoadStateListener(m41Var);
        } else {
            this.loadStateManager.dispatchCurrentLoadState(m41Var);
        }
        this.loadStateListeners.add(m41Var);
    }

    public void addPagedListListener(PagedListListener<T> pagedListListener) {
        kb.f(pagedListListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listeners.add(pagedListListener);
    }

    public final AsyncDifferConfig<T> getConfig$paging_runtime_release() {
        return this.config;
    }

    public PagedList<T> getCurrentList() {
        PagedList<T> pagedList = this.snapshot;
        return pagedList == null ? this.pagedList : pagedList;
    }

    public T getItem(int i) {
        PagedList<T> pagedList = this.snapshot;
        PagedList<T> pagedList2 = this.pagedList;
        if (pagedList != null) {
            return pagedList.get(i);
        }
        if (pagedList2 == null) {
            throw new IndexOutOfBoundsException("Item count is zero, getItem() call is invalid");
        }
        pagedList2.loadAround(i);
        return pagedList2.get(i);
    }

    public int getItemCount() {
        PagedList<T> currentList = getCurrentList();
        if (currentList == null) {
            return 0;
        }
        return currentList.size();
    }

    public final CopyOnWriteArrayList<PagedListListener<T>> getListeners$paging_runtime_release() {
        return this.listeners;
    }

    public final List<m41<LoadType, LoadState, jq3>> getLoadStateListeners$paging_runtime_release() {
        return this.loadStateListeners;
    }

    public final Executor getMainThreadExecutor$paging_runtime_release() {
        return this.mainThreadExecutor;
    }

    public final int getMaxScheduledGeneration$paging_runtime_release() {
        return this.maxScheduledGeneration;
    }

    public final ListUpdateCallback getUpdateCallback$paging_runtime_release() {
        ListUpdateCallback listUpdateCallback = this.updateCallback;
        if (listUpdateCallback != null) {
            return listUpdateCallback;
        }
        kb.m("updateCallback");
        throw null;
    }

    public final void latchPagedList$paging_runtime_release(PagedList<T> pagedList, PagedList<T> pagedList2, NullPaddedDiffResult nullPaddedDiffResult, RecordingCallback recordingCallback, int i, Runnable runnable) {
        kb.f(pagedList, "newList");
        kb.f(pagedList2, "diffSnapshot");
        kb.f(nullPaddedDiffResult, "diffResult");
        kb.f(recordingCallback, "recordingCallback");
        PagedList<T> pagedList3 = this.snapshot;
        if (pagedList3 == null || this.pagedList != null) {
            throw new IllegalStateException("must be in snapshot state to apply diff");
        }
        this.pagedList = pagedList;
        pagedList.addWeakLoadStateListener((m41) this.loadStateListener);
        this.snapshot = null;
        NullPaddedListDiffHelperKt.dispatchDiff(pagedList3.getNullPaddedList(), getUpdateCallback$paging_runtime_release(), pagedList2.getNullPaddedList(), nullPaddedDiffResult);
        recordingCallback.dispatchRecordingTo(this.pagedListCallback);
        pagedList.addWeakCallback(this.pagedListCallback);
        if (!pagedList.isEmpty()) {
            pagedList.loadAround(oa0.e(NullPaddedListDiffHelperKt.transformAnchorIndex(pagedList3.getNullPaddedList(), nullPaddedDiffResult, pagedList2.getNullPaddedList(), i), pagedList.size() - 1));
        }
        onCurrentListChanged(pagedList3, this.pagedList, runnable);
    }

    public void removeLoadStateListener(m41<? super LoadType, ? super LoadState, jq3> m41Var) {
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.loadStateListeners.remove(m41Var);
        PagedList<T> pagedList = this.pagedList;
        if (pagedList == null) {
            return;
        }
        pagedList.removeWeakLoadStateListener(m41Var);
    }

    public void removePagedListListener(PagedListListener<T> pagedListListener) {
        kb.f(pagedListListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listeners.remove(pagedListListener);
    }

    public final void setMainThreadExecutor$paging_runtime_release(Executor executor) {
        kb.f(executor, "<set-?>");
        this.mainThreadExecutor = executor;
    }

    public final void setMaxScheduledGeneration$paging_runtime_release(int i) {
        this.maxScheduledGeneration = i;
    }

    public final void setUpdateCallback$paging_runtime_release(ListUpdateCallback listUpdateCallback) {
        kb.f(listUpdateCallback, "<set-?>");
        this.updateCallback = listUpdateCallback;
    }

    public void submitList(PagedList<T> pagedList) {
        submitList(pagedList, null);
    }

    public final void addPagedListListener(m41<? super PagedList<T>, ? super PagedList<T>, jq3> m41Var) {
        kb.f(m41Var, "callback");
        this.listeners.add(new a(m41Var));
    }

    public final void removePagedListListener(m41<? super PagedList<T>, ? super PagedList<T>, jq3> m41Var) {
        kb.f(m41Var, "callback");
        i50.u(this.listeners, new c(m41Var));
    }

    public void submitList(PagedList<T> pagedList, Runnable runnable) {
        int i = this.maxScheduledGeneration + 1;
        this.maxScheduledGeneration = i;
        PagedList<T> pagedList2 = this.pagedList;
        if (pagedList == pagedList2) {
            if (runnable == null) {
                return;
            }
            runnable.run();
            return;
        }
        if (pagedList2 != null && (pagedList instanceof InitialPagedList)) {
            pagedList2.removeWeakCallback(this.pagedListCallback);
            pagedList2.removeWeakLoadStateListener((m41) this.loadStateListener);
            this.loadStateManager.setState(LoadType.REFRESH, LoadState.Loading.INSTANCE);
            this.loadStateManager.setState(LoadType.PREPEND, new LoadState.NotLoading(false));
            this.loadStateManager.setState(LoadType.APPEND, new LoadState.NotLoading(false));
            if (runnable == null) {
                return;
            }
            runnable.run();
            return;
        }
        PagedList<T> currentList = getCurrentList();
        if (pagedList == null) {
            int itemCount = getItemCount();
            if (pagedList2 != null) {
                pagedList2.removeWeakCallback(this.pagedListCallback);
                pagedList2.removeWeakLoadStateListener((m41) this.loadStateListener);
                this.pagedList = null;
            } else if (this.snapshot != null) {
                this.snapshot = null;
            }
            getUpdateCallback$paging_runtime_release().onRemoved(0, itemCount);
            onCurrentListChanged(currentList, null, runnable);
            return;
        }
        if (getCurrentList() == null) {
            this.pagedList = pagedList;
            pagedList.addWeakLoadStateListener((m41) this.loadStateListener);
            pagedList.addWeakCallback(this.pagedListCallback);
            getUpdateCallback$paging_runtime_release().onInserted(0, pagedList.size());
            onCurrentListChanged(null, pagedList, runnable);
            return;
        }
        PagedList<T> pagedList3 = this.pagedList;
        if (pagedList3 != null) {
            pagedList3.removeWeakCallback(this.pagedListCallback);
            pagedList3.removeWeakLoadStateListener((m41) this.loadStateListener);
            this.snapshot = (PagedList) pagedList3.snapshot();
            this.pagedList = null;
        }
        PagedList<T> pagedList4 = this.snapshot;
        if (pagedList4 == null || this.pagedList != null) {
            throw new IllegalStateException("must be in snapshot state to diff");
        }
        PagedList pagedList5 = (PagedList) pagedList.snapshot();
        RecordingCallback recordingCallback = new RecordingCallback();
        pagedList.addWeakCallback(recordingCallback);
        this.config.getBackgroundThreadExecutor().execute(new d(pagedList4, pagedList5, this, i, pagedList, recordingCallback, runnable));
    }

    public AsyncPagedListDiffer(ListUpdateCallback listUpdateCallback, AsyncDifferConfig<T> asyncDifferConfig) {
        kb.f(listUpdateCallback, "listUpdateCallback");
        kb.f(asyncDifferConfig, "config");
        Executor mainThreadExecutor = ArchTaskExecutor.getMainThreadExecutor();
        kb.e(mainThreadExecutor, "getMainThreadExecutor()");
        this.mainThreadExecutor = mainThreadExecutor;
        this.listeners = new CopyOnWriteArrayList<>();
        PagedList.LoadStateManager loadStateManager = new PagedList.LoadStateManager(this) { // from class: androidx.paging.AsyncPagedListDiffer$loadStateManager$1
            public final /* synthetic */ AsyncPagedListDiffer<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.PagedList.LoadStateManager
            public void onStateChanged(LoadType loadType, LoadState loadState) {
                kb.f(loadType, "type");
                kb.f(loadState, "state");
                Iterator<T> it = this.this$0.getLoadStateListeners$paging_runtime_release().iterator();
                while (it.hasNext()) {
                    ((m41) it.next()).mo4invoke(loadType, loadState);
                }
            }
        };
        this.loadStateManager = loadStateManager;
        this.loadStateListener = new b(loadStateManager);
        this.loadStateListeners = new CopyOnWriteArrayList();
        this.pagedListCallback = new PagedList.Callback(this) { // from class: androidx.paging.AsyncPagedListDiffer$pagedListCallback$1
            public final /* synthetic */ AsyncPagedListDiffer<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.paging.PagedList.Callback
            public void onChanged(int i, int i2) {
                this.this$0.getUpdateCallback$paging_runtime_release().onChanged(i, i2, null);
            }

            @Override // androidx.paging.PagedList.Callback
            public void onInserted(int i, int i2) {
                this.this$0.getUpdateCallback$paging_runtime_release().onInserted(i, i2);
            }

            @Override // androidx.paging.PagedList.Callback
            public void onRemoved(int i, int i2) {
                this.this$0.getUpdateCallback$paging_runtime_release().onRemoved(i, i2);
            }
        };
        setUpdateCallback$paging_runtime_release(listUpdateCallback);
        this.config = asyncDifferConfig;
    }
}
