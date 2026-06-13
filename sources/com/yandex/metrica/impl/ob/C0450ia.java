package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0580ng;
import defpackage.fm1;
import defpackage.ug1;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0450ia implements InterfaceC0425ha<Map<String, ? extends List<? extends String>>, C0580ng.d[]> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public /* bridge */ /* synthetic */ C0580ng.d[] b(Map<String, ? extends List<? extends String>> map) {
        return a((Map<String, ? extends List<String>>) map);
    }

    public C0580ng.d[] a(Map<String, ? extends List<String>> map) {
        int size = map.size();
        C0580ng.d[] dVarArr = new C0580ng.d[size];
        for (int i = 0; i < size; i++) {
            dVarArr[i] = new C0580ng.d();
        }
        int i2 = 0;
        for (Object obj : map.entrySet()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                fm1.q();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj;
            dVarArr[i2].b = (String) entry.getKey();
            C0580ng.d dVar = dVarArr[i2];
            Object[] array = ((Collection) entry.getValue()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            dVar.c = (String[]) array;
            i2 = i3;
        }
        return dVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public Map<String, List<String>> a(C0580ng.d[] dVarArr) {
        int iB = ug1.b(dVarArr.length);
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (C0580ng.d dVar : dVarArr) {
            String str = dVar.b;
            String[] strArr = dVar.c;
            defpackage.kb.e(strArr, "it.hosts");
            linkedHashMap.put(str, defpackage.nd.z(strArr));
        }
        return linkedHashMap;
    }
}
