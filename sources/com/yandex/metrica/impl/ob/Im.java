package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Im<K, V> {

    @NonNull
    private final Map<K, V> a;

    @NonNull
    private final V b;

    public Im(@NonNull V v) {
        this(new HashMap(), v);
    }

    public void a(@Nullable K k, @Nullable V v) {
        this.a.put(k, v);
    }

    @VisibleForTesting
    public Im(@NonNull Map<K, V> map, @NonNull V v) {
        this.a = map;
        this.b = v;
    }

    @NonNull
    public V a(@Nullable K k) {
        V v = this.a.get(k);
        return v == null ? this.b : v;
    }

    @NonNull
    public Set<K> a() {
        return this.a.keySet();
    }
}
