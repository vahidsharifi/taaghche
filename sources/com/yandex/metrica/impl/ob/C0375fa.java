package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0375fa implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.c b(@NonNull C0706si c0706si) {
        C0580ng.c cVar = new C0580ng.c();
        cVar.b = c0706si.a;
        cVar.c = c0706si.b;
        cVar.d = c0706si.c;
        cVar.e = c0706si.d;
        return cVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0706si a(@NonNull C0580ng.c cVar) {
        return new C0706si(cVar.b, cVar.c, cVar.d, cVar.e);
    }
}
