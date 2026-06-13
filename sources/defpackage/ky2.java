package defpackage;

import com.google.common.collect.Ordering;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class ky2<T> extends Ordering<T> implements Serializable {
    public final Ordering<? super T> a;

    public ky2(Ordering<? super T> ordering) {
        ordering.getClass();
        this.a = ordering;
    }

    @Override // com.google.common.collect.Ordering
    public final <S extends T> Ordering<S> b() {
        return this.a;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public final int compare(T t, T t2) {
        return this.a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ky2) {
            return this.a.equals(((ky2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        return l2.b(strValueOf.length() + 10, strValueOf, ".reverse()");
    }
}
