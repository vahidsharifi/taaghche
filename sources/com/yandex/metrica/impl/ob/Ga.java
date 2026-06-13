package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public class Ga implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.p b(@NonNull Hi hi) {
        C0580ng.p pVar = new C0580ng.p();
        pVar.b = hi.a;
        pVar.c = hi.b;
        pVar.e = C0439i.a(hi.c);
        pVar.d = C0439i.a(hi.d);
        pVar.f = hi.e;
        pVar.g = hi.f;
        pVar.h = hi.g;
        pVar.i = hi.h;
        pVar.j = hi.i;
        pVar.k = hi.j;
        return pVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Hi a(@NonNull C0580ng.p pVar) {
        return new Hi(pVar.b, pVar.c, C0439i.a(pVar.e), C0439i.a(pVar.d), pVar.f, pVar.g, pVar.h, pVar.i, pVar.j, pVar.k);
    }
}
