package defpackage;

import com.google.common.collect.a;
import com.google.common.collect.d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes2.dex */
public final class h52<K, V> extends a<K, V> {
    public transient sh3<? extends List<V>> g;

    public h52(Map<K, Collection<V>> map, sh3<? extends List<V>> sh3Var) {
        super(map);
        this.g = sh3Var;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.g = (sh3) objectInputStream.readObject();
        y((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.g);
        objectOutputStream.writeObject(this.e);
    }

    @Override // com.google.common.collect.d
    public final Map<K, Collection<V>> j() {
        Map<K, Collection<V>> map = this.e;
        return map instanceof NavigableMap ? new d.C0091d((NavigableMap) this.e) : map instanceof SortedMap ? new d.g((SortedMap) this.e) : new d.a(this.e);
    }

    @Override // com.google.common.collect.d
    public final Collection l() {
        return this.g.get();
    }

    @Override // com.google.common.collect.d
    public final Set<K> x() {
        Map<K, Collection<V>> map = this.e;
        return map instanceof NavigableMap ? new d.e((NavigableMap) this.e) : map instanceof SortedMap ? new d.h((SortedMap) this.e) : new d.c(this.e);
    }
}
