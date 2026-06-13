package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.Ei;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Ca implements InterfaceC0425ha {
    private static final Map<Integer, Ei.a> a = Collections.unmodifiableMap(new a());
    private static final Map<Ei.a, Integer> b = Collections.unmodifiableMap(new b());

    public class a extends HashMap<Integer, Ei.a> {
        public a() {
            put(1, Ei.a.WIFI);
            put(2, Ei.a.CELL);
        }
    }

    public class b extends HashMap<Ei.a, Integer> {
        public b() {
            put(Ei.a.WIFI, 1);
            put(Ei.a.CELL, 2);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.n b(@NonNull Ei ei) {
        C0580ng.n nVar = new C0580ng.n();
        nVar.b = ei.a;
        nVar.c = ei.b;
        nVar.d = ei.c;
        List<Pair<String, String>> list = ei.d;
        C0580ng.n.a[] aVarArr = new C0580ng.n.a[list.size()];
        int i = 0;
        for (Pair<String, String> pair : list) {
            C0580ng.n.a aVar = new C0580ng.n.a();
            aVar.b = (String) pair.first;
            aVar.c = (String) pair.second;
            aVarArr[i] = aVar;
            i++;
        }
        nVar.e = aVarArr;
        Long l = ei.e;
        nVar.f = l == null ? 0L : l.longValue();
        List<Ei.a> list2 = ei.f;
        int[] iArr = new int[list2.size()];
        for (int i2 = 0; i2 < list2.size(); i2++) {
            iArr[i2] = b.get(list2.get(i2)).intValue();
        }
        nVar.g = iArr;
        return nVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Ei a(@NonNull C0580ng.n nVar) {
        String str = nVar.b;
        String str2 = nVar.c;
        String str3 = nVar.d;
        C0580ng.n.a[] aVarArr = nVar.e;
        ArrayList arrayList = new ArrayList(aVarArr.length);
        for (C0580ng.n.a aVar : aVarArr) {
            arrayList.add(new Pair(aVar.b, aVar.c));
        }
        Long lValueOf = Long.valueOf(nVar.f);
        int[] iArr = nVar.g;
        ArrayList arrayList2 = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList2.add(a.get(Integer.valueOf(i)));
        }
        return new Ei(str, str2, str3, arrayList, lValueOf, arrayList2);
    }
}
