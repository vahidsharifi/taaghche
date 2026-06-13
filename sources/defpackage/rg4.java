package defpackage;

import com.google.android.gms.internal.auth.zzeu;
import com.google.android.gms.internal.auth.zzez;
import com.google.android.gms.internal.auth.zzfa;
import com.google.android.gms.internal.auth.zzgu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rg4 extends vg4 {
    public static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    @Override // defpackage.vg4
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) wj4.f(obj, j);
        if (list instanceof zzfa) {
            objUnmodifiableList = ((zzfa) list).zze();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof yh4) && (list instanceof zzeu)) {
                zzeu zzeuVar = (zzeu) list;
                if (zzeuVar.zzc()) {
                    zzeuVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        wj4.p(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.vg4
    public final <E> void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List list3 = (List) wj4.f(obj2, j);
        int size = list3.size();
        List list4 = (List) wj4.f(obj, j);
        if (list4.isEmpty()) {
            List zzezVar = list4 instanceof zzfa ? new zzez(size) : ((list4 instanceof yh4) && (list4 instanceof zzeu)) ? ((zzeu) list4).zzd(size) : new ArrayList(size);
            wj4.p(obj, j, zzezVar);
            list2 = zzezVar;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                wj4.p(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof zzgu) {
                zzez zzezVar2 = new zzez(list4.size() + size);
                zzezVar2.addAll(zzezVar2.size(), (zzgu) list4);
                wj4.p(obj, j, zzezVar2);
                list = zzezVar2;
            } else {
                boolean z = list4 instanceof yh4;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof zzeu;
                    list2 = list4;
                    if (z2) {
                        zzeu zzeuVar = (zzeu) list4;
                        list2 = list4;
                        if (!zzeuVar.zzc()) {
                            zzeu<E> zzeuVarZzd = zzeuVar.zzd(list4.size() + size);
                            wj4.p(obj, j, zzeuVarZzd);
                            list2 = zzeuVarZzd;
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
        wj4.p(obj, j, list3);
    }
}
