package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0879zb implements InterfaceC0600ob<Mb> {

    @NonNull
    private final C0699sb a;

    @NonNull
    private final C0774vb b;

    public C0879zb() {
        this(new C0699sb(), new C0774vb());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull List<C0799wb<Uf, In>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0799wb<Uf, In>> b(@NonNull Object obj) {
        C0799wb<Uf.m, In> c0799wbB;
        Mb mb = (Mb) obj;
        Uf uf = new Uf();
        uf.b = 3;
        uf.e = new Uf.p();
        C0799wb<Uf.k, In> c0799wbB2 = this.a.b(mb.b);
        uf.e.b = c0799wbB2.a;
        Jb jb = mb.c;
        if (jb != null) {
            c0799wbB = this.b.b(jb);
            uf.e.c = c0799wbB.a;
        } else {
            c0799wbB = null;
        }
        return Collections.singletonList(new C0799wb(uf, Hn.a(c0799wbB2, c0799wbB)));
    }

    @VisibleForTesting
    public C0879zb(@NonNull C0699sb c0699sb, @NonNull C0774vb c0774vb) {
        this.a = c0699sb;
        this.b = c0774vb;
    }
}
