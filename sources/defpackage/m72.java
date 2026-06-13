package defpackage;

import com.google.common.collect.Ordering;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class m72 extends Ordering<Comparable<?>> implements Serializable {
    public static final m72 a = new m72();

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.Ordering
    public final <S extends Comparable<?>> Ordering<S> b() {
        return jy2.a;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
