package defpackage;

import com.google.android.gms.internal.places.zzbh;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gb4<E> extends as4<E> {
    public static final gb4<Object> c;
    public final List<E> b;

    static {
        gb4<Object> gb4Var = new gb4<>(new ArrayList(0));
        c = gb4Var;
        gb4Var.zzab();
    }

    public gb4(List<E> list) {
        this.b = list;
    }

    @Override // defpackage.as4, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        a();
        this.b.add(i, e);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        return this.b.get(i);
    }

    @Override // defpackage.as4, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        a();
        E eRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return eRemove;
    }

    @Override // defpackage.as4, java.util.AbstractList, java.util.List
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

    @Override // com.google.android.gms.internal.places.zzbh
    public final /* synthetic */ zzbh zzh(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.b);
        return new gb4(arrayList);
    }
}
