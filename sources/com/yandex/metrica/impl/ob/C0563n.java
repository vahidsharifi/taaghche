package com.yandex.metrica.impl.ob;

import defpackage.vy3;
import defpackage.wx3;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0563n {
    public static final C0563n a = new C0563n();

    private C0563n() {
    }

    public static void a(C0563n c0563n, Map map, Map map2, String str, InterfaceC0687s interfaceC0687s, vy3 vy3Var, int i) {
        vy3 vy3Var2 = (i & 16) != 0 ? new vy3() : null;
        defpackage.kb.f(map, "history");
        defpackage.kb.f(map2, "newBillingInfo");
        defpackage.kb.f(str, "type");
        defpackage.kb.f(interfaceC0687s, "billingInfoManager");
        defpackage.kb.f(vy3Var2, "systemTimeProvider");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (wx3 wx3Var : map.values()) {
            if (map2.containsKey(wx3Var.b)) {
                wx3Var.e = jCurrentTimeMillis;
            } else {
                wx3 wx3VarA = interfaceC0687s.a(wx3Var.b);
                if (wx3VarA != null) {
                    wx3Var.e = wx3VarA.e;
                }
            }
        }
        interfaceC0687s.a((Map<String, wx3>) map);
        if (interfaceC0687s.a() || !defpackage.kb.a("inapp", str)) {
            return;
        }
        interfaceC0687s.b();
    }
}
