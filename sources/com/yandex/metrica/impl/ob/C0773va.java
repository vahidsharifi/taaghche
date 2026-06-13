package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0773va implements InterfaceC0425ha {

    @NonNull
    private final C0748ua a;

    @NonNull
    private final C0798wa b;

    public C0773va() {
        this(new C0748ua(), new C0798wa());
    }

    @VisibleForTesting
    public C0773va(@NonNull C0748ua c0748ua, @NonNull C0798wa c0798wa) {
        this.a = c0748ua;
        this.b = c0798wa;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.k b(@NonNull Zc zc) {
        C0580ng.k kVar = new C0580ng.k();
        kVar.b = this.a.b(zc.a);
        kVar.c = this.b.b(zc.b);
        return kVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Zc a(@NonNull C0580ng.k kVar) {
        C0748ua c0748ua = this.a;
        C0580ng.k.a aVar = kVar.b;
        C0580ng.k.a aVar2 = new C0580ng.k.a();
        if (aVar == null) {
            aVar = aVar2;
        }
        Xc xcA = c0748ua.a(aVar);
        C0798wa c0798wa = this.b;
        C0580ng.k.b bVar = kVar.c;
        C0580ng.k.b bVar2 = new C0580ng.k.b();
        if (bVar == null) {
            bVar = bVar2;
        }
        return new Zc(xcA, c0798wa.a(bVar));
    }
}
