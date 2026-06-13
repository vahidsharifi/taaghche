package com.google.android.gms.internal.places;

import defpackage.pg4;
import defpackage.td4;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdt extends AbstractList<String> implements zzbr, RandomAccess {
    public final zzbr a;

    public zzdt(zzbr zzbrVar) {
        this.a = zzbrVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new td4(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new pg4(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // com.google.android.gms.internal.places.zzbr
    public final Object zzae(int i) {
        return this.a.zzae(i);
    }

    @Override // com.google.android.gms.internal.places.zzbr
    public final List<?> zzby() {
        return this.a.zzby();
    }

    @Override // com.google.android.gms.internal.places.zzbr
    public final zzbr zzbz() {
        return this;
    }
}
