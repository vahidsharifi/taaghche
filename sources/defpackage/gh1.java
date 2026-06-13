package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class gh1<K, V> extends d0<K, V> implements Serializable {
    public final K a;
    public final V b;

    public gh1(K k, V v) {
        this.a = k;
        this.b = v;
    }

    @Override // defpackage.d0, java.util.Map.Entry
    public final K getKey() {
        return this.a;
    }

    @Override // defpackage.d0, java.util.Map.Entry
    public final V getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
