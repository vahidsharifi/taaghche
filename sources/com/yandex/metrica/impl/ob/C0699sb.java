package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0699sb implements InterfaceC0425ha<Hb, C0799wb<Uf.k, In>> {

    @NonNull
    private final C0650qb a;

    @NonNull
    private final C0674rb b;

    @NonNull
    private final C0550mb c;

    @NonNull
    private final C0724tb d;

    @NonNull
    private final Xn e;

    @NonNull
    private final Xn f;

    public C0699sb() {
        this(new C0650qb(), new C0674rb(), new C0550mb(), new C0724tb(), new Xn(100), new Xn(1000));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Hb a(@NonNull C0799wb<Uf.k, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0699sb(@NonNull C0650qb c0650qb, @NonNull C0674rb c0674rb, @NonNull C0550mb c0550mb, @NonNull C0724tb c0724tb, @NonNull Xn xn, @NonNull Xn xn2) {
        this.a = c0650qb;
        this.b = c0674rb;
        this.c = c0550mb;
        this.d = c0724tb;
        this.e = xn;
        this.f = xn2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.k, In> b(@NonNull Hb hb) {
        C0799wb<Uf.d, In> c0799wbB;
        C0799wb<Uf.i, In> c0799wbB2;
        C0799wb<Uf.j, In> c0799wbB3;
        C0799wb<Uf.j, In> c0799wbB4;
        Uf.k kVar = new Uf.k();
        Tn<String, In> tnA = this.e.a(hb.a);
        kVar.b = O2.c(tnA.a);
        Tn<String, In> tnA2 = this.f.a(hb.b);
        kVar.c = O2.c(tnA2.a);
        List<String> list = hb.c;
        C0799wb<Uf.l[], In> c0799wbB5 = null;
        if (list != null) {
            c0799wbB = this.c.b(list);
            kVar.d = c0799wbB.a;
        } else {
            c0799wbB = null;
        }
        Map<String, String> map = hb.d;
        if (map != null) {
            c0799wbB2 = this.a.b(map);
            kVar.e = c0799wbB2.a;
        } else {
            c0799wbB2 = null;
        }
        Gb gb = hb.e;
        if (gb != null) {
            c0799wbB3 = this.b.b(gb);
            kVar.f = c0799wbB3.a;
        } else {
            c0799wbB3 = null;
        }
        Gb gb2 = hb.f;
        if (gb2 != null) {
            c0799wbB4 = this.b.b(gb2);
            kVar.g = c0799wbB4.a;
        } else {
            c0799wbB4 = null;
        }
        List<String> list2 = hb.g;
        if (list2 != null) {
            c0799wbB5 = this.d.b(list2);
            kVar.h = c0799wbB5.a;
        }
        return new C0799wb<>(kVar, Hn.a(tnA, tnA2, c0799wbB, c0799wbB2, c0799wbB3, c0799wbB4, c0799wbB5));
    }
}
