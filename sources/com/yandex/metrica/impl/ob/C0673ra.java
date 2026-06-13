package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0673ra implements InterfaceC0425ha {

    @NonNull
    private final C0649qa a;

    public C0673ra() {
        this(new C0649qa());
    }

    @VisibleForTesting
    public C0673ra(@NonNull C0649qa c0649qa) {
        this.a = c0649qa;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.k.a.b b(@NonNull Mc mc) {
        C0580ng.k.a.b bVar = new C0580ng.k.a.b();
        Bd bd = mc.a;
        bVar.b = bd.a;
        bVar.c = bd.b;
        Kc kc = mc.b;
        if (kc != null) {
            bVar.d = this.a.b(kc);
        }
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Mc a(@NonNull C0580ng.k.a.b bVar) {
        C0580ng.k.a.b.C0128a c0128a = bVar.d;
        return new Mc(new Bd(bVar.b, bVar.c), c0128a != null ? this.a.a(c0128a) : null);
    }
}
