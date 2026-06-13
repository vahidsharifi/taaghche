package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public class Ma implements InterfaceC0425ha<Nl, C0580ng.u> {

    @NonNull
    private final La a;

    public Ma() {
        this(new La());
    }

    @VisibleForTesting
    public Ma(@NonNull La la) {
        this.a = la;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.u b(@NonNull Nl nl) {
        C0580ng.u uVar = new C0580ng.u();
        uVar.b = nl.a;
        uVar.c = nl.b;
        uVar.d = nl.c;
        uVar.e = nl.d;
        uVar.j = nl.e;
        uVar.k = nl.f;
        uVar.l = nl.g;
        uVar.m = nl.h;
        uVar.o = nl.i;
        uVar.p = nl.j;
        uVar.f = nl.k;
        uVar.g = nl.l;
        uVar.h = nl.m;
        uVar.i = nl.n;
        uVar.q = nl.o;
        uVar.n = this.a.b(nl.p);
        return uVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Nl a(@NonNull C0580ng.u uVar) {
        return new Nl(uVar.b, uVar.c, uVar.d, uVar.e, uVar.j, uVar.k, uVar.l, uVar.m, uVar.o, uVar.p, uVar.f, uVar.g, uVar.h, uVar.i, uVar.q, this.a.a(uVar.n));
    }
}
