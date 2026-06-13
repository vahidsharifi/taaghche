package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0674rb implements InterfaceC0425ha<Gb, C0799wb<Uf.j, In>> {

    @NonNull
    private final C0475jb a;

    @NonNull
    private final Ob b;

    public C0674rb() {
        this(new C0475jb(), new Ob(30));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Gb a(@NonNull C0799wb<Uf.j, In> c0799wb) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0674rb(@NonNull C0475jb c0475jb, @NonNull Ob ob) {
        this.a = c0475jb;
        this.b = ob;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0799wb<Uf.j, In> b(@NonNull Gb gb) {
        int iA;
        Uf.j jVar = new Uf.j();
        C0799wb<Uf.a, In> c0799wbB = this.a.b(gb.a);
        jVar.b = c0799wbB.a;
        Tn<List<Bb>, Kn> tnA = this.b.a((List) gb.b);
        if (U2.b(tnA.a)) {
            iA = 0;
        } else {
            jVar.c = new Uf.a[tnA.a.size()];
            iA = 0;
            for (int i = 0; i < tnA.a.size(); i++) {
                C0799wb<Uf.a, In> c0799wbB2 = this.a.b(tnA.a.get(i));
                jVar.c[i] = c0799wbB2.a;
                iA += c0799wbB2.b.a();
            }
        }
        return new C0799wb<>(jVar, Hn.a(c0799wbB, tnA, new Hn(iA)));
    }
}
