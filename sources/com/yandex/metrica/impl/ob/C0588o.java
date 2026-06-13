package com.yandex.metrica.impl.ob;

import defpackage.py3;
import defpackage.vy3;
import defpackage.wx3;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0588o implements InterfaceC0762v {
    private final vy3 a;

    public C0588o(vy3 vy3Var) {
        defpackage.kb.f(vy3Var, "systemTimeProvider");
        this.a = vy3Var;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0762v
    public Map<String, wx3> a(C0613p c0613p, Map<String, ? extends wx3> map, InterfaceC0687s interfaceC0687s) {
        wx3 wx3VarA;
        defpackage.kb.f(c0613p, "config");
        defpackage.kb.f(map, "history");
        defpackage.kb.f(interfaceC0687s, "storage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends wx3> entry : map.entrySet()) {
            wx3 value = entry.getValue();
            this.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = true;
            if (value.a != py3.INAPP || interfaceC0687s.a() ? !((wx3VarA = interfaceC0687s.a(value.b)) == null || (!defpackage.kb.a(wx3VarA.c, value.c)) || (value.a == py3.SUBS && jCurrentTimeMillis - wx3VarA.e >= TimeUnit.SECONDS.toMillis(c0613p.a))) : jCurrentTimeMillis - value.d > TimeUnit.SECONDS.toMillis(c0613p.b)) {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public /* synthetic */ C0588o(vy3 vy3Var, int i) {
        this((i & 1) != 0 ? new vy3() : null);
    }
}
