package defpackage;

import com.google.android.gms.internal.clearcut.zzcn;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ne4<E> extends a74<E> {
    public static final ne4<Object> c;
    public final List<E> b;

    static {
        ne4<Object> ne4Var = new ne4<>();
        c = ne4Var;
        ne4Var.zzv();
    }

    public ne4() {
        this.b = new ArrayList(10);
    }

    public ne4(List<E> list) {
        this.b = list;
    }

    @Override // defpackage.a74, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        a();
        this.b.add(i, e);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        return this.b.get(i);
    }

    @Override // defpackage.a74, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        a();
        E eRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return eRemove;
    }

    @Override // defpackage.a74, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        a();
        E e2 = this.b.set(i, e);
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // com.google.android.gms.internal.clearcut.zzcn
    public final /* synthetic */ zzcn zzi(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.b);
        return new ne4(arrayList);
    }
}
