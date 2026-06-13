package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class i60<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object j = new Object();
    public transient Object a;
    public transient int[] b;
    public transient Object[] c;
    public transient Object[] d;
    public transient int e;
    public transient int f;
    public transient Set<K> g;
    public transient Set<Map.Entry<K, V>> h;
    public transient Collection<V> i;

    public class a extends i60<K, V>.c<Map.Entry<K, V>> {
        public a() {
            super();
        }

        @Override // i60.c
        public final Object a(int i) {
            return new e(i);
        }
    }

    public class b extends AbstractSet<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            i60.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map<K, V> mapA = i60.this.a();
            if (mapA != null) {
                return mapA.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iG = i60.this.g(entry.getKey());
            return iG != -1 && m80.b(i60.this.E(iG), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return i60.this.b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map<K, V> mapA = i60.this.a();
            if (mapA != null) {
                return mapA.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (i60.this.l()) {
                return false;
            }
            int iC = i60.this.c();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = i60.this.a;
            obj2.getClass();
            int[] iArr = i60.this.b;
            iArr.getClass();
            Object[] objArr = i60.this.c;
            objArr.getClass();
            Object[] objArr2 = i60.this.d;
            objArr2.getClass();
            int iS = kx0.s(key, value, iC, obj2, iArr, objArr, objArr2);
            if (iS == -1) {
                return false;
            }
            i60.this.j(iS, iC);
            r10.f--;
            i60.this.d();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return i60.this.size();
        }
    }

    public abstract class c<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c;

        public c() {
            this.a = i60.this.e;
            this.b = i60.this.isEmpty() ? -1 : 0;
            this.c = -1;
        }

        public abstract T a(int i);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (i60.this.e != this.a) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.c = i;
            T tA = a(i);
            i60 i60Var = i60.this;
            int i2 = this.b + 1;
            if (i2 >= i60Var.f) {
                i2 = -1;
            }
            this.b = i2;
            return tA;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (i60.this.e != this.a) {
                throw new ConcurrentModificationException();
            }
            b50.d(this.c >= 0);
            this.a += 32;
            i60 i60Var = i60.this;
            i60Var.remove(i60Var.i(this.c));
            i60 i60Var2 = i60.this;
            int i = this.b;
            i60Var2.getClass();
            this.b = i - 1;
            this.c = -1;
        }
    }

    public class d extends AbstractSet<K> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            i60.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return i60.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            i60 i60Var = i60.this;
            Map<K, V> mapA = i60Var.a();
            return mapA != null ? mapA.keySet().iterator() : new h60(i60Var);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map<K, V> mapA = i60.this.a();
            if (mapA != null) {
                return mapA.keySet().remove(obj);
            }
            Object objX = i60.this.x(obj);
            Object obj2 = i60.j;
            return objX != i60.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return i60.this.size();
        }
    }

    public final class e extends d0<K, V> {
        public final K a;
        public int b;

        public e(int i) {
            Object obj = i60.j;
            this.a = (K) i60.this.i(i);
            this.b = i;
        }

        public final void a() {
            int i = this.b;
            if (i == -1 || i >= i60.this.size() || !m80.b(this.a, i60.this.i(this.b))) {
                i60 i60Var = i60.this;
                K k = this.a;
                Object obj = i60.j;
                this.b = i60Var.g(k);
            }
        }

        @Override // defpackage.d0, java.util.Map.Entry
        public final K getKey() {
            return this.a;
        }

        @Override // defpackage.d0, java.util.Map.Entry
        public final V getValue() {
            Map<K, V> mapA = i60.this.a();
            if (mapA != null) {
                return mapA.get(this.a);
            }
            a();
            int i = this.b;
            if (i == -1) {
                return null;
            }
            return (V) i60.this.E(i);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            Map<K, V> mapA = i60.this.a();
            if (mapA != null) {
                return mapA.put(this.a, v);
            }
            a();
            int i = this.b;
            if (i == -1) {
                i60.this.put(this.a, v);
                return null;
            }
            V v2 = (V) i60.this.E(i);
            i60 i60Var = i60.this;
            int i2 = this.b;
            Object[] objArr = i60Var.d;
            objArr.getClass();
            objArr[i2] = v;
            return v2;
        }
    }

    public class f extends AbstractCollection<V> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            i60.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            i60 i60Var = i60.this;
            Map<K, V> mapA = i60Var.a();
            return mapA != null ? mapA.values().iterator() : new j60(i60Var);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return i60.this.size();
        }
    }

    public i60() {
        h(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(v1.b(25, "Invalid size: ", i));
        }
        h(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itB = b();
        while (itB.hasNext()) {
            Map.Entry<K, V> next = itB.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public final V E(int i) {
        Object[] objArr = this.d;
        objArr.getClass();
        return (V) objArr[i];
    }

    public final Map<K, V> a() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final Iterator<Map.Entry<K, V>> b() {
        Map<K, V> mapA = a();
        return mapA != null ? mapA.entrySet().iterator() : new a();
    }

    public final int c() {
        return (1 << (this.e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (l()) {
            return;
        }
        d();
        Map<K, V> mapA = a();
        if (mapA != null) {
            this.e = bk1.m(size(), 3);
            mapA.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Object[] objArr = this.c;
        objArr.getClass();
        Arrays.fill(objArr, 0, this.f, (Object) null);
        Object[] objArr2 = this.d;
        objArr2.getClass();
        Arrays.fill(objArr2, 0, this.f, (Object) null);
        Object obj = this.a;
        obj.getClass();
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        int[] iArr = this.b;
        iArr.getClass();
        Arrays.fill(iArr, 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> mapA = a();
        return mapA != null ? mapA.containsKey(obj) : g(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> mapA = a();
        if (mapA != null) {
            return mapA.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (m80.b(obj, E(i))) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        this.e += 32;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.h;
        if (set != null) {
            return set;
        }
        b bVar = new b();
        this.h = bVar;
        return bVar;
    }

    public final int g(Object obj) {
        if (l()) {
            return -1;
        }
        int iQ = jk2.q(obj);
        int iC = c();
        Object obj2 = this.a;
        obj2.getClass();
        int iU = kx0.u(obj2, iQ & iC);
        if (iU == 0) {
            return -1;
        }
        int i = iC ^ (-1);
        int i2 = iQ & i;
        do {
            int i3 = iU - 1;
            int[] iArr = this.b;
            iArr.getClass();
            int i4 = iArr[i3];
            if ((i4 & i) == i2 && m80.b(obj, i(i3))) {
                return i3;
            }
            iU = i4 & iC;
        } while (iU != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Map<K, V> mapA = a();
        if (mapA != null) {
            return mapA.get(obj);
        }
        int iG = g(obj);
        if (iG == -1) {
            return null;
        }
        return E(iG);
    }

    public final void h(int i) {
        fp0.h(i >= 0, "Expected size must be >= 0");
        this.e = bk1.m(i, 1);
    }

    public final K i(int i) {
        Object[] objArr = this.c;
        objArr.getClass();
        return (K) objArr[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final void j(int i, int i2) {
        Object obj = this.a;
        obj.getClass();
        int[] iArr = this.b;
        iArr.getClass();
        Object[] objArr = this.c;
        objArr.getClass();
        Object[] objArr2 = this.d;
        objArr2.getClass();
        int size = size() - 1;
        if (i >= size) {
            objArr[i] = null;
            objArr2[i] = null;
            iArr[i] = 0;
            return;
        }
        Object obj2 = objArr[size];
        objArr[i] = obj2;
        objArr2[i] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        iArr[i] = iArr[size];
        iArr[size] = 0;
        int iQ = jk2.q(obj2) & i2;
        int iU = kx0.u(obj, iQ);
        int i3 = size + 1;
        if (iU == i3) {
            kx0.v(obj, iQ, i + 1);
            return;
        }
        while (true) {
            int i4 = iU - 1;
            int i5 = iArr[i4];
            int i6 = i5 & i2;
            if (i6 == i3) {
                iArr[i4] = ((i + 1) & i2) | (i5 & (i2 ^ (-1)));
                return;
            }
            iU = i6;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.g;
        if (set != null) {
            return set;
        }
        d dVar = new d();
        this.g = dVar;
        return dVar;
    }

    public final boolean l() {
        return this.a == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f5, code lost:
    
        r3 = -1;
     */
    @Override // java.util.AbstractMap, java.util.Map
    @com.google.errorprone.annotations.CanIgnoreReturnValue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V put(K r21, V r22) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i60.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public final V remove(Object obj) {
        Map<K, V> mapA = a();
        if (mapA != null) {
            return mapA.remove(obj);
        }
        V v = (V) x(obj);
        if (v == j) {
            return null;
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> mapA = a();
        return mapA != null ? mapA.size() : this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.i;
        if (collection != null) {
            return collection;
        }
        f fVar = new f();
        this.i = fVar;
        return fVar;
    }

    public final Object x(Object obj) {
        if (l()) {
            return j;
        }
        int iC = c();
        Object obj2 = this.a;
        obj2.getClass();
        int[] iArr = this.b;
        iArr.getClass();
        Object[] objArr = this.c;
        objArr.getClass();
        int iS = kx0.s(obj, null, iC, obj2, iArr, objArr, null);
        if (iS == -1) {
            return j;
        }
        V vE = E(iS);
        j(iS, iC);
        this.f--;
        d();
        return vE;
    }

    @CanIgnoreReturnValue
    public final int y(int i, int i2, int i3, int i4) {
        Object objG = kx0.g(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            kx0.v(objG, i3 & i5, i4 + 1);
        }
        Object obj = this.a;
        obj.getClass();
        int[] iArr = this.b;
        iArr.getClass();
        for (int i6 = 0; i6 <= i; i6++) {
            int iU = kx0.u(obj, i6);
            while (iU != 0) {
                int i7 = iU - 1;
                int i8 = iArr[i7];
                int i9 = ((i ^ (-1)) & i8) | i6;
                int i10 = i9 & i5;
                int iU2 = kx0.u(objG, i10);
                kx0.v(objG, i10, iU);
                iArr[i7] = ((i5 ^ (-1)) & i9) | (iU2 & i5);
                iU = i8 & i;
            }
        }
        this.a = objG;
        this.e = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.e & (-32));
        return i5;
    }

    public i60(int i) {
        h(i);
    }
}
