package androidx.recyclerview.widget;

import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;

/* JADX INFO: loaded from: classes.dex */
public class AsyncListUtil<T> {
    public static final boolean DEBUG = false;
    public static final String TAG = "AsyncListUtil";
    public boolean mAllowScrollHints;
    private final ThreadUtil.BackgroundCallback<T> mBackgroundCallback;
    public final ThreadUtil.BackgroundCallback<T> mBackgroundProxy;
    public final DataCallback<T> mDataCallback;
    private final ThreadUtil.MainThreadCallback<T> mMainThreadCallback;
    public final ThreadUtil.MainThreadCallback<T> mMainThreadProxy;
    public final Class<T> mTClass;
    public final TileList<T> mTileList;
    public final int mTileSize;
    public final ViewCallback mViewCallback;
    public final int[] mTmpRange = new int[2];
    public final int[] mPrevRange = new int[2];
    public final int[] mTmpRangeExtended = new int[2];
    private int mScrollHint = 0;
    public int mItemCount = 0;
    public int mDisplayedGeneration = 0;
    public int mRequestedGeneration = 0;
    public final SparseIntArray mMissingPositions = new SparseIntArray();

    public static abstract class DataCallback<T> {
        @WorkerThread
        public abstract void fillData(@NonNull T[] tArr, int i, int i2);

        @WorkerThread
        public int getMaxCachedTiles() {
            return 10;
        }

        @WorkerThread
        public void recycleData(@NonNull T[] tArr, int i) {
        }

        @WorkerThread
        public abstract int refreshData();
    }

    public static abstract class ViewCallback {
        public static final int HINT_SCROLL_ASC = 2;
        public static final int HINT_SCROLL_DESC = 1;
        public static final int HINT_SCROLL_NONE = 0;

        @UiThread
        public void extendRangeInto(@NonNull int[] iArr, @NonNull int[] iArr2, int i) {
            int i2 = (iArr[1] - iArr[0]) + 1;
            int i3 = i2 / 2;
            iArr2[0] = iArr[0] - (i == 1 ? i2 : i3);
            int i4 = iArr[1];
            if (i != 2) {
                i2 = i3;
            }
            iArr2[1] = i4 + i2;
        }

        @UiThread
        public abstract void getItemRangeInto(@NonNull int[] iArr);

        @UiThread
        public abstract void onDataRefresh();

        @UiThread
        public abstract void onItemLoaded(int i);
    }

    public class a implements ThreadUtil.MainThreadCallback<T> {
        public a() {
        }

