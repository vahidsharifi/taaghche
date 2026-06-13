package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0500kb implements InterfaceC0600ob<Cb> {

    @NonNull
    private final C0525lb a;

    public C0500kb() {
        this(new C0525lb());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull List<C0799wb<Uf, In>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0799wb<Uf, In>> b(@NonNull Object obj) {
        Cb cb = (Cb) obj;
        Uf uf = new Uf();
        uf.f = new Uf.b();
        C0799wb<Uf.c, In> c0799wbB = this.a.b(cb.c);
        uf.f.b = c0799wbB.a;
        uf.b = cb.b;
        return Collections.singletonList(new C0799wb(uf, Hn.a(c0799wbB)));
    }

    @VisibleForTesting
    public C0500kb(@NonNull C0525lb c0525lb) {
        this.a = c0525lb;
    }
}
