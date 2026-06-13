package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0265b2;
import com.yandex.metrica.impl.ob.C0505kg;
import com.yandex.metrica.impl.ob.C0605og;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Ba implements InterfaceC0425ha {
    private static final Map<Integer, C0265b2.d> a = Collections.unmodifiableMap(new a());
    private static final Map<C0265b2.d, Integer> b = Collections.unmodifiableMap(new b());

    public class a extends HashMap<Integer, C0265b2.d> {
        public a() {
            put(1, C0265b2.d.WIFI);
            put(2, C0265b2.d.CELL);
        }
    }

    public class b extends HashMap<C0265b2.d, Integer> {
        public b() {
            put(C0265b2.d.WIFI, 1);
            put(C0265b2.d.CELL, 2);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull Object obj) {
        C0505kg c0505kg = (C0505kg) obj;
        ArrayList arrayList = new ArrayList();
        C0505kg.a[] aVarArr = c0505kg.b;
        int length = aVarArr.length;
        boolean z = false;
        int i = 0;
        while (i < length) {
            C0505kg.a aVar = aVarArr[i];
            String str = aVar.b;
            String str2 = aVar.c;
            String str3 = aVar.d;
            C0505kg.a.C0123a[] c0123aArr = aVar.e;
            C0312cn c0312cn = new C0312cn(z);
            int length2 = c0123aArr.length;
            int i2 = 0;
            while (i2 < length2) {
                C0505kg.a.C0123a c0123a = c0123aArr[i2];
                c0312cn.a(c0123a.b, c0123a.c);
                i2++;
                aVarArr = aVarArr;
            }
            C0505kg.a[] aVarArr2 = aVarArr;
            long j = aVar.f;
            int[] iArr = aVar.g;
            ArrayList arrayList2 = new ArrayList(iArr.length);
            int length3 = iArr.length;
            int i3 = 0;
            while (i3 < length3) {
                arrayList2.add(a.get(Integer.valueOf(iArr[i3])));
                i3++;
                iArr = iArr;
                length = length;
            }
            arrayList.add(new C0605og.e.a(str, str2, str3, c0312cn, j, arrayList2));
            i++;
            aVarArr = aVarArr2;
            z = false;
        }
        return new C0605og.e(arrayList, Arrays.asList(c0505kg.c));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object b(@NonNull Object obj) {
        C0605og.e eVar = (C0605og.e) obj;
        C0505kg c0505kg = new C0505kg();
        Set<String> setA = eVar.a();
        c0505kg.c = (String[]) setA.toArray(new String[((HashSet) setA).size()]);
        List<C0605og.e.a> listB = eVar.b();
        C0505kg.a[] aVarArr = new C0505kg.a[listB.size()];
        for (int i = 0; i < listB.size(); i++) {
            C0605og.e.a aVar = listB.get(i);
            C0505kg.a aVar2 = new C0505kg.a();
            aVar2.b = aVar.a;
            aVar2.c = aVar.b;
            C0505kg.a.C0123a[] c0123aArr = new C0505kg.a.C0123a[aVar.d.c()];
            int i2 = 0;
            for (Map.Entry<String, ? extends Collection<String>> entry : aVar.d.a()) {
                for (String str : entry.getValue()) {
                    C0505kg.a.C0123a c0123a = new C0505kg.a.C0123a();
                    c0123a.b = entry.getKey();
                    c0123a.c = str;
                    c0123aArr[i2] = c0123a;
                    i2++;
                }
            }
            aVar2.e = c0123aArr;
            aVar2.d = aVar.c;
            aVar2.f = aVar.e;
            List<C0265b2.d> list = aVar.f;
            int[] iArr = new int[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                iArr[i3] = b.get(list.get(i3)).intValue();
            }
            aVar2.g = iArr;
            aVarArr[i] = aVar2;
        }
        c0505kg.b = aVarArr;
        return c0505kg;
    }
}
