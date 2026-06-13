package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class ed3<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return jk2.h(Boolean.valueOf(((jp) t).isPinnedToDesk()), Boolean.valueOf(((jp) t2).isPinnedToDesk()));
    }
}
