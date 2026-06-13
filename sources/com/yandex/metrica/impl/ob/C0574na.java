package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.C0781vi;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0574na implements InterfaceC0425ha {

    @NonNull
    private final Z1 a;

    public C0574na() {
        this(new Pi());
    }

    @VisibleForTesting
    public C0574na(@NonNull Z1 z1) {
        this.a = z1;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.i b(@NonNull C0781vi c0781vi) {
        C0580ng.i iVar = new C0580ng.i();
        iVar.e = c0781vi.d;
        iVar.d = c0781vi.c;
        iVar.c = c0781vi.b;
        iVar.b = c0781vi.a;
        iVar.k = c0781vi.e;
        iVar.l = c0781vi.f;
        iVar.f = c0781vi.o;
        iVar.i = c0781vi.s;
        iVar.j = c0781vi.t;
        iVar.t = c0781vi.p;
        iVar.g = c0781vi.q;
        iVar.o = c0781vi.i;
        iVar.h = c0781vi.r;
        iVar.n = c0781vi.h;
        iVar.m = c0781vi.g;
        iVar.p = c0781vi.j;
        iVar.q = c0781vi.k;
        iVar.r = c0781vi.m;
        iVar.w = c0781vi.n;
        iVar.s = c0781vi.l;
        iVar.u = c0781vi.u;
        iVar.v = c0781vi.v;
        iVar.x = c0781vi.w;
        iVar.y = c0781vi.x;
        iVar.z = this.a.a(c0781vi.y);
        return iVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0781vi a(@NonNull C0580ng.i iVar) {
        return new C0781vi(new C0781vi.a().d(iVar.b).p(iVar.j).c(iVar.i).q(iVar.t).x(iVar.h).w(iVar.g).g(iVar.f).f(iVar.e).o(iVar.k).j(iVar.l).n(iVar.d).m(iVar.c).v(iVar.o).k(iVar.n).l(iVar.m).h(iVar.p).t(iVar.q).s(iVar.r).u(iVar.w).r(iVar.s).a(iVar.u).b(iVar.v).i(iVar.x).e(iVar.y).a(this.a.a(iVar.z)));
    }
}
