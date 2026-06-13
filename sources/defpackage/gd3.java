package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class gd3<T> implements Comparator {
    public final /* synthetic */ Comparator a;

    public gd3(Comparator comparator) {
        this.a = comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int iCompare = this.a.compare(t, t2);
        return iCompare != 0 ? iCompare : jk2.h(Long.valueOf(((jp) t).getLastReadingTime()), Long.valueOf(((jp) t2).getLastReadingTime()));
    }
}
