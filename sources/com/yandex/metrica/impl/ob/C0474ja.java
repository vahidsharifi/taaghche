package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0474ja implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object b(@NonNull Object obj) {
        Za za = (Za) obj;
        C0580ng.e eVar = new C0580ng.e();
        eVar.b = za.a;
        eVar.c = za.b;
        return eVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Za a(@NonNull C0580ng.e eVar) {
        return new Za(eVar.b, eVar.c);
    }
}
