package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0530lg;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Da implements InterfaceC0425ha<C0715t2, C0530lg> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0715t2 a(@NonNull C0530lg c0530lg) {
        HashMap map;
        C0530lg c0530lg2 = c0530lg;
        C0530lg.a aVar = c0530lg2.b;
        if (aVar == null) {
            map = null;
        } else {
            HashMap map2 = new HashMap();
            for (C0530lg.a.C0124a c0124a : aVar.b) {
                map2.put(c0124a.b, c0124a.c);
            }
            map = map2;
        }
        return new C0715t2(map, c0530lg2.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0530lg b(@NonNull C0715t2 c0715t2) {
        C0530lg.a aVar;
        C0715t2 c0715t22 = c0715t2;
        C0530lg c0530lg = new C0530lg();
        Map<String, String> map = c0715t22.a;
        if (map == null) {
            aVar = null;
        } else {
            C0530lg.a aVar2 = new C0530lg.a();
            aVar2.b = new C0530lg.a.C0124a[map.size()];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C0530lg.a.C0124a c0124a = new C0530lg.a.C0124a();
                c0124a.b = entry.getKey();
                c0124a.c = entry.getValue();
                aVar2.b[i] = c0124a;
                i++;
            }
            aVar = aVar2;
        }
        c0530lg.b = aVar;
        c0530lg.c = c0715t22.b;
        return c0530lg;
    }
}
