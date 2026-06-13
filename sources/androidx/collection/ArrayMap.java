package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.tz1;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import tz1.b;
import tz1.c;
import tz1.e;

/* JADX INFO: loaded from: classes.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {

    @Nullable
    public tz1<K, V> mCollections;

    public class a extends tz1<K, V> {
        public a() {
        }

        @Override // defpackage.tz1
        public final void a() {
            ArrayMap.this.clear();
        }

        @Override // defpackage.tz1
        public final Object b(int i, int i2) {
            return ArrayMap.this.mArray[(i << 1) + i2];
        }

        @Override // defpackage.tz1
        public final Map<K, V> c() {
            return ArrayMap.this;
        }

        @Override // defpackage.tz1
        public final int d() {
            return ArrayMap.this.mSize;
        }

        @Override // defpackage.tz1
        public final int e(Object obj) {
            return ArrayMap.this.indexOfKey(obj);
        }

        @Override // defpackage.tz1
        public final int f(Object obj) {
            return ArrayMap.this.indexOfValue(obj);
        }

        @Override // defpackage.tz1
        public final void g(K k, V v) {
            ArrayMap.this.put(k, v);
        }

        @Override // defpackage.tz1
        public final void h(int i) {
            ArrayMap.this.removeAt(i);
        }

        @Override // defpackage.tz1
        public final V i(int i, V v) {
            return ArrayMap.this.setValueAt(i, v);
        }
    }

    public ArrayMap() {
    }

    private tz1<K, V> getCollection() {
        if (this.mCollections == null) {
            this.mCollections = new a();
        }
        return this.mCollections;
    }

    public boolean containsAll(@NonNull Collection<?> collection) {
        return tz1.j(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        tz1<K, V> collection = getCollection();
        if (collection.a == null) {
            collection.a = collection.new b();
        }
        return collection.a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        tz1<K, V> collection = getCollection();
        if (collection.b == null) {
            collection.b = collection.new c();
        }
        return collection.b;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        ensureCapacity(map.size() + this.mSize);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean removeAll(@NonNull Collection<?> collection) {
        return tz1.l(this, collection);
    }

    public boolean retainAll(@NonNull Collection<?> collection) {
        return tz1.m(this, collection);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        tz1<K, V> collection = getCollection();
        if (collection.c == null) {
            collection.c = collection.new e();
        }
        return collection.c;
    }

    public ArrayMap(int i) {
        super(i);
    }

    public ArrayMap(SimpleArrayMap simpleArrayMap) {
        super(simpleArrayMap);
    }
}
