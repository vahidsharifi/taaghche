package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.P3;
import defpackage.j50;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class L3 implements T2<P3.a, P3.a> {
    @Override // com.yandex.metrica.impl.ob.T2, defpackage.m41
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<P3.a> mo4invoke(List<P3.a> list, P3.a aVar) {
        boolean z;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((P3.a) it.next()).a() == aVar.a()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (!z) {
            return j50.B(list, aVar);
        }
        if (aVar.a() != E0.APP) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((P3.a) obj).a() == E0.APP)) {
                arrayList.add(obj);
            }
        }
        return j50.B(arrayList, aVar);
    }
}
