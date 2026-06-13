package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import defpackage.f52;
import defpackage.i52;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class e<K, V> implements f52<K, V> {

    @LazyInit
    public transient Collection<Map.Entry<K, V>> a;

    @LazyInit
    public transient Set<K> b;

    @LazyInit
    public transient Collection<V> c;

    @LazyInit
    public transient Map<K, Collection<V>> d;

    /* JADX INFO: loaded from: classes2.dex */
    public class a extends i52<K, V> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            d dVar = (d) e.this;
            dVar.getClass();
            return new c(dVar);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class b extends AbstractCollection<V> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            ((d) e.this).i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            Iterator<Collection<V>> it = e.this.b().values().iterator();
            while (it.hasNext()) {
                if (it.next().contains(obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            d dVar = (d) e.this;
            dVar.getClass();
            return new com.google.common.collect.b(dVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return ((d) e.this).f;
        }
    }

    @Override // defpackage.f52
    public abstract Map<K, Collection<V>> b();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f52) {
            return ((com.google.common.collect.a) this).b().equals(((f52) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    @Override // defpackage.f52
    @CanIgnoreReturnValue
    public final boolean remove(Object obj, Object obj2) {
        Collection<V> collection = b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return b().toString();
    }
}
