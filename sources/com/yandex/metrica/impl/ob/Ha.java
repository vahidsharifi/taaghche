package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.Ui;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Ha implements InterfaceC0425ha {
    private C0773va a = new C0773va();
    private C0823xa b = new C0823xa();
    private Ga c = new Ga();
    private Aa d = new Aa();
    private Ca e = new Ca();
    private C0574na f = new C0574na();
    private C0848ya g = new C0848ya();
    private Ja h = new Ja();
    private Ea i = new Ea();
    private C0698sa j = new C0698sa();
    private Na k = new Na();
    private Ma l = new Ma();
    private C0299ca m = new C0299ca();
    private Ka n = new Ka();
    private C0375fa o = new C0375fa();
    private C0499ka p = new C0499ka();
    private C0273ba q = new C0273ba();
    private C0524la r = new C0524la();
    private C0549ma s = new C0549ma();
    private C0450ia t = new C0450ia();
    private Ia u = new Ia();

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull Object obj) {
        C0580ng c0580ng = (C0580ng) obj;
        Ui.b bVarA = new Ui.b(this.f.a(c0580ng.l)).l(c0580ng.b).c(c0580ng.A).d(c0580ng.C).e(c0580ng.B).f(c0580ng.q).g(c0580ng.e).i(Arrays.asList(c0580ng.d)).e(Arrays.asList(c0580ng.g)).b(Arrays.asList(c0580ng.i)).c(Arrays.asList(c0580ng.h)).j(c0580ng.f).k(c0580ng.D).a(c0580ng.E).a(Arrays.asList(c0580ng.v)).g(Arrays.asList(c0580ng.j)).i(c0580ng.r).h(c0580ng.s).c(c0580ng.t).c(c0580ng.c).a(c0580ng.x);
        C0580ng.n[] nVarArr = c0580ng.p;
        ArrayList arrayList = new ArrayList(nVarArr.length);
        int i = 0;
        for (C0580ng.n nVar : nVarArr) {
            arrayList.add(this.e.a(nVar));
        }
        Ui.b bVarA2 = bVarA.j(arrayList).b(c0580ng.F).a(c0580ng.G).b(c0580ng.u).b(c0580ng.H).a(new Fi(c0580ng.K, c0580ng.L)).f(Arrays.asList(c0580ng.T)).a(this.t.a(c0580ng.k));
        if (c0580ng.m != null) {
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                C0580ng.k[] kVarArr = c0580ng.m;
                if (i >= kVarArr.length) {
                    break;
                }
                arrayList2.add(this.a.a(kVarArr[i]));
                i++;
            }
            bVarA2.d(arrayList2);
        }
        C0580ng.y yVar = c0580ng.n;
        if (yVar != null) {
            bVarA2.a(this.b.a(yVar));
        }
        C0580ng.p pVar = c0580ng.o;
        if (pVar != null) {
            bVarA2.a(this.c.a(pVar));
        }
        C0580ng.m mVar = c0580ng.I;
        if (mVar != null) {
            this.d.getClass();
            bVarA2.a(new Di(mVar.b, mVar.c));
        }
        C0580ng.l[] lVarArr = c0580ng.y;
        if (lVarArr != null) {
            bVarA2.h(this.g.a(lVarArr));
        }
        C0580ng.o oVar = c0580ng.z;
        if (oVar != null) {
            bVarA2.a(this.i.a(oVar));
        }
        C0580ng.r rVar = c0580ng.w;
        if (rVar != null) {
            bVarA2.a(this.h.a(rVar));
        }
        C0580ng.j jVar = c0580ng.J;
        if (jVar != null) {
            bVarA2.a(this.j.a(jVar));
        }
        C0580ng.v vVar = c0580ng.M;
        if (vVar != null) {
            bVarA2.a(this.k.a(vVar));
        }
        C0580ng.u uVar = c0580ng.O;
        if (uVar != null) {
            bVarA2.b(this.l.a(uVar));
        }
        C0580ng.u uVar2 = c0580ng.P;
        if (uVar2 != null) {
            bVarA2.c(this.l.a(uVar2));
        }
        C0580ng.u uVar3 = c0580ng.N;
        if (uVar3 != null) {
            bVarA2.a(this.l.a(uVar3));
        }
        C0580ng.b bVar = c0580ng.U;
        if (bVar != null) {
            bVarA2.a(this.m.a(bVar));
        }
        C0580ng.s sVar = c0580ng.Q;
        if (sVar != null) {
            bVarA2.a(this.n.a(sVar));
        }
        C0580ng.c cVar = c0580ng.R;
        if (cVar != null) {
            bVarA2.a(this.o.a(cVar));
        }
        C0580ng.f fVar = c0580ng.S;
        if (fVar != null) {
            bVarA2.a(this.p.a(fVar));
        }
        C0580ng.a aVar = c0580ng.V;
        if (aVar != null) {
            bVarA2.a(this.q.a(aVar));
        }
        C0580ng.h hVar = c0580ng.W;
        if (hVar != null) {
            bVarA2.a(this.s.a(hVar));
        }
        C0580ng.g gVar = c0580ng.X;
        if (gVar != null) {
            bVarA2.a(this.r.a(gVar));
        }
        C0580ng.q qVar = c0580ng.Y;
        if (qVar != null) {
            bVarA2.a(this.u.a(qVar));
        }
        return bVarA2.a();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object b(@NonNull Object obj) {
        Ui ui = (Ui) obj;
        C0580ng c0580ng = new C0580ng();
        c0580ng.F = ui.I;
        c0580ng.G = ui.J;
        c0580ng.m = new C0580ng.k[ui.t.size()];
        Iterator<Zc> it = ui.t.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            c0580ng.m[i2] = this.a.b(it.next());
            i2++;
        }
        String str = ui.a;
        if (str != null) {
            c0580ng.b = str;
        }
        String str2 = ui.b;
        if (str2 != null) {
            c0580ng.A = str2;
        }
        String str3 = ui.c;
        if (str3 != null) {
            c0580ng.C = str3;
        }
        String str4 = ui.d;
        if (str4 != null) {
            c0580ng.B = str4;
        }
        List<String> list = ui.k;
        if (list != null) {
            c0580ng.h = (String[]) list.toArray(new String[list.size()]);
        }
        List<String> list2 = ui.l;
        if (list2 != null) {
            c0580ng.i = (String[]) list2.toArray(new String[list2.size()]);
        }
        List<String> list3 = ui.e;
        if (list3 != null) {
            c0580ng.d = (String[]) list3.toArray(new String[list3.size()]);
        }
        List<String> list4 = ui.j;
        if (list4 != null) {
            c0580ng.g = (String[]) list4.toArray(new String[list4.size()]);
        }
        List<String> list5 = ui.m;
        if (list5 != null) {
            c0580ng.v = (String[]) list5.toArray(new String[list5.size()]);
        }
        List<String> list6 = ui.n;
        if (list6 != null) {
            c0580ng.j = (String[]) list6.toArray(new String[list6.size()]);
        }
        Map<String, List<String>> map = ui.o;
        if (map != null) {
            c0580ng.k = this.t.a((Map<String, ? extends List<String>>) map);
        }
        Hd hd = ui.u;
        if (hd != null) {
            c0580ng.n = this.b.b(hd);
        }
        Hi hi = ui.v;
        if (hi != null) {
            c0580ng.o = this.c.b(hi);
        }
        Di di = ui.C;
        if (di != null) {
            this.d.getClass();
            C0580ng.m mVar = new C0580ng.m();
            mVar.b = di.a;
            mVar.c = di.b;
            c0580ng.I = mVar;
        }
        String str5 = ui.p;
        if (str5 != null) {
            c0580ng.q = str5;
        }
        String str6 = ui.f;
        if (str6 != null) {
            c0580ng.e = str6;
        }
        String str7 = ui.g;
        if (str7 != null) {
            c0580ng.f = str7;
        }
        String str8 = ui.h;
        if (str8 != null) {
            c0580ng.D = str8;
        }
        String str9 = ui.i;
        if (str9 != null) {
            c0580ng.E = str9;
        }
        c0580ng.l = this.f.b(ui.s);
        String str10 = ui.q;
        if (str10 != null) {
            c0580ng.r = str10;
        }
        String str11 = ui.r;
        if (str11 != null) {
            c0580ng.s = str11;
        }
        c0580ng.t = ui.y;
        c0580ng.c = ui.w;
        c0580ng.x = ui.x;
        Fi fi2 = ui.G;
        c0580ng.K = fi2.a;
        c0580ng.L = fi2.b;
        List<Ei> list7 = ui.z;
        if (list7 != null) {
            C0580ng.n[] nVarArr = new C0580ng.n[list7.size()];
            Iterator<Ei> it2 = list7.iterator();
            while (it2.hasNext()) {
                nVarArr[i] = this.e.b(it2.next());
                i++;
            }
            c0580ng.p = nVarArr;
        }
        String str12 = ui.A;
        if (str12 != null) {
            c0580ng.u = str12;
        }
        List<String> list8 = ui.S;
        c0580ng.T = (String[]) list8.toArray(new String[list8.size()]);
        List<C0528le> list9 = ui.D;
        if (list9 != null) {
            c0580ng.y = this.g.b(list9);
        }
        Gi gi = ui.E;
        if (gi != null) {
            c0580ng.z = this.i.b(gi);
        }
        Xi xi = ui.B;
        if (xi != null) {
            this.h.getClass();
            C0580ng.r rVar = new C0580ng.r();
            rVar.b = xi.a;
            c0580ng.w = rVar;
        }
        c0580ng.H = ui.K;
        Ci ci = ui.F;
        if (ci != null) {
            this.j.getClass();
            C0580ng.j jVar = new C0580ng.j();
            jVar.b = ci.a;
            c0580ng.J = jVar;
        }
        C0362em c0362em = ui.L;
        if (c0362em != null) {
            c0580ng.M = this.k.b(c0362em);
        }
        Nl nl = ui.M;
        if (nl != null) {
            c0580ng.O = this.l.b(nl);
        }
        Nl nl2 = ui.N;
        if (nl2 != null) {
            c0580ng.P = this.l.b(nl2);
        }
        Nl nl3 = ui.O;
        if (nl3 != null) {
            c0580ng.N = this.l.b(nl3);
        }
        C0613p c0613p = ui.P;
        if (c0613p != null) {
            this.m.getClass();
            C0580ng.b bVar = new C0580ng.b();
            bVar.b = c0613p.a;
            bVar.c = c0613p.b;
            c0580ng.U = bVar;
        }
        Yi yi = ui.H;
        if (yi != null) {
            c0580ng.Q = this.n.b(yi);
        }
        C0706si c0706si = ui.Q;
        if (c0706si != null) {
            c0580ng.R = this.o.b(c0706si);
        }
        c0580ng.S = this.p.b(ui.R);
        C0681ri c0681ri = ui.T;
        if (c0681ri != null) {
            c0580ng.V = this.q.b(c0681ri);
        }
        G0 g0 = ui.U;
        if (g0 != null) {
            this.r.getClass();
            C0580ng.g gVar = new C0580ng.g();
            gVar.b = g0.a();
            c0580ng.X = gVar;
        }
        C0831xi c0831xi = ui.V;
        if (c0831xi != null) {
            c0580ng.W = this.s.b(c0831xi);
        }
        Ia ia = this.u;
        Wi wi = ui.W;
        ia.getClass();
        C0580ng.q qVar = new C0580ng.q();
        qVar.b = wi.a();
        c0580ng.Y = qVar;
        return c0580ng;
    }
}
