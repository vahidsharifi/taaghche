package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.wc0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiffUtil {
    private static final Comparator<c> DIAGONAL_COMPARATOR = new a();

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        @Nullable
        public Object getChangePayload(int i, int i2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_MASK = 15;
        private static final int FLAG_MOVED = 12;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 4;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final List<c> mDiagonals;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;

        public DiffResult(Callback callback, List<c> list, int[] iArr, int[] iArr2, boolean z) {
            this.mDiagonals = list;
            this.mOldItemStatuses = iArr;
            this.mNewItemStatuses = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.mCallback = callback;
            this.mOldListSize = callback.getOldListSize();
            this.mNewListSize = callback.getNewListSize();
            this.mDetectMoves = z;
            addEdgeDiagonals();
            findMatchingItems();
        }

        private void addEdgeDiagonals() {
            c cVar = this.mDiagonals.isEmpty() ? null : this.mDiagonals.get(0);
            if (cVar == null || cVar.a != 0 || cVar.b != 0) {
                this.mDiagonals.add(0, new c(0, 0, 0));
            }
            this.mDiagonals.add(new c(this.mOldListSize, this.mNewListSize, 0));
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
        
            r2 = r3.c + r4;
            r1 = r1 + 1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void findMatchingAddition(int r6) {
            /*
                r5 = this;
                java.util.List<androidx.recyclerview.widget.DiffUtil$c> r0 = r5.mDiagonals
                int r0 = r0.size()
                r1 = 0
                r2 = 0
            L8:
                if (r1 >= r0) goto L48
                java.util.List<androidx.recyclerview.widget.DiffUtil$c> r3 = r5.mDiagonals
                java.lang.Object r3 = r3.get(r1)
                androidx.recyclerview.widget.DiffUtil$c r3 = (androidx.recyclerview.widget.DiffUtil.c) r3
            L12:
                int r4 = r3.b
                if (r2 >= r4) goto L42
                int[] r4 = r5.mNewItemStatuses
                r4 = r4[r2]
                if (r4 != 0) goto L3f
                androidx.recyclerview.widget.DiffUtil$Callback r4 = r5.mCallback
                boolean r4 = r4.areItemsTheSame(r6, r2)
                if (r4 == 0) goto L3f
                androidx.recyclerview.widget.DiffUtil$Callback r0 = r5.mCallback
                boolean r0 = r0.areContentsTheSame(r6, r2)
                r1 = 4
                if (r0 == 0) goto L30
                r0 = 8
                goto L31
            L30:
                r0 = 4
            L31:
                int[] r3 = r5.mOldItemStatuses
                int r4 = r2 << 4
                r4 = r4 | r0
                r3[r6] = r4
                int[] r3 = r5.mNewItemStatuses
                int r6 = r6 << r1
                r6 = r6 | r0
                r3[r2] = r6
                return
            L3f:
                int r2 = r2 + 1
                goto L12
            L42:
                int r2 = r3.c
                int r2 = r2 + r4
                int r1 = r1 + 1
                goto L8
            L48:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.DiffResult.findMatchingAddition(int):void");
        }

        private void findMatchingItems() {
            for (c cVar : this.mDiagonals) {
                for (int i = 0; i < cVar.c; i++) {
                    int i2 = cVar.a + i;
                    int i3 = cVar.b + i;
                    int i4 = this.mCallback.areContentsTheSame(i2, i3) ? 1 : 2;
                    this.mOldItemStatuses[i2] = (i3 << 4) | i4;
                    this.mNewItemStatuses[i3] = (i2 << 4) | i4;
                }
            }
            if (this.mDetectMoves) {
                findMoveMatches();
            }
        }

        private void findMoveMatches() {
            int i;
            int i2 = 0;
            for (c cVar : this.mDiagonals) {
                while (true) {
                    i = cVar.a;
                    if (i2 < i) {
                        if (this.mOldItemStatuses[i2] == 0) {
                            findMatchingAddition(i2);
                        }
                        i2++;
                    }
                }
                i2 = cVar.c + i;
            }
        }

        @Nullable
        private static d getPostponedUpdate(Collection<d> collection, int i, boolean z) {
            d next;
            Iterator<d> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.a == i && next.c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                d next2 = it.next();
                if (z) {
                    next2.b--;
                } else {
                    next2.b++;
                }
            }
            return next;
        }

        public int convertNewPositionToOld(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
            if (i < 0 || i >= this.mNewListSize) {
                StringBuilder sbE = wc0.e("Index out of bounds - passed position = ", i, ", new list size = ");
                sbE.append(this.mNewListSize);
                throw new IndexOutOfBoundsException(sbE.toString());
            }
            int i2 = this.mNewItemStatuses[i];
            if ((i2 & 15) == 0) {
                return -1;
            }
            return i2 >> 4;
        }

        public int convertOldPositionToNew(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i) {
            if (i < 0 || i >= this.mOldListSize) {
                StringBuilder sbE = wc0.e("Index out of bounds - passed position = ", i, ", old list size = ");
                sbE.append(this.mOldListSize);
                throw new IndexOutOfBoundsException(sbE.toString());
            }
            int i2 = this.mOldItemStatuses[i];
            if ((i2 & 15) == 0) {
                return -1;
            }
            return i2 >> 4;
        }

        public void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
        }

        public void dispatchUpdatesTo(@NonNull ListUpdateCallback listUpdateCallback) {
            int i;
            BatchingListUpdateCallback batchingListUpdateCallback = listUpdateCallback instanceof BatchingListUpdateCallback ? (BatchingListUpdateCallback) listUpdateCallback : new BatchingListUpdateCallback(listUpdateCallback);
            int i2 = this.mOldListSize;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.mOldListSize;
            int i4 = this.mNewListSize;
            for (int size = this.mDiagonals.size() - 1; size >= 0; size--) {
                c cVar = this.mDiagonals.get(size);
                int i5 = cVar.a;
                int i6 = cVar.c;
                int i7 = i5 + i6;
                int i8 = cVar.b + i6;
                while (true) {
                    if (i3 <= i7) {
                        break;
                    }
                    i3--;
                    int i9 = this.mOldItemStatuses[i3];
                    if ((i9 & 12) != 0) {
                        int i10 = i9 >> 4;
                        d postponedUpdate = getPostponedUpdate(arrayDeque, i10, false);
                        if (postponedUpdate != null) {
                            int i11 = (i2 - postponedUpdate.b) - 1;
                            batchingListUpdateCallback.onMoved(i3, i11);
                            if ((i9 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i11, 1, this.mCallback.getChangePayload(i3, i10));
                            }
                        } else {
                            arrayDeque.add(new d(i3, (i2 - i3) - 1, true));
                        }
                    } else {
                        batchingListUpdateCallback.onRemoved(i3, 1);
                        i2--;
                    }
                }
                while (i4 > i8) {
                    i4--;
                    int i12 = this.mNewItemStatuses[i4];
                    if ((i12 & 12) != 0) {
                        int i13 = i12 >> 4;
                        d postponedUpdate2 = getPostponedUpdate(arrayDeque, i13, true);
                        if (postponedUpdate2 == null) {
                            arrayDeque.add(new d(i4, i2 - i3, false));
                        } else {
                            batchingListUpdateCallback.onMoved((i2 - postponedUpdate2.b) - 1, i3);
                            if ((i12 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i3, 1, this.mCallback.getChangePayload(i13, i4));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.onInserted(i3, 1);
                        i2++;
                    }
                }
                int i14 = cVar.a;
                int i15 = cVar.b;
                for (i = 0; i < cVar.c; i++) {
                    if ((this.mOldItemStatuses[i14] & 15) == 2) {
                        batchingListUpdateCallback.onChanged(i14, 1, this.mCallback.getChangePayload(i14, i15));
                    }
                    i14++;
                    i15++;
                }
                i3 = cVar.a;
                i4 = cVar.b;
            }
            batchingListUpdateCallback.dispatchLastEvent();
        }
    }

    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(@NonNull T t, @NonNull T t2);

        public abstract boolean areItemsTheSame(@NonNull T t, @NonNull T t2);

        @Nullable
        public Object getChangePayload(@NonNull T t, @NonNull T t2) {
            return null;
        }
    }

    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            return cVar.a - cVar2.a;
        }
    }

    public static class b {
        public final int[] a;
        public final int b;

        public b(int i) {
            int[] iArr = new int[i];
            this.a = iArr;
            this.b = iArr.length / 2;
        }

        public final int a(int i) {
            return this.a[i + this.b];
        }

        public final void b(int i, int i2) {
            this.a[i + this.b] = i2;
        }
    }

    public static class c {
        public final int a;
        public final int b;
        public final int c;

        public c(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static class d {
        public int a;
        public int b;
        public boolean c;

        public d(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    public static class e {
        public int a;
        public int b;
        public int c;
        public int d;

        public e() {
        }

        public e(int i, int i2) {
            this.a = 0;
            this.b = i;
            this.c = 0;
            this.d = i2;
        }
    }

    public static class f {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;

        public final int a() {
            return Math.min(this.c - this.a, this.d - this.b);
        }
    }

    private DiffUtil() {
    }

    @Nullable
    private static f backward(e eVar, Callback callback, b bVar, b bVar2, int i) {
        int iA;
        int i2;
        int i3;
        int i4 = eVar.b;
        int i5 = eVar.a;
        int i6 = eVar.d;
        int i7 = eVar.c;
        boolean z = ((i4 - i5) - (i6 - i7)) % 2 == 0;
        int i8 = (i4 - i5) - (i6 - i7);
        int i9 = -i;
        for (int i10 = i9; i10 <= i; i10 += 2) {
            if (i10 == i9 || (i10 != i && bVar2.a(i10 + 1) < bVar2.a(i10 - 1))) {
                iA = bVar2.a(i10 + 1);
                i2 = iA;
            } else {
                iA = bVar2.a(i10 - 1);
                i2 = iA - 1;
            }
            int i11 = eVar.d - ((eVar.b - i2) - i10);
            int i12 = (i == 0 || i2 != iA) ? i11 : i11 + 1;
            while (i2 > eVar.a && i11 > eVar.c && callback.areItemsTheSame(i2 - 1, i11 - 1)) {
                i2--;
                i11--;
            }
            bVar2.b(i10, i2);
            if (z && (i3 = i8 - i10) >= i9 && i3 <= i && bVar.a(i3) >= i2) {
                f fVar = new f();
                fVar.a = i2;
                fVar.b = i11;
                fVar.c = iA;
                fVar.d = i12;
                fVar.e = true;
                return fVar;
            }
        }
        return null;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback) {
        return calculateDiff(callback, true);
    }

    @Nullable
    private static f forward(e eVar, Callback callback, b bVar, b bVar2, int i) {
        int iA;
        int i2;
        int i3;
        boolean z = Math.abs((eVar.b - eVar.a) - (eVar.d - eVar.c)) % 2 == 1;
        int i4 = (eVar.b - eVar.a) - (eVar.d - eVar.c);
        int i5 = -i;
        for (int i6 = i5; i6 <= i; i6 += 2) {
            if (i6 == i5 || (i6 != i && bVar.a(i6 + 1) > bVar.a(i6 - 1))) {
                iA = bVar.a(i6 + 1);
                i2 = iA;
            } else {
                iA = bVar.a(i6 - 1);
                i2 = iA + 1;
            }
            int i7 = ((i2 - eVar.a) + eVar.c) - i6;
            int i8 = (i == 0 || i2 != iA) ? i7 : i7 - 1;
            while (i2 < eVar.b && i7 < eVar.d && callback.areItemsTheSame(i2, i7)) {
                i2++;
                i7++;
            }
            bVar.b(i6, i2);
            if (z && (i3 = i4 - i6) >= i5 + 1 && i3 <= i - 1 && bVar2.a(i3) <= i2) {
                f fVar = new f();
                fVar.a = iA;
                fVar.b = i8;
                fVar.c = i2;
                fVar.d = i7;
                fVar.e = false;
                return fVar;
            }
        }
        return null;
    }

    @Nullable
    private static f midPoint(e eVar, Callback callback, b bVar, b bVar2) {
        int i = eVar.b;
        int i2 = eVar.a;
        if (i - i2 >= 1) {
            int i3 = eVar.d;
            int i4 = eVar.c;
            if (i3 - i4 >= 1) {
                int i5 = (((i3 - i4) + (i - i2)) + 1) / 2;
                bVar.b(1, i2);
                bVar2.b(1, eVar.b);
                for (int i6 = 0; i6 < i5; i6++) {
                    f fVarForward = forward(eVar, callback, bVar, bVar2, i6);
                    if (fVarForward != null) {
                        return fVarForward;
                    }
                    f fVarBackward = backward(eVar, callback, bVar, bVar2, i6);
                    if (fVarBackward != null) {
                        return fVarBackward;
                    }
                }
            }
        }
        return null;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback, boolean z) {
        c cVar;
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new e(oldListSize, newListSize));
        int i = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        b bVar = new b(i);
        b bVar2 = new b(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            e eVar = (e) arrayList2.remove(arrayList2.size() - 1);
            f fVarMidPoint = midPoint(eVar, callback, bVar, bVar2);
            if (fVarMidPoint != null) {
                if (fVarMidPoint.a() > 0) {
                    int i2 = fVarMidPoint.d;
                    int i3 = fVarMidPoint.b;
                    int i4 = i2 - i3;
                    int i5 = fVarMidPoint.c;
                    int i6 = fVarMidPoint.a;
                    int i7 = i5 - i6;
                    if (!(i4 != i7)) {
                        cVar = new c(i6, i3, i7);
                    } else if (fVarMidPoint.e) {
                        cVar = new c(i6, i3, fVarMidPoint.a());
                    } else {
                        cVar = i4 > i7 ? new c(i6, i3 + 1, fVarMidPoint.a()) : new c(i6 + 1, i3, fVarMidPoint.a());
                    }
                    arrayList.add(cVar);
                }
                e eVar2 = arrayList3.isEmpty() ? new e() : (e) arrayList3.remove(arrayList3.size() - 1);
                eVar2.a = eVar.a;
                eVar2.c = eVar.c;
                eVar2.b = fVarMidPoint.a;
                eVar2.d = fVarMidPoint.b;
                arrayList2.add(eVar2);
                eVar.b = eVar.b;
                eVar.d = eVar.d;
                eVar.a = fVarMidPoint.c;
                eVar.c = fVarMidPoint.d;
                arrayList2.add(eVar);
            } else {
                arrayList3.add(eVar);
            }
        }
        Collections.sort(arrayList, DIAGONAL_COMPARATOR);
        return new DiffResult(callback, arrayList, bVar.a, bVar2.a, z);
    }
}
