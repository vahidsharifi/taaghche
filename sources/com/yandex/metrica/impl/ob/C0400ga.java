package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0406gg;
import com.yandex.metrica.impl.ob.P3;
import defpackage.ug1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0400ga implements InterfaceC0425ha<P3, C0406gg> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public P3 a(C0406gg c0406gg) {
        C0406gg c0406gg2 = c0406gg;
        C0406gg.a aVar = c0406gg2.b;
        if (aVar == null) {
            aVar = new C0406gg.a();
        }
        P3.a aVarA = a(aVar);
        C0406gg.a[] aVarArr = c0406gg2.c;
        defpackage.kb.e(aVarArr, "nano.candidates");
        ArrayList arrayList = new ArrayList(aVarArr.length);
        for (C0406gg.a aVar2 : aVarArr) {
            defpackage.kb.e(aVar2, "it");
            arrayList.add(a(aVar2));
        }
        return new P3(aVarA, arrayList);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public C0406gg b(P3 p3) {
        P3 p32 = p3;
        C0406gg c0406gg = new C0406gg();
        c0406gg.b = a(p32.c());
        int size = p32.a().size();
        C0406gg.a[] aVarArr = new C0406gg.a[size];
        for (int i = 0; i < size; i++) {
            aVarArr[i] = a(p32.a().get(i));
        }
        c0406gg.c = aVarArr;
        return c0406gg;
    }

    private final C0406gg.a a(P3.a aVar) {
        C0406gg.b bVar;
        C0406gg.a aVar2 = new C0406gg.a();
        Map<String, String> mapB = aVar.b();
        int i = 0;
        if (mapB != null) {
            bVar = new C0406gg.b();
            int size = mapB.size();
            C0406gg.b.a[] aVarArr = new C0406gg.b.a[size];
            for (int i2 = 0; i2 < size; i2++) {
                aVarArr[i2] = new C0406gg.b.a();
            }
            bVar.b = aVarArr;
            int i3 = 0;
            for (Map.Entry<String, String> entry : mapB.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                C0406gg.b.a[] aVarArr2 = bVar.b;
                aVarArr2[i3].b = key;
                aVarArr2[i3].c = value;
                i3++;
            }
        } else {
            bVar = null;
        }
        aVar2.b = bVar;
        int iOrdinal = aVar.a().ordinal();
        if (iOrdinal == 1) {
            i = 1;
        } else if (iOrdinal == 2) {
            i = 2;
        } else if (iOrdinal == 3) {
            i = 3;
        }
        aVar2.c = i;
        return aVar2;
    }

    private final P3.a a(C0406gg.a aVar) {
        E0 e0;
        C0406gg.b bVar = aVar.b;
        Map<String, String> mapA = bVar != null ? a(bVar) : null;
        int i = aVar.c;
        if (i == 0) {
            e0 = E0.UNDEFINED;
        } else if (i == 1) {
            e0 = E0.APP;
        } else if (i == 2) {
            e0 = E0.SATELLITE;
        } else if (i != 3) {
            e0 = E0.UNDEFINED;
        } else {
            e0 = E0.RETAIL;
        }
        return new P3.a(mapA, e0);
    }

    private final Map<String, String> a(C0406gg.b bVar) {
        C0406gg.b.a[] aVarArr = bVar.b;
        defpackage.kb.e(aVarArr, "proto.pairs");
        int iB = ug1.b(aVarArr.length);
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (C0406gg.b.a aVar : aVarArr) {
            linkedHashMap.put(aVar.b, aVar.c);
        }
        return linkedHashMap;
    }
}
