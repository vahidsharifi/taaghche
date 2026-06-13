package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0475jb implements InterfaceC0425ha<Bb, C0799wb<Uf.a, In>> {

    @NonNull
    private final C0575nb a;

    @NonNull
    private final Xn b;

    public C0475jb() {
        this(new C0575nb(), new Xn(20));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Bb a(@NonNull C0799wb<Uf.a, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0475jb(@NonNull C0575nb c0575nb, @NonNull Xn xn) {
        this.a = c0575nb;
        this.b = xn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.a, In> b(@NonNull Bb bb) {
        Uf.a aVar = new Uf.a();
        aVar.c = this.a.b(bb.a);
        Tn<String, In> tnA = this.b.a(bb.b);
        aVar.b = O2.c(tnA.a);
        return new C0799wb<>(aVar, Hn.a(tnA));
    }
}
