package androidx.paging;

import androidx.recyclerview.widget.ListUpdateCallback;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class DistinctListsDiffDispatcher {
    public static final DistinctListsDiffDispatcher INSTANCE = new DistinctListsDiffDispatcher();

    private DistinctListsDiffDispatcher() {
    }

    private final void dispatchChange(ListUpdateCallback listUpdateCallback, int i, int i2, int i3, int i4, Object obj) {
        int i5 = i - i3;
        if (i5 > 0) {
            listUpdateCallback.onChanged(i3, i5, obj);
        }
        int i6 = i4 - i2;
        if (i6 > 0) {
            listUpdateCallback.onChanged(i2, i6, obj);
        }
    }

    public final <T> void dispatchDiff(ListUpdateCallback listUpdateCallback, NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2) {
        kb.f(listUpdateCallback, "callback");
        kb.f(nullPaddedList, "oldList");
        kb.f(nullPaddedList2, "newList");
        int iMax = Math.max(nullPaddedList.getPlaceholdersBefore(), nullPaddedList2.getPlaceholdersBefore());
        int iMin = Math.min(nullPaddedList.getStorageCount() + nullPaddedList.getPlaceholdersBefore(), nullPaddedList2.getStorageCount() + nullPaddedList2.getPlaceholdersBefore());
        int i = iMin - iMax;
        if (i > 0) {
            listUpdateCallback.onRemoved(iMax, i);
            listUpdateCallback.onInserted(iMax, i);
        }
        int iMin2 = Math.min(iMax, iMin);
        int iMax2 = Math.max(iMax, iMin);
        int placeholdersBefore = nullPaddedList.getPlaceholdersBefore();
        int size = nullPaddedList2.getSize();
        int i2 = placeholdersBefore > size ? size : placeholdersBefore;
        int storageCount = nullPaddedList.getStorageCount() + nullPaddedList.getPlaceholdersBefore();
        int size2 = nullPaddedList2.getSize();
        dispatchChange(listUpdateCallback, iMin2, iMax2, i2, storageCount > size2 ? size2 : storageCount, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
        int placeholdersBefore2 = nullPaddedList2.getPlaceholdersBefore();
        int size3 = nullPaddedList.getSize();
        int i3 = placeholdersBefore2 > size3 ? size3 : placeholdersBefore2;
        int storageCount2 = nullPaddedList2.getStorageCount() + nullPaddedList2.getPlaceholdersBefore();
        int size4 = nullPaddedList.getSize();
        dispatchChange(listUpdateCallback, iMin2, iMax2, i3, storageCount2 > size4 ? size4 : storageCount2, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
        int size5 = nullPaddedList2.getSize() - nullPaddedList.getSize();
        if (size5 > 0) {
            listUpdateCallback.onInserted(nullPaddedList.getSize(), size5);
        } else if (size5 < 0) {
            listUpdateCallback.onRemoved(nullPaddedList.getSize() + size5, -size5);
        }
    }
}
