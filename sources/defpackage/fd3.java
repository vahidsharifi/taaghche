package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class fd3<T> implements Comparator {
    public final /* synthetic */ Comparator a;

    public fd3(Comparator comparator) {
        this.a = comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int iCompare = this.a.compare(t, t2);
        if (iCompare != 0) {
            return iCompare;
        }
        return jk2.h(Boolean.valueOf(((jp) t).getReadPortion() >= 0.95d), Boolean.valueOf(((jp) t2).getReadPortion() >= 0.95d));
    }
}
