package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0849yb implements InterfaceC0600ob<Lb> {

    @NonNull
    private final C0824xb a;

    @NonNull
    private final C0699sb b;

    public C0849yb() {
        this(new C0824xb(), new C0699sb());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull List<C0799wb<Uf, In>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0799wb<Uf, In>> b(@NonNull Object obj) {
        Lb lb = (Lb) obj;
        Uf uf = new Uf();
        uf.b = 2;
        uf.d = new Uf.o();
        C0799wb<Uf.n, In> c0799wbB = this.a.b(lb.c);
        uf.d.c = c0799wbB.a;
        C0799wb<Uf.k, In> c0799wbB2 = this.b.b(lb.b);
        uf.d.b = c0799wbB2.a;
        return Collections.singletonList(new C0799wb(uf, Hn.a(c0799wbB, c0799wbB2)));
    }

    @VisibleForTesting
    public C0849yb(@NonNull C0824xb c0824xb, @NonNull C0699sb c0699sb) {
        this.a = c0824xb;
        this.b = c0699sb;
    }
}
