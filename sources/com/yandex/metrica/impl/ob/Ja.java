package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public class Ja implements InterfaceC0425ha<Xi, C0580ng.r> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0580ng.r b(@NonNull Xi xi) {
        C0580ng.r rVar = new C0580ng.r();
        rVar.b = xi.a;
        return rVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Xi a(@NonNull C0580ng.r rVar) {
        return new Xi(rVar.b);
    }
}