        public final boolean a(int i) {
            return i == AsyncListUtil.this.mRequestedGeneration;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void addTile(int i, TileList.Tile<T> tile) {
            TileList.Tile<T> tile2;
            if (!a(i)) {
                AsyncListUtil.this.mBackgroundProxy.recycleTile(tile);
                return;
            }
            TileList<T> tileList = AsyncListUtil.this.mTileList;
            int iIndexOfKey = tileList.b.indexOfKey(tile.mStartPosition);
            if (iIndexOfKey < 0) {
                tileList.b.put(tile.mStartPosition, tile);
                tile2 = null;
            } else {
                TileList.Tile<T> tileValueAt = tileList.b.valueAt(iIndexOfKey);
                tileList.b.setValueAt(iIndexOfKey, tile);
                if (tileList.c == tileValueAt) {
                    tileList.c = tile;
                }
                tile2 = tileValueAt;
            }
            if (tile2 != null) {
                AsyncListUtil.this.mBackgroundProxy.recycleTile(tile2);
            }
            int i2 = tile.mStartPosition + tile.mItemCount;
            int i3 = 0;
            while (i3 < AsyncListUtil.this.mMissingPositions.size()) {
                int iKeyAt = AsyncListUtil.this.mMissingPositions.keyAt(i3);
                if (tile.mStartPosition > iKeyAt || iKeyAt >= i2) {
                    i3++;
                } else {
                    AsyncListUtil.this.mMissingPositions.removeAt(i3);
                    AsyncListUtil.this.mViewCallback.onItemLoaded(iKeyAt);
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void removeTile(int i, int i2) {
            if (a(i)) {
                TileList<T> tileList = AsyncListUtil.this.mTileList;
                TileList.Tile<T> tile = tileList.b.get(i2);
                if (tileList.c == tile) {
                    tileList.c = null;
                }
                tileList.b.delete(i2);
                if (tile == null) {
                    return;
                }
                AsyncListUtil.this.mBackgroundProxy.recycleTile(tile);
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void updateItemCount(int i, int i2) {
            if (a(i)) {
                AsyncListUtil asyncListUtil = AsyncListUtil.this;
                asyncListUtil.mItemCount = i2;
                asyncListUtil.mViewCallback.onDataRefresh();
                AsyncListUtil asyncListUtil2 = AsyncListUtil.this;
                asyncListUtil2.mDisplayedGeneration = asyncListUtil2.mRequestedGeneration;
                int i3 = 0;
                while (i3 < AsyncListUtil.this.mTileList.b.size()) {
                    AsyncListUtil asyncListUtil3 = AsyncListUtil.this;
                    ThreadUtil.BackgroundCallback<T> backgroundCallback = asyncListUtil3.mBackgroundProxy;
                    TileList<T> tileList = asyncListUtil3.mTileList;
                    tileList.getClass();
                    backgroundCallback.recycleTile((i3 < 0 || i3 >= tileList.b.size()) ? null : tileList.b.valueAt(i3));
                    i3++;
                }
                AsyncListUtil.this.mTileList.b.clear();
                AsyncListUtil asyncListUtil4 = AsyncListUtil.this;
                asyncListUtil4.mAllowScrollHints = false;
                asyncListUtil4.updateRange();
            }
        }
    }

    public class b implements ThreadUtil.BackgroundCallback<T> {
        public TileList.Tile<T> a;
        public final SparseBooleanArray b = new SparseBooleanArray();
        public int c;
        public int d;
        public int e;
        public int f;

        public b() {
        }

        public final int a(int i) {
            return i - (i % AsyncListUtil.this.mTileSize);
        }

        public final void b(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                AsyncListUtil.this.mBackgroundProxy.loadTile(z ? (i2 + i) - i4 : i4, i3);
                i4 += AsyncListUtil.this.mTileSize;
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void loadTile(int i, int i2) {
            if (this.b.get(i)) {
                return;
            }
            TileList.Tile<T> tile = this.a;
            if (tile != null) {
                this.a = tile.mNext;
            } else {
                AsyncListUtil asyncListUtil = AsyncListUtil.this;
                tile = new TileList.Tile<>(asyncListUtil.mTClass, asyncListUtil.mTileSize);
            }
            tile.mStartPosition = i;
            int iMin = Math.min(AsyncListUtil.this.mTileSize, this.d - i);
            tile.mItemCount = iMin;
            AsyncListUtil.this.mDataCallback.fillData(tile.mItems, tile.mStartPosition, iMin);
            int maxCachedTiles = AsyncListUtil.this.mDataCallback.getMaxCachedTiles();
            while (this.b.size() >= maxCachedTiles) {
                int iKeyAt = this.b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.b;
                int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i3 = this.e - iKeyAt;
                int i4 = iKeyAt2 - this.f;
                if (i3 > 0 && (i3 >= i4 || i2 == 2)) {
                    this.b.delete(iKeyAt);
                    AsyncListUtil.this.mMainThreadProxy.removeTile(this.c, iKeyAt);
                } else {
                    if (i4 <= 0 || (i3 >= i4 && i2 != 1)) {
                        break;
                    }
                    this.b.delete(iKeyAt2);
                    AsyncListUtil.this.mMainThreadProxy.removeTile(this.c, iKeyAt2);
                }
            }
            this.b.put(tile.mStartPosition, true);
            AsyncListUtil.this.mMainThreadProxy.addTile(this.c, tile);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void recycleTile(TileList.Tile<T> tile) {
            AsyncListUtil.this.mDataCallback.recycleData(tile.mItems, tile.mItemCount);
            tile.mNext = this.a;
            this.a = tile;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void refresh(int i) {
            this.c = i;
            this.b.clear();
            int iRefreshData = AsyncListUtil.this.mDataCallback.refreshData();
            this.d = iRefreshData;
            AsyncListUtil.this.mMainThreadProxy.updateItemCount(this.c, iRefreshData);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void updateRange(int i, int i2, int i3, int i4, int i5) {
            if (i > i2) {
                return;
            }
            int iA = a(i);
            int iA2 = a(i2);
            this.e = a(i3);
            int iA3 = a(i4);
            this.f = iA3;
            if (i5 == 1) {
                b(this.e, iA2, i5, true);
                b(iA2 + AsyncListUtil.this.mTileSize, this.f, i5, false);
            } else {
                b(iA, iA3, i5, false);
                b(this.e, iA - AsyncListUtil.this.mTileSize, i5, true);
            }
        }
    }

    public AsyncListUtil(@NonNull Class<T> cls, int i, @NonNull DataCallback<T> dataCallback, @NonNull ViewCallback viewCallback) {
        a aVar = new a();
        this.mMainThreadCallback = aVar;
        b bVar = new b();
        this.mBackgroundCallback = bVar;
        this.mTClass = cls;
        this.mTileSize = i;
        this.mDataCallback = dataCallback;
        this.mViewCallback = viewCallback;
        this.mTileList = new TileList<>(i);
        this.mMainThreadProxy = new f(aVar);
        this.mBackgroundProxy = new g(bVar);
        refresh();
    }

    private boolean isRefreshPending() {
        return this.mRequestedGeneration != this.mDisplayedGeneration;
    }

    @Nullable
    public T getItem(int i) {
        T byPosition;
        if (i < 0 || i >= this.mItemCount) {
            throw new IndexOutOfBoundsException(i + " is not within 0 and " + this.mItemCount);
        }
        TileList<T> tileList = this.mTileList;
        TileList.Tile<T> tile = tileList.c;
        if (tile == null || !tile.containsPosition(i)) {
            int iIndexOfKey = tileList.b.indexOfKey(i - (i % tileList.a));
            if (iIndexOfKey < 0) {
                byPosition = null;
            } else {
                tileList.c = tileList.b.valueAt(iIndexOfKey);
                byPosition = tileList.c.getByPosition(i);
            }
        } else {
            byPosition = tileList.c.getByPosition(i);
        }
        if (byPosition == null && !isRefreshPending()) {
            this.mMissingPositions.put(i, 0);
        }
        return byPosition;
    }

    public int getItemCount() {
        return this.mItemCount;
    }

    public void log(String str, Object... objArr) {
        String.format(str, objArr);
    }

    public void onRangeChanged() {
        if (isRefreshPending()) {
            return;
        }
        updateRange();
        this.mAllowScrollHints = true;
    }

    public void refresh() {
        this.mMissingPositions.clear();
        ThreadUtil.BackgroundCallback<T> backgroundCallback = this.mBackgroundProxy;
        int i = this.mRequestedGeneration + 1;
        this.mRequestedGeneration = i;
        backgroundCallback.refresh(i);
    }

    public void updateRange() {
        this.mViewCallback.getItemRangeInto(this.mTmpRange);
        int[] iArr = this.mTmpRange;
        if (iArr[0] > iArr[1] || iArr[0] < 0 || iArr[1] >= this.mItemCount) {
            return;
        }
        if (this.mAllowScrollHints) {
            int i = iArr[0];
            int[] iArr2 = this.mPrevRange;
            if (i > iArr2[1] || iArr2[0] > iArr[1]) {
                this.mScrollHint = 0;
            } else if (iArr[0] < iArr2[0]) {
                this.mScrollHint = 1;
            } else if (iArr[0] > iArr2[0]) {
                this.mScrollHint = 2;
            }
        } else {
            this.mScrollHint = 0;
        }
        int[] iArr3 = this.mPrevRange;
        iArr3[0] = iArr[0];
        iArr3[1] = iArr[1];
        this.mViewCallback.extendRangeInto(iArr, this.mTmpRangeExtended, this.mScrollHint);
        int[] iArr4 = this.mTmpRangeExtended;
        iArr4[0] = Math.min(this.mTmpRange[0], Math.max(iArr4[0], 0));
        int[] iArr5 = this.mTmpRangeExtended;
        iArr5[1] = Math.max(this.mTmpRange[1], Math.min(iArr5[1], this.mItemCount - 1));
        ThreadUtil.BackgroundCallback<T> backgroundCallback = this.mBackgroundProxy;
        int[] iArr6 = this.mTmpRange;
        int i2 = iArr6[0];
        int i3 = iArr6[1];
        int[] iArr7 = this.mTmpRangeExtended;
        backgroundCallback.updateRange(i2, i3, iArr7[0], iArr7[1], this.mScrollHint);
    }
}
