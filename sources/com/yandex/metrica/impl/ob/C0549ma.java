package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0549ma implements InterfaceC0425ha<C0831xi, C0580ng.h> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.h b(C0831xi c0831xi) {
        C0580ng.h hVar = new C0580ng.h();
        hVar.b = c0831xi.c();
        hVar.c = c0831xi.b();
        hVar.d = c0831xi.a();
        hVar.f = c0831xi.e();
        hVar.e = c0831xi.d();
        return hVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public C0831xi a(C0580ng.h hVar) {
        String str = hVar.b;
        defpackage.kb.e(str, "nano.url");
        return new C0831xi(str, hVar.c, hVar.d, hVar.e, hVar.f);
    }
}
