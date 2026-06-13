package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0774vb implements InterfaceC0425ha<Jb, C0799wb<Uf.m, In>> {

    @NonNull
    private final C0824xb a;

    @NonNull
    private final Xn b;

    @NonNull
    private final Xn c;

    public C0774vb() {
        this(new C0824xb(), new Xn(100), new Xn(2048));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Jb a(@NonNull C0799wb<Uf.m, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0774vb(@NonNull C0824xb c0824xb, @NonNull Xn xn, @NonNull Xn xn2) {
        this.a = c0824xb;
        this.b = xn;
        this.c = xn2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.m, In> b(@NonNull Jb jb) {
        C0799wb<Uf.n, In> c0799wbB;
        Uf.m mVar = new Uf.m();
        Tn<String, In> tnA = this.b.a(jb.a);
        mVar.b = O2.c(tnA.a);
        Tn<String, In> tnA2 = this.c.a(jb.b);
        mVar.c = O2.c(tnA2.a);
        Kb kb = jb.c;
        if (kb != null) {
            c0799wbB = this.a.b(kb);
            mVar.d = c0799wbB.a;
        } else {
            c0799wbB = null;
        }
        return new C0799wb<>(mVar, Hn.a(tnA, tnA2, c0799wbB));
    }
}
