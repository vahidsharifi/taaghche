package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0455ig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0878za implements InterfaceC0425ha<List<C0528le>, C0455ig> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0528le> a(@NonNull C0455ig c0455ig) {
        C0455ig c0455ig2 = c0455ig;
        ArrayList arrayList = new ArrayList(c0455ig2.b.length);
        int i = 0;
        while (true) {
            C0455ig.a[] aVarArr = c0455ig2.b;
            if (i >= aVarArr.length) {
                return arrayList;
            }
            C0455ig.a aVar = aVarArr[i];
            arrayList.add(new C0528le(aVar.b, aVar.c));
            i++;
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0455ig b(@NonNull List<C0528le> list) {
        List<C0528le> list2 = list;
        C0455ig c0455ig = new C0455ig();
        c0455ig.b = new C0455ig.a[list2.size()];
        for (int i = 0; i < list2.size(); i++) {
            C0455ig.a[] aVarArr = c0455ig.b;
            C0528le c0528le = list2.get(i);
            C0455ig.a aVar = new C0455ig.a();
            aVar.b = c0528le.a;
            aVar.c = c0528le.b;
            aVarArr[i] = aVar;
        }
        return c0455ig;
    }
}
