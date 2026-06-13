package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.P3;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O3 implements InterfaceC0365f0<Map<String, ? extends String>> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0365f0, defpackage.y31
    public Boolean invoke(Object obj) {
        P0 p0I = P0.i();
        defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
        return Boolean.valueOf(p0I.e().b(new P3.a((Map) obj, E0.RETAIL)));
    }
}
