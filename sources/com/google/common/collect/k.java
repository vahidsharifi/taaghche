package com.google.common.collect;

import defpackage.jk2;
import defpackage.rq3;

/* JADX INFO: loaded from: classes2.dex */
public final class k<E> extends i<E> {
    public static final Object[] i;
    public static final k<Object> j;
    public final transient Object[] d;
    public final transient int e;
    public final transient Object[] f;
    public final transient int g;
    public final transient int h;

    static {
        Object[] objArr = new Object[0];
        i = objArr;
        j = new k<>(objArr, 0, objArr, 0, 0);
    }

    public k(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.d = objArr;
        this.e = i2;
        this.f = objArr2;
        this.g = i3;
        this.h = i4;
    }

    @Override // com.google.common.collect.i
    public final g<E> N() {
        return g.j(this.d, this.h);
    }

    @Override // com.google.common.collect.f
    public final int b(Object[] objArr, int i2) {
        System.arraycopy(this.d, 0, objArr, i2, this.h);
        return i2 + this.h;
    }

    @Override // com.google.common.collect.f
    public final Object[] c() {
        return this.d;
    }

    @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object[] objArr = this.f;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iQ = jk2.q(obj);
        while (true) {
            int i2 = iQ & this.g;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iQ = i2 + 1;
        }
    }

    @Override // com.google.common.collect.f
    public final int d() {
        return this.h;
    }

    @Override // com.google.common.collect.f
    public final int g() {
        return 0;
    }

    @Override // com.google.common.collect.f
    public final boolean h() {
        return false;
    }

    @Override // com.google.common.collect.i, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public final rq3<E> iterator() {
        return a().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
