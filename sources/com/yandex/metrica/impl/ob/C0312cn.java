package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0312cn<K, V> {
    private final HashMap<K, Collection<V>> a;
    private final boolean b;

    public C0312cn() {
        this(false);
    }

    @Nullable
    public Collection<V> a(@Nullable K k) {
        return this.a.get(k);
    }

    public boolean b() {
        return this.a.isEmpty();
    }

    public int c() {
        Iterator<Collection<V>> it = this.a.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public String toString() {
        return this.a.toString();
    }

    public C0312cn(boolean z) {
        this.a = new HashMap<>();
        this.b = z;
    }

    @Nullable
    public Collection<V> a(@Nullable K k, @Nullable V v) {
        Collection<V> collection = this.a.get(k);
        ArrayList arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
        arrayList.add(v);
        return this.a.put(k, arrayList);
    }

    @Nullable
    public Collection<V> b(@Nullable K k) {
        return this.a.remove(k);
    }

    @Nullable
    public Collection<V> b(@Nullable K k, @Nullable V v) {
        Collection<V> collection = this.a.get(k);
        if (collection == null || !collection.remove(v)) {
            return null;
        }
        if (collection.isEmpty() && this.b) {
            this.a.remove(k);
        }
        return new ArrayList(collection);
    }

    @NonNull
    public Set<? extends Map.Entry<K, ? extends Collection<V>>> a() {
        return this.a.entrySet();
    }
}
