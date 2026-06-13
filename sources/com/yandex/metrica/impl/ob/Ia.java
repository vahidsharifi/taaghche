package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public final class Ia implements InterfaceC0425ha<Wi, C0580ng.q> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public C0580ng.q b(Wi wi) {
        C0580ng.q qVar = new C0580ng.q();
        qVar.b = wi.a();
        return qVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public Wi a(C0580ng.q qVar) {
        return new Wi(qVar.b);
    }
}
