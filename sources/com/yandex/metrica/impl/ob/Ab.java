package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Ab implements InterfaceC0600ob<Nb> {

    @NonNull
    private final C0824xb a;

    public Ab() {
        this(new C0824xb());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull List<C0799wb<Uf, In>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0799wb<Uf, In>> b(@NonNull Object obj) {
        Uf uf = new Uf();
        uf.b = 1;
        uf.c = new Uf.q();
        C0799wb<Uf.n, In> c0799wbB = this.a.b(((Nb) obj).b);
        uf.c.b = c0799wbB.a;
        return Collections.singletonList(new C0799wb(uf, Hn.a(c0799wbB)));
    }

    @VisibleForTesting
    public Ab(@NonNull C0824xb c0824xb) {
        this.a = c0824xb;
    }
}
