package defpackage;

import defpackage.dh;
import defpackage.fl3;
import defpackage.x13;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d23 implements ul2 {
    public final ul2<m40> a = fl3.a.a;

    @Override // defpackage.ul2
    public final Object get() {
        m40 m40Var = this.a.get();
        HashMap map = new HashMap();
        uk2 uk2Var = uk2.DEFAULT;
        x13.a.AbstractC0199a abstractC0199aA = x13.a.a();
        abstractC0199aA.b(30000L);
        abstractC0199aA.c();
        map.put(uk2Var, abstractC0199aA.a());
        uk2 uk2Var2 = uk2.HIGHEST;
        x13.a.AbstractC0199a abstractC0199aA2 = x13.a.a();
        abstractC0199aA2.b(1000L);
        abstractC0199aA2.c();
        map.put(uk2Var2, abstractC0199aA2.a());
        uk2 uk2Var3 = uk2.VERY_LOW;
        x13.a.AbstractC0199a abstractC0199aA3 = x13.a.a();
        abstractC0199aA3.b(86400000L);
        abstractC0199aA3.c();
        Set<x13.b> setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(x13.b.NETWORK_UNMETERED, x13.b.DEVICE_IDLE)));
        dh.b bVar = (dh.b) abstractC0199aA3;
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        bVar.c = setUnmodifiableSet;
        map.put(uk2Var3, bVar.a());
        if (m40Var == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (map.keySet().size() < uk2.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new ch(m40Var, map);
    }
}
