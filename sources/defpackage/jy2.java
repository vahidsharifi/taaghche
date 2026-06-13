package defpackage;

import com.google.common.collect.Ordering;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class jy2 extends Ordering<Comparable<?>> implements Serializable {
    public static final jy2 a = new jy2();

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.Ordering
    public final <S extends Comparable<?>> Ordering<S> b() {
        return m72.a;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
