package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0299ca implements InterfaceC0425ha<C0613p, C0580ng.b> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0580ng.b b(@NonNull C0613p c0613p) {
        C0613p c0613p2 = c0613p;
        C0580ng.b bVar = new C0580ng.b();
        bVar.b = c0613p2.a;
        bVar.c = c0613p2.b;
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0613p a(@NonNull C0580ng.b bVar) {
        return new C0613p(bVar.b, bVar.c);
    }
}
