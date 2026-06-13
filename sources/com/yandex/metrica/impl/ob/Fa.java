package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0555mg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Fa implements InterfaceC0425ha<Hh, C0555mg> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Hh a(@NonNull C0555mg c0555mg) {
        C0555mg c0555mg2 = c0555mg;
        ArrayList arrayList = new ArrayList(c0555mg2.b.length);
        int i = 0;
        while (true) {
            C0555mg.a[] aVarArr = c0555mg2.b;
            if (i >= aVarArr.length) {
                return new Hh(arrayList, c0555mg2.c, c0555mg2.d, c0555mg2.e, c0555mg2.f);
            }
            C0555mg.a aVar = aVarArr[i];
            ArrayList arrayList2 = new ArrayList();
            String[] strArr = aVar.c;
            if (strArr != null && strArr.length > 0) {
                arrayList2 = new ArrayList(aVar.c.length);
                int i2 = 0;
                while (true) {
                    String[] strArr2 = aVar.c;
                    if (i2 < strArr2.length) {
                        arrayList2.add(strArr2[i2]);
                        i2++;
                    }
                }
            }
            arrayList.add(new Kh(O2.b(aVar.b), arrayList2));
            i++;
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0555mg b(@NonNull Hh hh) {
        Hh hh2 = hh;
        C0555mg c0555mg = new C0555mg();
        c0555mg.b = new C0555mg.a[hh2.a.size()];
        for (int i = 0; i < hh2.a.size(); i++) {
            C0555mg.a[] aVarArr = c0555mg.b;
            Kh kh = hh2.a.get(i);
            C0555mg.a aVar = new C0555mg.a();
            aVar.b = kh.a;
            List<String> list = kh.b;
            aVar.c = new String[list.size()];
            Iterator<String> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                aVar.c[i2] = it.next();
                i2++;
            }
            aVarArr[i] = aVar;
        }
        c0555mg.c = hh2.b;
        c0555mg.d = hh2.c;
        c0555mg.e = hh2.d;
        c0555mg.f = hh2.e;
        return c0555mg;
    }
}
