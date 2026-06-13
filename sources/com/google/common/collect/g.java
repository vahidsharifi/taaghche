package com.google.common.collect;

import com.google.common.collect.f;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.InlineMe;
import defpackage.fp0;
import defpackage.ky0;
import defpackage.m80;
import defpackage.rq3;
import defpackage.x;
import defpackage.zt2;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g<E> extends f<E> implements List<E>, RandomAccess {
    public static final x b = new b(zt2.e, 0);

    public static final class a<E> extends f.a<E> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.f.b
        @CanIgnoreReturnValue
        public final f.b a(Object obj) {
            c(obj);
            return this;
        }

        public final g<E> f() {
            this.c = true;
            return g.j(this.a, this.b);
        }
    }

    public static class b<E> extends x<E> {
        public final g<E> c;

        public b(g<E> gVar, int i) {
            super(gVar.size(), i);
            this.c = gVar;
        }
    }

    public static class c implements Serializable {
        public final Object[] a;

        public c(Object[] objArr) {
            this.a = objArr;
        }

        public Object readResolve() {
            return g.E(this.a);
        }
    }

    public class d extends g<E> {
        public final transient int c;
        public final transient int d;

        public d(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // com.google.common.collect.f
        public final Object[] c() {
            return g.this.c();
        }

        @Override // com.google.common.collect.f
        public final int d() {
            return g.this.g() + this.c + this.d;
        }

        @Override // com.google.common.collect.f
        public final int g() {
            return g.this.g() + this.c;
        }

        @Override // java.util.List
        public final E get(int i) {
            fp0.i(i, this.d);
            return g.this.get(i + this.c);
        }

        @Override // com.google.common.collect.f
        public final boolean h() {
            return true;
        }

        @Override // com.google.common.collect.g, com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.g, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.g, java.util.List
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public final g<E> subList(int i, int i2) {
            fp0.l(i, i2, this.d);
            g gVar = g.this;
            int i3 = this.c;
            return gVar.subList(i + i3, i2 + i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.d;
        }

        @Override // com.google.common.collect.g, java.util.List
        public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return listIterator(i);
        }
    }

    public static <E> g<E> E(E[] eArr) {
        return eArr.length == 0 ? (g<E>) zt2.e : l((Object[]) eArr.clone());
    }

    public static <E> g<E> R(E e) {
        return l(e);
    }

    public static <E> g<E> X(E e, E e2) {
        return l(e, e2);
    }

    public static <E> g<E> j(Object[] objArr, int i) {
        return i == 0 ? (g<E>) zt2.e : new zt2(objArr, i);
    }

    public static <E> g<E> l(Object... objArr) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            ky0.d(objArr[i], i);
        }
        return j(objArr, objArr.length);
    }

    public static <E> g<E> n0(E e, E e2, E e3, E e4, E e5) {
        return l(e, e2, e3, e4, e5);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> g<E> y(Collection<? extends E> collection) {
        if (!(collection instanceof f)) {
            return l(collection.toArray());
        }
        g<E> gVarA = ((f) collection).a();
        if (!gVarA.h()) {
            return gVarA;
        }
        Object[] array = gVarA.toArray();
        return j(array, array.length);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final x listIterator(int i) {
        fp0.k(i, size());
        return isEmpty() ? b : new b(this, i);
    }

    @Override // com.google.common.collect.f
    @InlineMe(replacement = "this")
    @Deprecated
    public final g<E> a() {
        return this;
    }

    @Override // java.util.List
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f
    public int b(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            int size = size();
            if (size != list.size()) {
                return false;
            }
            if (!(list instanceof RandomAccess)) {
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (!it2.hasNext() || !m80.b(it.next(), it2.next())) {
                        return false;
                    }
                }
                return !it2.hasNext();
            }
            for (int i = 0; i < size; i++) {
                if (!m80.b(get(i), list.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = ((get(i).hashCode() + (iHashCode * 31)) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }

    @Override // com.google.common.collect.f
    /* JADX INFO: renamed from: i */
    public final rq3<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.common.collect.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: o0 */
    public g<E> subList(int i, int i2) {
        fp0.l(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? (g<E>) zt2.e : new d(i, i3);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.f
    public Object writeReplace() {
        return new c(toArray());
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }
}
