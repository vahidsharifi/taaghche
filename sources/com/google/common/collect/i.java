package com.google.common.collect;

import com.google.common.collect.f;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import defpackage.cc3;
import defpackage.fp0;
import defpackage.jk2;
import defpackage.ky0;
import defpackage.x;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class i<E> extends f<E> implements Set<E> {
    public static final /* synthetic */ int c = 0;

    @RetainedWith
    @LazyInit
    public transient g<E> b;

    /* JADX INFO: loaded from: classes2.dex */
    public static class a<E> extends f.a<E> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.f.b
        @CanIgnoreReturnValue
        public final /* bridge */ /* synthetic */ f.b a(Object obj) {
            f(obj);
            return this;
        }

        @CanIgnoreReturnValue
        public final a<E> f(E e) {
            e.getClass();
            c(e);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class b implements Serializable {
        public final Object[] a;

        public b(Object[] objArr) {
            this.a = objArr;
        }

        public Object readResolve() {
            return i.E(this.a);
        }
    }

    public static <E> i<E> E(E[] eArr) {
        int length = eArr.length;
        return length != 0 ? length != 1 ? l(eArr.length, (Object[]) eArr.clone()) : new cc3(eArr[0]) : k.j;
    }

    public static <E> i<E> R(E e, E e2, E e3) {
        return l(3, e, e2, e3);
    }

    public static int j(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            fp0.h(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (true) {
            double d = iHighestOneBit;
            Double.isNaN(d);
            if (d * 0.7d >= iMax) {
                return iHighestOneBit;
            }
            iHighestOneBit <<= 1;
        }
    }

    public static <E> i<E> l(int i, Object... objArr) {
        if (i == 0) {
            return k.j;
        }
        if (i == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new cc3(obj);
        }
        int iJ = j(i);
        Object[] objArr2 = new Object[iJ];
        int i2 = iJ - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            ky0.d(obj2, i5);
            int iHashCode = obj2.hashCode();
            int iP = jk2.p(iHashCode);
            while (true) {
                int i6 = iP & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iP++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            return new cc3(obj4);
        }
        if (j(i4) < iJ / 2) {
            return l(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new k(objArr, i3, objArr2, i2, i4);
    }

    public static <E> i<E> y(Collection<? extends E> collection) {
        if ((collection instanceof i) && !(collection instanceof SortedSet)) {
            i<E> iVar = (i) collection;
            if (!iVar.h()) {
                return iVar;
            }
        }
        Object[] array = collection.toArray();
        return l(array.length, array);
    }

    public g<E> N() {
        Object[] array = toArray();
        x xVar = g.b;
        return g.j(array, array.length);
    }

    @Override // com.google.common.collect.f
    public g<E> a() {
        g<E> gVar = this.b;
        if (gVar != null) {
            return gVar;
        }
        g<E> gVarN = N();
        this.b = gVarN;
        return gVarN;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof i) && (this instanceof k)) {
            i iVar = (i) obj;
            iVar.getClass();
            if ((iVar instanceof k) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return m.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return m.c(this);
    }

    @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.f
    public Object writeReplace() {
        return new b(toArray());
    }
}
