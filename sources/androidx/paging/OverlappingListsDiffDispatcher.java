package androidx.paging;

import androidx.recyclerview.widget.ListUpdateCallback;
import defpackage.ah0;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class OverlappingListsDiffDispatcher {
    public static final OverlappingListsDiffDispatcher INSTANCE = new OverlappingListsDiffDispatcher();

    public static final class PlaceholderUsingUpdateCallback<T> implements ListUpdateCallback {
        public final NullPaddedList<T> a;
        public final NullPaddedList<T> b;
        public final ListUpdateCallback c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(ah0 ah0Var) {
                this();
            }
        }

        static {
            new Companion(null);
        }

        public PlaceholderUsingUpdateCallback(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, ListUpdateCallback listUpdateCallback) {
            kb.f(nullPaddedList, "oldList");
            kb.f(nullPaddedList2, "newList");
            kb.f(listUpdateCallback, "callback");
            this.a = nullPaddedList;
            this.b = nullPaddedList2;
            this.c = listUpdateCallback;
            this.d = nullPaddedList.getPlaceholdersBefore();
            this.e = nullPaddedList.getPlaceholdersAfter();
            this.f = nullPaddedList.getStorageCount();
            this.g = 1;
            this.h = 1;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onChanged(int i, int i2, Object obj) {
            this.c.onChanged(i + this.d, i2, obj);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onInserted(int i, int i2) {
            boolean z;
            boolean z2 = true;
            if (i >= this.f && this.h != 2) {
                int iMin = Math.min(i2, this.e);
                if (iMin > 0) {
                    this.h = 3;
                    this.c.onChanged(this.d + i, iMin, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                    this.e -= iMin;
                }
                int i3 = i2 - iMin;
                if (i3 > 0) {
                    this.c.onInserted(iMin + i + this.d, i3);
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (i <= 0 && this.g != 2) {
                    int iMin2 = Math.min(i2, this.d);
                    if (iMin2 > 0) {
                        this.g = 3;
                        this.c.onChanged((0 - iMin2) + this.d, iMin2, DiffingChangePayload.PLACEHOLDER_TO_ITEM);
                        this.d -= iMin2;
                    }
                    int i4 = i2 - iMin2;
                    if (i4 > 0) {
                        this.c.onInserted(this.d + 0, i4);
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    this.c.onInserted(i + this.d, i2);
                }
            }
            this.f += i2;
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onMoved(int i, int i2) {
            ListUpdateCallback listUpdateCallback = this.c;
            int i3 = this.d;
            listUpdateCallback.onMoved(i + i3, i2 + i3);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onRemoved(int i, int i2) {
            boolean z;
            boolean z2 = true;
            if (i + i2 >= this.f && this.h != 3) {
                int iMin = Math.min(this.b.getPlaceholdersAfter() - this.e, i2);
                if (iMin < 0) {
                    iMin = 0;
                }
                int i3 = i2 - iMin;
                if (iMin > 0) {
                    this.h = 2;
                    this.c.onChanged(this.d + i, iMin, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                    this.e += iMin;
                }
                if (i3 > 0) {
                    this.c.onRemoved(iMin + i + this.d, i3);
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (i <= 0 && this.g != 3) {
                    int iMin2 = Math.min(this.b.getPlaceholdersBefore() - this.d, i2);
                    if (iMin2 < 0) {
                        iMin2 = 0;
                    }
                    int i4 = i2 - iMin2;
                    if (i4 > 0) {
                        this.c.onRemoved(this.d + 0, i4);
                    }
                    if (iMin2 > 0) {
                        this.g = 2;
                        this.c.onChanged(this.d + 0, iMin2, DiffingChangePayload.ITEM_TO_PLACEHOLDER);
                        this.d += iMin2;
                    }
                } else {
                    z2 = false;
                }
                if (!z2) {
                    this.c.onRemoved(i + this.d, i2);
                }
            }
            this.f -= i2;
        }
    }

    private OverlappingListsDiffDispatcher() {
    }

    public final <T> void dispatchDiff(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, ListUpdateCallback listUpdateCallback, NullPaddedDiffResult nullPaddedDiffResult) {
        kb.f(nullPaddedList, "oldList");
        kb.f(nullPaddedList2, "newList");
        kb.f(listUpdateCallback, "callback");
        kb.f(nullPaddedDiffResult, "diffResult");
        PlaceholderUsingUpdateCallback placeholderUsingUpdateCallback = new PlaceholderUsingUpdateCallback(nullPaddedList, nullPaddedList2, listUpdateCallback);
        nullPaddedDiffResult.getDiff().dispatchUpdatesTo(placeholderUsingUpdateCallback);
        int iMin = Math.min(placeholderUsingUpdateCallback.a.getPlaceholdersBefore(), placeholderUsingUpdateCallback.d);
        int placeholdersBefore = placeholderUsingUpdateCallback.b.getPlaceholdersBefore() - placeholderUsingUpdateCallback.d;
        if (placeholdersBefore > 0) {
            if (iMin > 0) {
                placeholderUsingUpdateCallback.c.onChanged(0, iMin, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
            }
            placeholderUsingUpdateCallback.c.onInserted(0, placeholdersBefore);
        } else if (placeholdersBefore < 0) {
            placeholderUsingUpdateCallback.c.onRemoved(0, -placeholdersBefore);
            int i = iMin + placeholdersBefore;
            if (i > 0) {
                placeholderUsingUpdateCallback.c.onChanged(0, i, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
            }
        }
        placeholderUsingUpdateCallback.d = placeholderUsingUpdateCallback.b.getPlaceholdersBefore();
        int iMin2 = Math.min(placeholderUsingUpdateCallback.a.getPlaceholdersAfter(), placeholderUsingUpdateCallback.e);
        int placeholdersAfter = placeholderUsingUpdateCallback.b.getPlaceholdersAfter();
        int i2 = placeholderUsingUpdateCallback.e;
        int i3 = placeholdersAfter - i2;
        int i4 = placeholderUsingUpdateCallback.d + placeholderUsingUpdateCallback.f + i2;
        int i5 = i4 - iMin2;
        boolean z = i5 != placeholderUsingUpdateCallback.a.getSize() - iMin2;
        if (i3 > 0) {
            placeholderUsingUpdateCallback.c.onInserted(i4, i3);
        } else if (i3 < 0) {
            placeholderUsingUpdateCallback.c.onRemoved(i4 + i3, -i3);
            iMin2 += i3;
        }
        if (iMin2 > 0 && z) {
            placeholderUsingUpdateCallback.c.onChanged(i5, iMin2, DiffingChangePayload.PLACEHOLDER_POSITION_CHANGE);
        }
        placeholderUsingUpdateCallback.e = placeholderUsingUpdateCallback.b.getPlaceholdersAfter();
    }
}
