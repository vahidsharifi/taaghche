package defpackage;

import com.google.android.gms.internal.places.zzbl;
import com.google.android.gms.internal.places.zzck;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i84<K> implements Map.Entry<K, Object> {
    public Map.Entry<K, zzbl> a;

    public i84(Map.Entry entry, je0 je0Var) {
        this.a = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.a.getValue() == null) {
            return null;
        }
        return zzbl.zzbv();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzck) {
            return this.a.getValue().zzj((zzck) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
