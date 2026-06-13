package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Uf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0625pb implements InterfaceC0600ob<Eb> {

    @NonNull
    private final C0650qb a;

    @NonNull
    private final C0525lb b;

    @NonNull
    private final Xn c;

    @NonNull
    private final C0749ub d;

    public C0625pb() {
        this(new C0650qb(), new C0525lb(), new Xn(100), new C0749ub());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull List<C0799wb<Uf, In>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public List<C0799wb<Uf, In>> b(@NonNull Object obj) {
        C0799wb<Uf.i, In> c0799wbB;
        Eb eb = (Eb) obj;
        Uf uf = new Uf();
        uf.b = eb.b;
        uf.g = new Uf.h();
        Fb fb = eb.c;
        Uf.f fVar = new Uf.f();
        fVar.b = O2.c(fb.a);
        Tn<String, In> tnA = this.c.a(fb.b);
        fVar.c = O2.c(tnA.a);
        fVar.f = fb.c.size();
        Map<String, String> map = fb.d;
        if (map != null) {
            c0799wbB = this.a.b(map);
            fVar.d = c0799wbB.a;
        } else {
            c0799wbB = null;
        }
        uf.g.b = fVar;
        In inA = Hn.a(tnA, c0799wbB);
        List<Db> list = fb.c;
        ArrayList arrayList = new ArrayList();
        this.d.getClass();
        int iA = uf.b != new Uf().b ? C0262b.a(1, uf.b) + 0 : 0;
        Uf.q qVar = uf.c;
        if (qVar != null) {
            iA += C0262b.a(2, qVar);
        }
        Uf.o oVar = uf.d;
        if (oVar != null) {
            iA += C0262b.a(3, oVar);
        }
        Uf.p pVar = uf.e;
        int i = 4;
        if (pVar != null) {
            iA += C0262b.a(4, pVar);
        }
        Uf.b bVar = uf.f;
        if (bVar != null) {
            iA += C0262b.a(5, bVar);
        }
        Uf.h hVar = uf.g;
        if (hVar != null) {
            iA += C0262b.a(6, hVar);
        }
        ArrayList arrayList2 = new ArrayList();
        Uf ufA = a(uf);
        In inA2 = inA;
        int i2 = iA;
        int i3 = 0;
        while (i3 < list.size()) {
            Db db = list.get(i3);
            Uf.g gVar = new Uf.g();
            gVar.b = i3;
            C0799wb<Uf.c, In> c0799wbB2 = this.b.b(db);
            gVar.c = c0799wbB2.a;
            this.d.getClass();
            int iC = C0262b.c(i);
            int iA2 = C0262b.a(gVar);
            int iB = iC + iA2 + ((iA2 & (-128)) == 0 ? 0 : C0262b.b(iA2));
            if (arrayList2.size() != 0 && i2 + iB > 204800) {
                ufA.g.b.e = (Uf.g[]) arrayList2.toArray(new Uf.g[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new C0799wb(ufA, inA2));
                inA2 = inA;
                i2 = iA;
                ufA = a(uf);
                arrayList2 = arrayList3;
            }
            arrayList2.add(gVar);
            inA2 = Hn.a(inA2, c0799wbB2);
            i2 += iB;
            i3++;
            i = 4;
        }
        ufA.g.b.e = (Uf.g[]) arrayList2.toArray(new Uf.g[arrayList2.size()]);
        arrayList.add(new C0799wb(ufA, inA2));
        return arrayList;
    }

    @VisibleForTesting
    public C0625pb(@NonNull C0650qb c0650qb, @NonNull C0525lb c0525lb, @NonNull Xn xn, @NonNull C0749ub c0749ub) {
        this.a = c0650qb;
        this.b = c0525lb;
        this.c = xn;
        this.d = c0749ub;
    }

    private Uf a(@NonNull Uf uf) {
        Uf uf2 = new Uf();
        uf2.b = uf.b;
        Uf.h hVar = new Uf.h();
        uf2.g = hVar;
        hVar.b = new Uf.f();
        Uf.f fVar = uf2.g.b;
        Uf.f fVar2 = uf.g.b;
        fVar.c = fVar2.c;
        fVar.b = fVar2.b;
        fVar.f = fVar2.f;
        fVar.d = fVar2.d;
        return uf2;
    }
}
