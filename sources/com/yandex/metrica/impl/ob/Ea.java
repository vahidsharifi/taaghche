package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public class Ea implements InterfaceC0425ha<Gi, C0580ng.o> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.o b(@NonNull Gi gi) {
        C0580ng.o oVar = new C0580ng.o();
        oVar.b = gi.a;
        oVar.c = gi.b;
        oVar.d = gi.c;
        oVar.e = gi.d;
        return oVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Gi a(@NonNull C0580ng.o oVar) {
        return new Gi(oVar.b, oVar.c, oVar.d, oVar.e);
    }
}
