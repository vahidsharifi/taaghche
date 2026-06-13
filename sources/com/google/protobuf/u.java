package com.google.protobuf;

import com.google.protobuf.r;
import defpackage.jq1;
import defpackage.jt;
import defpackage.sq3;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends c<String> implements jq1, RandomAccess {
    public final List<Object> b;

    static {
        new u(10).a = false;
    }

    public u(int i) {
        this.b = new ArrayList(i);
    }

    public static String b(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof jt ? ((jt) obj).n0() : new String((byte[]) obj, r.a);
    }

    @Override // com.google.protobuf.r.j
    public final r.j I(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.b);
        return new u((ArrayList<Object>) arrayList);
    }

    @Override // defpackage.jq1
    public final List<?> V() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // defpackage.jq1
    public final void a0(jt jtVar) {
        a();
        this.b.add(jtVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        a();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        String str;
        Object obj = this.b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof jt) {
            jt jtVar = (jt) obj;
            str = jtVar.n0();
            if (jtVar.j()) {
                this.b.set(i, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, r.a);
            if (Utf8.a.e(0, bArr, 0, bArr.length) == 0) {
                this.b.set(i, str);
            }
        }
        return str;
    }

    @Override // defpackage.jq1
    public final Object getRaw(int i) {
        return this.b.get(i);
    }

    @Override // defpackage.jq1
    public final jq1 q0() {
        return this.a ? new sq3(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return b(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        return b(this.b.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        a();
        if (collection instanceof jq1) {
            collection = ((jq1) collection).V();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public u(ArrayList<Object> arrayList) {
        this.b = arrayList;
    }
}
