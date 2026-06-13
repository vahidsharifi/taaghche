package defpackage;

import com.google.common.collect.g;
import com.google.common.collect.i;

/* JADX INFO: loaded from: classes2.dex */
public final class cc3<E> extends i<E> {
    public final transient E d;

    public cc3(E e) {
        e.getClass();
        this.d = e;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.f
    public final g<E> a() {
        return g.R(this.d);
    }

    @Override // com.google.common.collect.f
    public final int b(Object[] objArr, int i) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // com.google.common.collect.f
    public final boolean h() {
        return false;
    }

    @Override // com.google.common.collect.i, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public final rq3<E> iterator() {
        return new hm1(this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.d.toString();
        StringBuilder sb = new StringBuilder(ze.b(string, 2));
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
