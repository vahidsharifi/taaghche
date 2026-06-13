package com.webengage.sdk.android.utils.htmlspanner.n;

import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final com.webengage.sdk.android.utils.htmlspanner.a a;
    private final e b;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c c;
    private final d d;
    private final c e;
    private final Integer f;
    private final Integer g;
    private final Integer h;
    private final b i;
    private final EnumC0112a j;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c k;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c l;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c m;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c n;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c o;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c p;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c q;
    private final f r;

    /* JADX INFO: renamed from: com.webengage.sdk.android.utils.htmlspanner.n.a$a, reason: collision with other inner class name */
    public enum EnumC0112a {
        SOLID,
        DASHED,
        DOTTED,
        DOUBLE
    }

    public enum b {
        BLOCK,
        INLINE
    }

    public enum c {
        NORMAL,
        ITALIC
    }

    public enum d {
        NORMAL,
        BOLD
    }

    public enum e {
        LEFT,
        CENTER,
        RIGHT
    }

    public enum f {
        UNDERLINE,
        LINETHROUGH
    }

    public a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.i = null;
        this.n = null;
        this.l = null;
        this.m = null;
        this.o = null;
        this.p = null;
        this.h = null;
        this.j = null;
        this.k = null;
        this.q = null;
        this.r = null;
    }

    public a(com.webengage.sdk.android.utils.htmlspanner.a aVar, e eVar, com.webengage.sdk.android.utils.htmlspanner.n.c cVar, d dVar, c cVar2, Integer num, Integer num2, b bVar, com.webengage.sdk.android.utils.htmlspanner.n.c cVar3, com.webengage.sdk.android.utils.htmlspanner.n.c cVar4, com.webengage.sdk.android.utils.htmlspanner.n.c cVar5, com.webengage.sdk.android.utils.htmlspanner.n.c cVar6, com.webengage.sdk.android.utils.htmlspanner.n.c cVar7, Integer num3, EnumC0112a enumC0112a, com.webengage.sdk.android.utils.htmlspanner.n.c cVar8, com.webengage.sdk.android.utils.htmlspanner.n.c cVar9, f fVar) {
        this.a = aVar;
        this.b = eVar;
        this.c = cVar;
        this.d = dVar;
        this.e = cVar2;
        this.f = num;
        this.g = num2;
        this.i = bVar;
        this.n = cVar4;
        this.l = cVar7;
        this.m = cVar3;
        this.o = cVar5;
        this.p = cVar6;
        this.h = num3;
        this.k = cVar8;
        this.j = enumC0112a;
        this.q = cVar9;
        this.r = fVar;
    }

    public a a(com.webengage.sdk.android.utils.htmlspanner.a aVar) {
        return new a(aVar, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a a(EnumC0112a enumC0112a) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, enumC0112a, this.k, this.q, this.r);
    }

    public a a(b bVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, bVar, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a a(c cVar) {
        return new a(this.a, this.b, this.c, this.d, cVar, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a a(d dVar) {
        return new a(this.a, this.b, this.c, dVar, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a a(e eVar) {
        return new a(this.a, eVar, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a a(f fVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, fVar);
    }

    public a a(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, cVar, this.q, this.r);
    }

    public a a(Integer num) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, num, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public Integer a() {
        return this.g;
    }

    public a b(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, cVar, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a b(Integer num) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, num, this.j, this.k, this.q, this.r);
    }

    public Integer b() {
        return this.h;
    }

    public EnumC0112a c() {
        return this.j;
    }

    public a c(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, cVar, this.r);
    }

    public a c(Integer num) {
        return new a(this.a, this.b, this.c, this.d, this.e, num, this.g, this.i, this.m, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a d(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, cVar, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c d() {
        return this.k;
    }

    public a e(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, cVar, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public Integer e() {
        return this.f;
    }

    public b f() {
        return this.i;
    }

    public a f(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, cVar, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public com.webengage.sdk.android.utils.htmlspanner.a g() {
        return this.a;
    }

    public a g(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, cVar, this.n, this.o, this.p, this.l, this.h, this.j, this.k, this.q, this.r);
    }

    public a h(com.webengage.sdk.android.utils.htmlspanner.n.c cVar) {
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.i, this.m, this.n, this.o, this.p, cVar, this.h, this.j, this.k, this.q, this.r);
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c h() {
        return this.c;
    }

    public c i() {
        return this.e;
    }

    public d j() {
        return this.d;
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c k() {
        return this.q;
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c l() {
        return this.n;
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c m() {
        return this.o;
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c n() {
        return this.m;
    }

    public e o() {
        return this.b;
    }

    public f p() {
        return this.r;
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.c q() {
        return this.l;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (this.a != null) {
            StringBuilder sbA = p12.a("  font-family: ");
            sbA.append(this.a.e());
            sbA.append("\n");
            sb.append(sbA.toString());
        }
        if (this.b != null) {
            StringBuilder sbA2 = p12.a("  text-alignment: ");
            sbA2.append(this.b);
            sbA2.append("\n");
            sb.append(sbA2.toString());
        }
        if (this.c != null) {
            StringBuilder sbA3 = p12.a("  font-size: ");
            sbA3.append(this.c);
            sbA3.append("\n");
            sb.append(sbA3.toString());
        }
        if (this.d != null) {
            StringBuilder sbA4 = p12.a("  font-weight: ");
            sbA4.append(this.d);
            sbA4.append("\n");
            sb.append(sbA4.toString());
        }
        if (this.e != null) {
            StringBuilder sbA5 = p12.a("  font-style: ");
            sbA5.append(this.e);
            sbA5.append("\n");
            sb.append(sbA5.toString());
        }
        if (this.f != null) {
            StringBuilder sbA6 = p12.a("  color: ");
            sbA6.append(this.f);
            sbA6.append("\n");
            sb.append(sbA6.toString());
        }
        if (this.g != null) {
            StringBuilder sbA7 = p12.a("  background-color: ");
            sbA7.append(this.g);
            sbA7.append("\n");
            sb.append(sbA7.toString());
        }
        if (this.i != null) {
            StringBuilder sbA8 = p12.a("  display: ");
            sbA8.append(this.i);
            sbA8.append("\n");
            sb.append(sbA8.toString());
        }
        if (this.m != null) {
            StringBuilder sbA9 = p12.a("  margin-top: ");
            sbA9.append(this.m);
            sbA9.append("\n");
            sb.append(sbA9.toString());
        }
        if (this.n != null) {
            StringBuilder sbA10 = p12.a("  margin-bottom: ");
            sbA10.append(this.n);
            sbA10.append("\n");
            sb.append(sbA10.toString());
        }
        if (this.o != null) {
            StringBuilder sbA11 = p12.a("  margin-left: ");
            sbA11.append(this.o);
            sbA11.append("\n");
            sb.append(sbA11.toString());
        }
        if (this.p != null) {
            StringBuilder sbA12 = p12.a("  margin-right: ");
            sbA12.append(this.p);
            sbA12.append("\n");
            sb.append(sbA12.toString());
        }
        if (this.l != null) {
            StringBuilder sbA13 = p12.a("  text-indent: ");
            sbA13.append(this.l);
            sbA13.append("\n");
            sb.append(sbA13.toString());
        }
        if (this.j != null) {
            StringBuilder sbA14 = p12.a("  border-style: ");
            sbA14.append(this.j);
            sbA14.append("\n");
            sb.append(sbA14.toString());
        }
        if (this.h != null) {
            StringBuilder sbA15 = p12.a("  border-color: ");
            sbA15.append(this.h);
            sbA15.append("\n");
            sb.append(sbA15.toString());
        }
        if (this.k != null) {
            StringBuilder sbA16 = p12.a("  border-style: ");
            sbA16.append(this.k);
            sbA16.append("\n");
            sb.append(sbA16.toString());
        }
        sb.append("}\n");
        return sb.toString();
    }
}
