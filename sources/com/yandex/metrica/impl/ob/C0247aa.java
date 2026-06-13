package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0356eg;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0247aa implements InterfaceC0425ha<C0329de, C0356eg> {

    @NonNull
    private final C0325da a;

    public C0247aa() {
        this(new C0325da());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0329de a(@NonNull C0356eg c0356eg) {
        C0356eg c0356eg2 = c0356eg;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            C0356eg.b[] bVarArr = c0356eg2.b;
            if (i2 >= bVarArr.length) {
                break;
            }
            C0356eg.b bVar = bVarArr[i2];
            arrayList.add(new C0528le(bVar.b, bVar.c));
            i2++;
        }
        C0356eg.a aVar = c0356eg2.c;
        H hA = aVar != null ? this.a.a(aVar) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = c0356eg2.d;
            if (i >= strArr.length) {
                return new C0329de(arrayList, hA, arrayList2);
            }
            arrayList2.add(strArr[i]);
            i++;
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0356eg b(@NonNull C0329de c0329de) {
        C0329de c0329de2 = c0329de;
        C0356eg c0356eg = new C0356eg();
        c0356eg.b = new C0356eg.b[c0329de2.a.size()];
        int i = 0;
        int i2 = 0;
        for (C0528le c0528le : c0329de2.a) {
            C0356eg.b[] bVarArr = c0356eg.b;
            C0356eg.b bVar = new C0356eg.b();
            bVar.b = c0528le.a;
            bVar.c = c0528le.b;
            bVarArr[i2] = bVar;
            i2++;
        }
        H h = c0329de2.b;
        if (h != null) {
            c0356eg.c = this.a.b(h);
        }
        c0356eg.d = new String[c0329de2.c.size()];
        Iterator<String> it = c0329de2.c.iterator();
        while (it.hasNext()) {
            c0356eg.d[i] = it.next();
            i++;
        }
        return c0356eg;
    }

    @VisibleForTesting
    public C0247aa(@NonNull C0325da c0325da) {
        this.a = c0325da;
    }
}
