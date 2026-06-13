package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;
import defpackage.j50;
import defpackage.wx3;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0538m implements InterfaceC0687s {
    private boolean a;
    private final Map<String, wx3> b;
    private final InterfaceC0737u c;

    public C0538m(InterfaceC0737u interfaceC0737u) {
        defpackage.kb.f(interfaceC0737u, "storage");
        this.c = interfaceC0737u;
        C0791w3 c0791w3 = (C0791w3) interfaceC0737u;
        this.a = c0791w3.b();
        List<wx3> listA = c0791w3.a();
        defpackage.kb.e(listA, "storage.billingInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listA) {
            linkedHashMap.put(((wx3) obj).b, obj);
        }
        this.b = linkedHashMap;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    @WorkerThread
    public void a(Map<String, ? extends wx3> map) {
        defpackage.kb.f(map, "history");
        for (wx3 wx3Var : map.values()) {
            Map<String, wx3> map2 = this.b;
            String str = wx3Var.b;
            defpackage.kb.e(str, "billingInfo.sku");
            map2.put(str, wx3Var);
        }
        ((C0791w3) this.c).a(j50.F(this.b.values()), this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    public void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        ((C0791w3) this.c).a(j50.F(this.b.values()), this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    public wx3 a(String str) {
        defpackage.kb.f(str, "sku");
        return this.b.get(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    public boolean a() {
        return this.a;
    }
}
