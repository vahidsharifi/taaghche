package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0437hm;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class La implements InterfaceC0425ha<List<C0437hm>, C0580ng.x[]> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.x[] b(@NonNull List<C0437hm> list) {
        C0580ng.x[] xVarArr = new C0580ng.x[list.size()];
        for (int i = 0; i < list.size(); i++) {
            C0437hm c0437hm = list.get(i);
            C0580ng.x xVar = new C0580ng.x();
            xVar.b = c0437hm.a.a;
            xVar.c = c0437hm.b;
            xVarArr[i] = xVar;
        }
        return xVarArr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0437hm> a(@NonNull C0580ng.x[] xVarArr) {
        ArrayList arrayList = new ArrayList(xVarArr.length);
        for (C0580ng.x xVar : xVarArr) {
            arrayList.add(new C0437hm(C0437hm.b.a(xVar.b), xVar.c));
        }
        return arrayList;
    }
}
