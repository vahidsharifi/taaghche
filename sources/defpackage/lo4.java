package defpackage;

import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzkn;
import com.google.android.gms.internal.measurement.zzko;
import com.google.android.gms.internal.measurement.zzmn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lo4 extends po4 {
    public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    @Override // defpackage.po4
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) sq4.j(obj, j);
        if (list instanceof zzko) {
            objUnmodifiableList = ((zzko) list).zze();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof op4) && (list instanceof zzkg)) {
                zzkg zzkgVar = (zzkg) list;
                if (zzkgVar.zzc()) {
                    zzkgVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        sq4.r(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.po4
    public final <E> void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List list3 = (List) sq4.j(obj2, j);
        int size = list3.size();
        List list4 = (List) sq4.j(obj, j);
        if (list4.isEmpty()) {
            List zzknVar = list4 instanceof zzko ? new zzkn(size) : ((list4 instanceof op4) && (list4 instanceof zzkg)) ? ((zzkg) list4).zzd(size) : new ArrayList(size);
            sq4.r(obj, j, zzknVar);
            list2 = zzknVar;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                sq4.r(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof zzmn) {
                zzkn zzknVar2 = new zzkn(list4.size() + size);
                zzknVar2.addAll(zzknVar2.size(), (zzmn) list4);
                sq4.r(obj, j, zzknVar2);
                list = zzknVar2;
            } else {
                boolean z = list4 instanceof op4;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof zzkg;
                    list2 = list4;
                    if (z2) {
                        zzkg zzkgVar = (zzkg) list4;
                        list2 = list4;
                        if (!zzkgVar.zzc()) {
                            zzkg<E> zzkgVarZzd = zzkgVar.zzd(list4.size() + size);
                            sq4.r(obj, j, zzkgVarZzd);
                            list2 = zzkgVarZzd;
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
        sq4.r(obj, j, list3);
    }
}
