package androidx.paging;

import androidx.paging.PagedList;
import defpackage.ah0;
import defpackage.hj1;
import defpackage.jj1;
import defpackage.kb;
import defpackage.oa0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RecordingCallback extends PagedList.Callback {
    private static final int Changed = 0;
    public static final Companion Companion = new Companion(null);
    private static final int Inserted = 1;
    private static final int Removed = 2;
    private final List<Integer> list = new ArrayList();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }
    }

    public final void dispatchRecordingTo(PagedList.Callback callback) {
        kb.f(callback, "other");
        jj1 jj1VarI = oa0.i(0, this.list.size());
        kb.f(jj1VarI, "<this>");
        kb.f(3, "step");
        int i = jj1VarI.a;
        int i2 = jj1VarI.b;
        int i3 = jj1VarI.c <= 0 ? -3 : 3;
        int i4 = new hj1(i, i2, i3).b;
        if ((i3 > 0 && i <= i4) || (i3 < 0 && i4 <= i)) {
            while (true) {
                int i5 = i + i3;
                int iIntValue = this.list.get(i).intValue();
                if (iIntValue == 0) {
                    callback.onChanged(this.list.get(i + 1).intValue(), this.list.get(i + 2).intValue());
                } else if (iIntValue == 1) {
                    callback.onInserted(this.list.get(i + 1).intValue(), this.list.get(i + 2).intValue());
                } else {
                    if (iIntValue != 2) {
                        throw new IllegalStateException("Unexpected recording value");
                    }
                    callback.onRemoved(this.list.get(i + 1).intValue(), this.list.get(i + 2).intValue());
                }
                if (i == i4) {
                    break;
                } else {
                    i = i5;
                }
            }
        }
        this.list.clear();
    }

    @Override // androidx.paging.PagedList.Callback
    public void onChanged(int i, int i2) {
        this.list.add(0);
        this.list.add(Integer.valueOf(i));
        this.list.add(Integer.valueOf(i2));
    }

    @Override // androidx.paging.PagedList.Callback
    public void onInserted(int i, int i2) {
        this.list.add(1);
        this.list.add(Integer.valueOf(i));
        this.list.add(Integer.valueOf(i2));
    }

    @Override // androidx.paging.PagedList.Callback
    public void onRemoved(int i, int i2) {
        this.list.add(2);
        this.list.add(Integer.valueOf(i));
        this.list.add(Integer.valueOf(i2));
    }
}
