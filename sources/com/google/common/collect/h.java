package com.google.common.collect;

import com.google.common.collect.f;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.DoNotMock;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import defpackage.au2;
import defpackage.b50;
import defpackage.rq3;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
@DoNotMock("Use ImmutableMap.of or another implementation")
public abstract class h<K, V> implements Map<K, V>, Serializable {

    @RetainedWith
    @LazyInit
    public transient i<Map.Entry<K, V>> a;

    @RetainedWith
    @LazyInit
    public transient i<K> b;

    @RetainedWith
    @LazyInit
    public transient f<V> c;

    @DoNotMock
    public static class a<K, V> {
        public Object[] a;
        public int b = 0;

        public a(int i) {
            this.a = new Object[i * 2];
        }

        public final h<K, V> a() {
            return au2.j(this.b, this.a);
        }

        public final void b(int i) {
            int i2 = i * 2;
            Object[] objArr = this.a;
            if (i2 > objArr.length) {
                this.a = Arrays.copyOf(objArr, f.b.b(objArr.length, i2));
            }
        }

        @CanIgnoreReturnValue
        public final a<K, V> c(K k, V v) {
            b(this.b + 1);
            b50.b(k, v);
            Object[] objArr = this.a;
            int i = this.b;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.b = i + 1;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class b<K, V> implements Serializable {
        public final Object[] a;
        public final Object[] b;

        public b(h<K, V> hVar) {
            Object[] objArr = new Object[hVar.size()];
            Object[] objArr2 = new Object[hVar.size()];
            rq3<Map.Entry<K, V>> it = hVar.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i] = next.getKey();
                objArr2[i] = next.getValue();
                i++;
            }
            this.a = objArr;
            this.b = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object readResolve() {
            Object[] objArr = this.a;
            int i = 0;
            if (objArr instanceof i) {
                i iVar = (i) objArr;
                f fVar = (f) this.b;
                Object[] objArrCopyOf = new Object[iVar.size() * 2];
                Iterator it = iVar.iterator();
                rq3 it2 = fVar.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Object next2 = it2.next();
                    int i2 = i + 1;
                    int i3 = i2 * 2;
                    if (i3 > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, f.b.b(objArrCopyOf.length, i3));
                    }
                    b50.b(next, next2);
                    int i4 = i * 2;
                    objArrCopyOf[i4] = next;
                    objArrCopyOf[i4 + 1] = next2;
                    i = i2;
                }
                return au2.j(i, objArrCopyOf);
            }
            Object[] objArr2 = this.b;
            Object[] objArrCopyOf2 = new Object[objArr.length * 2];
            int i5 = 0;
            while (i < objArr.length) {
                Object[] objArr3 = objArr[i];
                Object obj = objArr2[i];
                int i6 = i5 + 1;
                int i7 = i6 * 2;
                if (i7 > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, f.b.b(objArrCopyOf2.length, i7));
                }
                b50.b(objArr3, obj);
                int i8 = i5 * 2;
                objArrCopyOf2[i8] = objArr3;
                objArrCopyOf2[i8 + 1] = obj;
                i++;
                i5 = i6;
                objArrCopyOf2 = objArrCopyOf2;
            }
            return au2.j(i5, objArrCopyOf2);
        }
    }

    public static <K, V> h<K, V> a(Map<? extends K, ? extends V> map) {
        int size;
        if ((map instanceof h) && !(map instanceof SortedMap)) {
            h<K, V> hVar = (h) map;
            hVar.h();
            return hVar;
        }
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = map.entrySet();
        boolean z = setEntrySet instanceof Collection;
        int size2 = (z ? setEntrySet.size() : 4) * 2;
        Object[] objArrCopyOf = new Object[size2];
        int i = 0;
        if (z && (size = (setEntrySet.size() + 0) * 2) > size2) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, f.b.b(size2, size));
        }
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            int i3 = i2 * 2;
            if (i3 > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, f.b.b(objArrCopyOf.length, i3));
            }
            b50.b(key, value);
            int i4 = i * 2;
            objArrCopyOf[i4] = key;
            objArrCopyOf[i4 + 1] = value;
            i = i2;
        }
        return au2.j(i, objArrCopyOf);
    }

    public abstract i<Map.Entry<K, V>> b();

    public abstract i<K> c();

    @Override // java.util.Map
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract f<V> d();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return j.a(this, obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final i<Map.Entry<K, V>> entrySet() {
        i<Map.Entry<K, V>> iVar = this.a;
        if (iVar != null) {
            return iVar;
        }
        i<Map.Entry<K, V>> iVarB = b();
        this.a = iVarB;
        return iVarB;
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    public abstract void h();

    @Override // java.util.Map
    public final int hashCode() {
        return m.c(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final f<V> values() {
        f<V> fVar = this.c;
        if (fVar != null) {
            return fVar;
        }
        f<V> fVarD = d();
        this.c = fVarD;
        return fVarD;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        i<K> iVar = this.b;
        if (iVar != null) {
            return iVar;
        }
        i<K> iVarC = c();
        this.b = iVarC;
        return iVarC;
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return j.b(this);
    }

    public Object writeReplace() {
        return new b(this);
    }
}
