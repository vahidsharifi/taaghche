package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0723ta implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.y.a[] b(@NonNull List<Qc> list) {
        C0580ng.y.a[] aVarArr = new C0580ng.y.a[list.size()];
        for (int i = 0; i < list.size(); i++) {
            Qc qc = list.get(i);
            C0580ng.y.a aVar = new C0580ng.y.a();
            aVar.b = qc.a;
            aVar.c = qc.b;
            aVarArr[i] = aVar;
        }
        return aVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<Qc> a(@NonNull C0580ng.y.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (C0580ng.y.a aVar : aVarArr) {
            arrayList.add(new Qc(aVar.b, aVar.c));
        }
        return arrayList;
    }
}
