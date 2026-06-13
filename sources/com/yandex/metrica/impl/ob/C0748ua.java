package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0748ua implements InterfaceC0425ha {

    @NonNull
    private final C0624pa a;

    @NonNull
    private final C0673ra b;

    public C0748ua() {
        this(new C0624pa(), new C0673ra());
    }

    @VisibleForTesting
    public C0748ua(@NonNull C0624pa c0624pa, @NonNull C0673ra c0673ra) {
        this.a = c0624pa;
        this.b = c0673ra;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.k.a b(@NonNull Xc xc) {
        C0580ng.k.a aVar = new C0580ng.k.a();
        aVar.b = xc.a;
        aVar.c = xc.b;
        aVar.d = xc.c;
        aVar.e = xc.d;
        aVar.f = xc.e;
        aVar.g = xc.f;
        aVar.h = xc.g;
        aVar.k = xc.h;
        aVar.i = xc.i;
        aVar.j = xc.j;
        aVar.q = xc.k;
        aVar.r = xc.l;
        Hc hc = xc.m;
        if (hc != null) {
            aVar.l = this.a.b(hc);
        }
        Hc hc2 = xc.n;
        if (hc2 != null) {
            aVar.m = this.a.b(hc2);
        }
        Hc hc3 = xc.o;
        if (hc3 != null) {
            aVar.n = this.a.b(hc3);
        }
        Hc hc4 = xc.p;
        if (hc4 != null) {
            aVar.o = this.a.b(hc4);
        }
        Mc mc = xc.q;
        if (mc != null) {
            aVar.p = this.b.b(mc);
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Xc a(@NonNull C0580ng.k.a aVar) {
        C0580ng.k.a.C0126a c0126a = aVar.l;
        Hc hcA = c0126a != null ? this.a.a(c0126a) : null;
        C0580ng.k.a.C0126a c0126a2 = aVar.m;
        Hc hcA2 = c0126a2 != null ? this.a.a(c0126a2) : null;
        C0580ng.k.a.C0126a c0126a3 = aVar.n;
        Hc hcA3 = c0126a3 != null ? this.a.a(c0126a3) : null;
        C0580ng.k.a.C0126a c0126a4 = aVar.o;
        Hc hcA4 = c0126a4 != null ? this.a.a(c0126a4) : null;
        C0580ng.k.a.b bVar = aVar.p;
        return new Xc(aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h, aVar.k, aVar.i, aVar.j, aVar.q, aVar.r, hcA, hcA2, hcA3, hcA4, bVar != null ? this.b.a(bVar) : null);
    }
}
