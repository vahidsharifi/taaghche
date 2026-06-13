package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class ViewInfoStore {

    @VisibleForTesting
    public final SimpleArrayMap<RecyclerView.ViewHolder, a> a = new SimpleArrayMap<>();

    @VisibleForTesting
    public final LongSparseArray<RecyclerView.ViewHolder> b = new LongSparseArray<>();

    public interface ProcessCallback {
        void processAppeared(RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void processDisappeared(RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void processPersistent(RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void unused(RecyclerView.ViewHolder viewHolder);
    }

    public static class a {
        public static Pools.Pool<a> d = new Pools.SimplePool(20);
        public int a;

        @Nullable
        public RecyclerView.ItemAnimator.ItemHolderInfo b;

        @Nullable
        public RecyclerView.ItemAnimator.ItemHolderInfo c;

        public static a a() {
            a aVarAcquire = d.acquire();
            return aVarAcquire == null ? new a() : aVarAcquire;
        }

        public static void b(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.release(aVar);
        }
    }

    public final void a(RecyclerView.ViewHolder viewHolder) {
        a aVarA = this.a.get(viewHolder);
        if (aVarA == null) {
            aVarA = a.a();
            this.a.put(viewHolder, aVarA);
        }
        aVarA.a |= 1;
    }

    public final void b(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        a aVarA = this.a.get(viewHolder);
        if (aVarA == null) {
            aVarA = a.a();
            this.a.put(viewHolder, aVarA);
        }
        aVarA.c = itemHolderInfo;
        aVarA.a |= 8;
    }

    public final void c(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        a aVarA = this.a.get(viewHolder);
        if (aVarA == null) {
            aVarA = a.a();
            this.a.put(viewHolder, aVarA);
        }
        aVarA.b = itemHolderInfo;
        aVarA.a |= 4;
    }

    public final RecyclerView.ItemAnimator.ItemHolderInfo d(RecyclerView.ViewHolder viewHolder, int i) {
        a aVarValueAt;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int iIndexOfKey = this.a.indexOfKey(viewHolder);
        if (iIndexOfKey >= 0 && (aVarValueAt = this.a.valueAt(iIndexOfKey)) != null) {
            int i2 = aVarValueAt.a;
            if ((i2 & i) != 0) {
                int i3 = (i ^ (-1)) & i2;
                aVarValueAt.a = i3;
                if (i == 4) {
                    itemHolderInfo = aVarValueAt.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    itemHolderInfo = aVarValueAt.c;
                }
                if ((i3 & 12) == 0) {
                    this.a.removeAt(iIndexOfKey);
                    a.b(aVarValueAt);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }

    public final void e(RecyclerView.ViewHolder viewHolder) {
        a aVar = this.a.get(viewHolder);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    public final void f(RecyclerView.ViewHolder viewHolder) {
        int size = this.b.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (viewHolder == this.b.valueAt(size)) {
                this.b.removeAt(size);
                break;
            }
            size--;
        }
        a aVarRemove = this.a.remove(viewHolder);
        if (aVarRemove != null) {
            a.b(aVarRemove);
        }
    }
}
