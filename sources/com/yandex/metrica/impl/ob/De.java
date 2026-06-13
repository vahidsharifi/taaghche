package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Ee;
import defpackage.j50;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class De implements T2<Ee.a, Oe> {
    private final boolean a;

    public De(Ee ee) {
        List<Ee.a> list = ee.b;
        defpackage.kb.e(list, "stateFromDisk.candidates");
        boolean z = false;
        if (list.isEmpty()) {
            z = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Ee.a) it.next()).c == E0.APP) {
                    break;
                }
            }
            z = true;
        }
        this.a = z;
    }

    @Override // com.yandex.metrica.impl.ob.T2, defpackage.m41
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<Ee.a> mo4invoke(List<? extends Ee.a> list, Oe oe) {
        Ee.a aVar = new Ee.a(oe.a, oe.b, oe.e);
        boolean z = true;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Ee.a) it.next()).c == oe.e) {
                    break;
                }
            }
            z = false;
        }
        if (!z) {
            return j50.B(list, aVar);
        }
        if (aVar.c == E0.APP && this.a) {
            return j50.B(list, aVar);
        }
        return null;
    }
}
