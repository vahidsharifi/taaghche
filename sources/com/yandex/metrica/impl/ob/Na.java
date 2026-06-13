package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: loaded from: classes2.dex */
public class Na implements InterfaceC0425ha<C0362em, C0580ng.v> {

    @NonNull
    private final La a;

    public Na() {
        this(new La());
    }

    @VisibleForTesting
    public Na(@NonNull La la) {
        this.a = la;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.v b(@NonNull C0362em c0362em) {
        C0580ng.v vVar = new C0580ng.v();
        vVar.b = c0362em.a;
        vVar.c = c0362em.b;
        vVar.d = c0362em.c;
        vVar.e = c0362em.d;
        vVar.f = c0362em.e;
        vVar.g = c0362em.f;
        vVar.h = c0362em.g;
        vVar.i = this.a.b(c0362em.h);
        return vVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0362em a(@NonNull C0580ng.v vVar) {
        return new C0362em(vVar.b, vVar.c, vVar.d, vVar.e, vVar.f, vVar.g, vVar.h, this.a.a(vVar.i));
    }
}
