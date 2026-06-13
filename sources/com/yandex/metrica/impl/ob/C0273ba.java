package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.C0681ri;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0273ba implements InterfaceC0425ha<C0681ri, C0580ng.a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.a b(@NonNull C0681ri c0681ri) {
        C0580ng.a.C0125a c0125a;
        C0580ng.a aVar = new C0580ng.a();
        aVar.b = new C0580ng.a.b[c0681ri.a.size()];
        for (int i = 0; i < c0681ri.a.size(); i++) {
            C0580ng.a.b bVar = new C0580ng.a.b();
            Pair<String, C0681ri.a> pair = c0681ri.a.get(i);
            bVar.b = (String) pair.first;
            if (pair.second != null) {
                bVar.c = new C0580ng.a.C0125a();
                C0681ri.a aVar2 = (C0681ri.a) pair.second;
                if (aVar2 == null) {
                    c0125a = null;
                } else {
                    C0580ng.a.C0125a c0125a2 = new C0580ng.a.C0125a();
                    c0125a2.b = aVar2.a;
                    c0125a = c0125a2;
                }
                bVar.c = c0125a;
            }
            aVar.b[i] = bVar;
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0681ri a(@NonNull C0580ng.a aVar) {
        ArrayList arrayList = new ArrayList();
        for (C0580ng.a.b bVar : aVar.b) {
            String str = bVar.b;
            C0580ng.a.C0125a c0125a = bVar.c;
            arrayList.add(new Pair(str, c0125a == null ? null : new C0681ri.a(c0125a.b)));
        }
        return new C0681ri(arrayList);
    }
}
