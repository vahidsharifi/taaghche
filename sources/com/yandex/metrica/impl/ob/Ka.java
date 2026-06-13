package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.Yi;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Ka implements InterfaceC0425ha<Yi, C0580ng.s> {
    private static final EnumMap<Yi.b, String> a;
    private static final Map<String, Yi.b> b;

    static {
        EnumMap<Yi.b, String> enumMap = new EnumMap<>(Yi.b.class);
        a = enumMap;
        HashMap map = new HashMap();
        b = map;
        Yi.b bVar = Yi.b.WIFI;
        enumMap.put(bVar, "wifi");
        Yi.b bVar2 = Yi.b.CELL;
        enumMap.put(bVar2, "cell");
        map.put("wifi", bVar);
        map.put("cell", bVar2);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.s b(@NonNull Yi yi) {
        C0580ng.s sVar = new C0580ng.s();
        if (yi.a != null) {
            C0580ng.t tVar = new C0580ng.t();
            sVar.b = tVar;
            Yi.a aVar = yi.a;
            tVar.b = aVar.a;
            tVar.c = aVar.b;
        }
        if (yi.b != null) {
            C0580ng.t tVar2 = new C0580ng.t();
            sVar.c = tVar2;
            Yi.a aVar2 = yi.b;
            tVar2.b = aVar2.a;
            tVar2.c = aVar2.b;
        }
        return sVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Yi a(@NonNull C0580ng.s sVar) {
        C0580ng.t tVar = sVar.b;
        Yi.a aVar = tVar != null ? new Yi.a(tVar.b, tVar.c) : null;
        C0580ng.t tVar2 = sVar.c;
        return new Yi(aVar, tVar2 != null ? new Yi.a(tVar2.b, tVar2.c) : null);
    }
}
