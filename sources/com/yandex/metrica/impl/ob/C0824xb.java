package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0824xb implements InterfaceC0425ha<Kb, C0799wb<Uf.n, In>> {

    @NonNull
    private final C0650qb a;

    @NonNull
    private final C0550mb b;

    @NonNull
    private final Xn c;

    @NonNull
    private final Xn d;

    public C0824xb() {
        this(new C0650qb(), new C0550mb(), new Xn(100), new Xn(1000));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Kb a(@NonNull C0799wb<Uf.n, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0824xb(@NonNull C0650qb c0650qb, @NonNull C0550mb c0550mb, @NonNull Xn xn, @NonNull Xn xn2) {
        this.a = c0650qb;
        this.b = c0550mb;
        this.c = xn;
        this.d = xn2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.n, In> b(@NonNull Kb kb) {
        C0799wb<Uf.d, In> c0799wbB;
        Uf.n nVar = new Uf.n();
        Tn<String, In> tnA = this.c.a(kb.a);
        nVar.b = O2.c(tnA.a);
        List<String> list = kb.b;
        C0799wb<Uf.i, In> c0799wbB2 = null;
        if (list != null) {
            c0799wbB = this.b.b(list);
            nVar.c = c0799wbB.a;
        } else {
            c0799wbB = null;
        }
        Tn<String, In> tnA2 = this.d.a(kb.c);
        nVar.d = O2.c(tnA2.a);
        Map<String, String> map = kb.d;
        if (map != null) {
            c0799wbB2 = this.a.b(map);
            nVar.e = c0799wbB2.a;
        }
        return new C0799wb<>(nVar, Hn.a(tnA, c0799wbB, tnA2, c0799wbB2));
    }
}
