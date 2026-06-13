package defpackage;

import com.google.common.collect.g;

/* JADX INFO: loaded from: classes2.dex */
public final class zt2<E> extends g<E> {
    public static final g<Object> e = new zt2(new Object[0], 0);
    public final transient Object[] c;
    public final transient int d;

    public zt2(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.common.collect.g, com.google.common.collect.f
    public final int b(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, i, this.d);
        return i + this.d;
    }

    @Override // com.google.common.collect.f
    public final Object[] c() {
        return this.c;
    }

    @Override // com.google.common.collect.f
    public final int d() {
        return this.d;
    }

    @Override // com.google.common.collect.f
    public final int g() {
        return 0;
    }

    @Override // java.util.List
    public final E get(int i) {
        fp0.i(i, this.d);
        E e2 = (E) this.c[i];
        e2.getClass();
        return e2;
    }

    @Override // com.google.common.collect.f
    public final boolean h() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
