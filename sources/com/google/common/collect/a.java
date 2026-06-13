package com.google.common.collect;

import com.google.common.collect.d;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.wt1;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<K, V> extends d<K, V> implements wt1<K, V> {
    public a(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.d
    public final Collection<V> E(K k, Collection<V> collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new d.f(this, k, list, null) : new d.j(k, list, null);
    }

    @Override // defpackage.f52
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final List<V> get(K k) {
        Collection<V> collectionL = this.e.get(k);
        if (collectionL == null) {
            collectionL = l();
        }
        return (List) E(k, collectionL);
    }

    @Override // com.google.common.collect.e, defpackage.f52
    public final Map<K, Collection<V>> b() {
        Map<K, Collection<V>> map = this.d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapJ = j();
        this.d = mapJ;
        return mapJ;
    }

    @Override // com.google.common.collect.e
    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.f52
    @CanIgnoreReturnValue
    public final boolean put(K k, V v) {
        Collection<V> collection = this.e.get(k);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.f++;
            return true;
        }
        Collection<V> collectionL = l();
        if (!collectionL.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f++;
        this.e.put(k, collectionL);
        return true;
    }
}
