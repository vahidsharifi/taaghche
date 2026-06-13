package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.py3;
import defpackage.vy3;
import defpackage.wx3;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0488k implements InterfaceC0762v {

    @NonNull
    private final vy3 a;

    public C0488k() {
        this(new vy3());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0762v
    @NonNull
    public Map<String, wx3> a(@NonNull C0613p c0613p, @NonNull Map<String, wx3> map, @NonNull InterfaceC0687s interfaceC0687s) {
        wx3 wx3VarA;
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            wx3 wx3Var = map.get(str);
            this.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (wx3Var.a != py3.INAPP || interfaceC0687s.a() ? !((wx3VarA = interfaceC0687s.a(wx3Var.b)) != null && wx3VarA.c.equals(wx3Var.c) && (wx3Var.a != py3.SUBS || jCurrentTimeMillis - wx3VarA.e < TimeUnit.SECONDS.toMillis((long) c0613p.a))) : jCurrentTimeMillis - wx3Var.d <= TimeUnit.SECONDS.toMillis((long) c0613p.b)) {
                map2.put(str, wx3Var);
            }
        }
        return map2;
    }

    public C0488k(@NonNull vy3 vy3Var) {
        this.a = vy3Var;
    }
}
