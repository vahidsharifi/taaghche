package defpackage;

import com.google.android.gms.internal.places.zzbh;
import com.google.android.gms.internal.places.zzbr;
import com.google.android.gms.internal.places.zzbs;
import com.google.android.gms.internal.places.zzdt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z84 extends w84 {
    public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    @Override // defpackage.w84
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zd4.v(obj, j);
        if (list instanceof zzbr) {
            objUnmodifiableList = ((zzbr) list).zzbz();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ab4) && (list instanceof zzbh)) {
                zzbh zzbhVar = (zzbh) list;
                if (zzbhVar.zzaa()) {
                    zzbhVar.zzab();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zd4.g(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.w84
    public final <E> void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List list3 = (List) zd4.v(obj2, j);
        int size = list3.size();
        List list4 = (List) zd4.v(obj, j);
        if (list4.isEmpty()) {
            List zzbsVar = list4 instanceof zzbr ? new zzbs(size) : ((list4 instanceof ab4) && (list4 instanceof zzbh)) ? ((zzbh) list4).zzh(size) : new ArrayList(size);
            zd4.g(obj, j, zzbsVar);
            list2 = zzbsVar;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                zd4.g(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof zzdt) {
                zzbs zzbsVar2 = new zzbs(list4.size() + size);
                zzbsVar2.addAll((zzdt) list4);
                zd4.g(obj, j, zzbsVar2);
                list = zzbsVar2;
            } else {
                boolean z = list4 instanceof ab4;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof zzbh;
                    list2 = list4;
                    if (z2) {
                        zzbh zzbhVar = (zzbh) list4;
                        list2 = list4;
                        if (!zzbhVar.zzaa()) {
                            zzbh<E> zzbhVarZzh = zzbhVar.zzh(list4.size() + size);
                            zd4.g(obj, j, zzbhVarZzh);
                            list2 = zzbhVarZzh;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        zd4.g(obj, j, list3);
    }
}
