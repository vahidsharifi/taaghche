package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0525lb implements InterfaceC0425ha<Db, C0799wb<Uf.c, In>> {

    @NonNull
    private final C0699sb a;

    @NonNull
    private final C0575nb b;

    @NonNull
    private final C0674rb c;

    @NonNull
    private final C0774vb d;

    public C0525lb() {
        this(new C0699sb(), new C0575nb(), new C0674rb(), new C0774vb());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Db a(@NonNull C0799wb<Uf.c, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0525lb(@NonNull C0699sb c0699sb, @NonNull C0575nb c0575nb, @NonNull C0674rb c0674rb, @NonNull C0774vb c0774vb) {
        this.a = c0699sb;
        this.b = c0575nb;
        this.c = c0674rb;
        this.d = c0774vb;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.c, In> b(@NonNull Db db) {
        C0799wb<Uf.m, In> c0799wbB;
        Uf.c cVar = new Uf.c();
        C0799wb<Uf.k, In> c0799wbB2 = this.a.b(db.a);
        cVar.b = c0799wbB2.a;
        cVar.d = this.b.b(db.b);
        C0799wb<Uf.j, In> c0799wbB3 = this.c.b(db.c);
        cVar.e = c0799wbB3.a;
        Jb jb = db.d;
        if (jb != null) {
            c0799wbB = this.d.b(jb);
            cVar.c = c0799wbB.a;
        } else {
            c0799wbB = null;
        }
        return new C0799wb<>(cVar, Hn.a(c0799wbB2, c0799wbB3, c0799wbB));
    }
}
