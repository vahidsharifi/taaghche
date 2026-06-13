package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0848ya implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.l[] b(@NonNull List<C0528le> list) {
        C0580ng.l[] lVarArr = new C0580ng.l[list.size()];
        for (int i = 0; i < list.size(); i++) {
            C0528le c0528le = list.get(i);
            C0580ng.l lVar = new C0580ng.l();
            lVar.b = c0528le.a;
            lVar.c = c0528le.b;
            lVarArr[i] = lVar;
        }
        return lVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0528le> a(@NonNull C0580ng.l[] lVarArr) {
        ArrayList arrayList = new ArrayList(lVarArr.length);
        for (C0580ng.l lVar : lVarArr) {
            arrayList.add(new C0528le(lVar.b, lVar.c));
        }
        return arrayList;
    }
}
