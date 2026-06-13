package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0524la implements InterfaceC0425ha<G0, C0580ng.g> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public C0580ng.g b(G0 g0) {
        C0580ng.g gVar = new C0580ng.g();
        gVar.b = g0.a();
        return gVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public G0 a(C0580ng.g gVar) {
        return new G0(gVar.b);
    }
}
