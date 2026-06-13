package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Pa;
import com.yandex.metrica.impl.ob.Ui;
import defpackage.ah0;
import defpackage.p12;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class Ti {
    private final Di A;
    private final List<C0528le> B;
    private final Gi C;
    private final Ci D;
    private final Fi E;
    private final Yi F;
    private final long G;
    private final long H;
    private final boolean I;
    private final C0362em J;
    private final Nl K;
    private final Nl L;
    private final Nl M;
    private final C0613p N;
    private final C0706si O;
    private final C0248ab P;
    private final List<String> Q;
    private final C0681ri R;
    private final C0831xi S;
    private final Wi T;
    private final String U;
    private final String V;
    private final Ui W;
    private final String a;
    private final String b;
    private final List<String> c;
    private final List<String> d;
    private final List<String> e;
    private final List<String> f;
    private final List<String> g;
    private final List<String> h;
    private final Map<String, List<String>> i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final C0781vi q;
    private final List<Zc> r;
    private final Hd s;
    private final Hi t;
    private final long u;
    private final boolean v;
    private final boolean w;
    private final List<Ei> x;
    private final String y;
    private final Xi z;

    public static final class a {
        private String a;
        private String b;
        private final Ui.b c;

        public a(Ui.b bVar) {
            this.c = bVar;
        }

        public final a a(List<String> list) {
            this.c.m = list;
            return this;
        }

        public final a b(List<String> list) {
            this.c.l = list;
            return this;
        }

        public final a c(String str) {
            this.a = str;
            return this;
        }

        public final a d(String str) {
            this.c.c = str;
            return this;
        }

        public final a e(String str) {
            this.b = str;
            return this;
        }

        public final a f(List<String> list) {
            this.c.S = list;
            return this;
        }

        public final a g(List<String> list) {
            this.c.n = list;
            return this;
        }

        public final a h(String str) {
            this.c.r = str;
            return this;
        }

        public final a i(List<String> list) {
            this.c.e = list;
            return this;
        }

        public final a j(String str) {
            this.c.g = str;
            return this;
        }

        public final a k(String str) {
            this.c.h = str;
            return this;
        }

        public final a l(String str) {
            this.c.a = str;
            return this;
        }

        public final a c(List<String> list) {
            this.c.k = list;
            return this;
        }

        public final a e(List<String> list) {
            this.c.j = list;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final a a(Map<String, ? extends List<String>> map) {
            this.c.o = map;
            return this;
        }

        public final a b(long j) {
            this.c.b(j);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final a d(List<? extends Zc> list) {
            this.c.t = list;
            return this;
        }

        public final a f(String str) {
            this.c.p = str;
            return this;
        }

        public final a g(String str) {
            this.c.f = str;
            return this;
        }

        public final a h(List<? extends C0528le> list) {
            this.c.h((List<C0528le>) list);
            return this;
        }

        public final a i(String str) {
            this.c.q = str;
            return this;
        }

        public final a j(List<? extends Ei> list) {
            this.c.j((List<Ei>) list);
            return this;
        }

        public final a b(boolean z) {
            this.c.G = z;
            return this;
        }

        public final a c(long j) {
            this.c.w = j;
            return this;
        }

        public final a a(String str) {
            this.c.i = str;
            return this;
        }

        public final a b(String str) {
            this.c.b(str);
            return this;
        }

        public final a c(boolean z) {
            this.c.y = z;
            return this;
        }

        public final a a(Hd hd) {
            this.c.K = hd;
            return this;
        }

        public final a b(Nl nl) {
            this.c.M = nl;
            return this;
        }

        public final a c(Nl nl) {
            this.c.N = nl;
            return this;
        }

        public final a a(Hi hi) {
            this.c.u = hi;
            return this;
        }

        public final a a(long j) {
            this.c.a(j);
            return this;
        }

        public final a a(boolean z) {
            this.c.x = z;
            return this;
        }

        public final a a(Xi xi) {
            this.c.D = xi;
            return this;
        }

        public final a a(Di di) {
            this.c.v = di;
            return this;
        }

        public final a a(Gi gi) {
            this.c.a(gi);
            return this;
        }

        public final a a(Ci ci) {
            this.c.a(ci);
            return this;
        }

        public final a a(Fi fi2) {
            this.c.I = fi2;
            return this;
        }

        public final a a(Yi yi) {
            this.c.J = yi;
            return this;
        }

        public final a a(C0362em c0362em) {
            this.c.L = c0362em;
            return this;
        }

        public final a a(Nl nl) {
            this.c.O = nl;
            return this;
        }

        public final a a(C0613p c0613p) {
            this.c.P = c0613p;
            return this;
        }

        public final a a(C0706si c0706si) {
            this.c.Q = c0706si;
            return this;
        }

        public final a a(C0248ab c0248ab) {
            this.c.R = c0248ab;
            return this;
        }

        public final a a(C0681ri c0681ri) {
            this.c.T = c0681ri;
            return this;
        }

        public final a a(G0 g0) {
            this.c.U = g0;
            return this;
        }

        public final a a(C0831xi c0831xi) {
            this.c.V = c0831xi;
            return this;
        }

        public final a a(Wi wi) {
            this.c.a(wi);
            return this;
        }

        public final Ti a() {
            String str = this.a;
            String str2 = this.b;
            Ui uiA = this.c.a();
            defpackage.kb.e(uiA, "modelBuilder.build()");
            return new Ti(str, str2, uiA, null);
        }
    }

    public static final class b {
        private final T9 a;
        private final I8 b;

        @VisibleForTesting
        public b(T9 t9, I8 i8) {
            this.a = t9;
            this.b = i8;
        }

        public final Ti a() {
            String strA = this.b.a();
            String strB = this.b.b();
            Object objB = this.a.b();
            defpackage.kb.e(objB, "modelStorage.read()");
            return new Ti(strA, strB, (Ui) objB, null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(Context context) {
            T9 t9A = Pa.b.a(Ui.class).a(context);
            defpackage.kb.e(t9A, "StorageFactory.Provider.…ass.java).create(context)");
            P0 p0I = P0.i();
            defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
            this(t9A, p0I.y().a());
        }

        public final void a(Ti ti) {
            this.b.a(ti.i());
            this.b.b(ti.k());
            this.a.a(ti.W);
        }
    }

    private Ti(String str, String str2, Ui ui) {
        this.U = str;
        this.V = str2;
        this.W = ui;
        this.a = ui.a;
        this.b = ui.c;
        this.c = ui.e;
        this.d = ui.j;
        this.e = ui.k;
        this.f = ui.l;
        this.g = ui.m;
        this.h = ui.n;
        this.i = ui.o;
        this.j = ui.f;
        this.k = ui.g;
        this.l = ui.h;
        this.m = ui.i;
        this.n = ui.p;
        this.o = ui.q;
        this.p = ui.r;
        C0781vi c0781vi = ui.s;
        defpackage.kb.e(c0781vi, "startupStateModel.collectingFlags");
        this.q = c0781vi;
        List<Zc> list = ui.t;
        defpackage.kb.e(list, "startupStateModel.locationCollectionConfigs");
        this.r = list;
        this.s = ui.u;
        this.t = ui.v;
        this.u = ui.w;
        this.v = ui.x;
        this.w = ui.y;
        this.x = ui.z;
        this.y = ui.A;
        this.z = ui.B;
        this.A = ui.C;
        this.B = ui.D;
        this.C = ui.E;
        this.D = ui.F;
        Fi fi2 = ui.G;
        defpackage.kb.e(fi2, "startupStateModel.retryPolicyConfig");
        this.E = fi2;
        this.F = ui.H;
        this.G = ui.I;
        this.H = ui.J;
        this.I = ui.K;
        this.J = ui.L;
        this.K = ui.M;
        this.L = ui.N;
        this.M = ui.O;
        this.N = ui.P;
        this.O = ui.Q;
        C0248ab c0248ab = ui.R;
        defpackage.kb.e(c0248ab, "startupStateModel.diagnosticsConfigsHolder");
        this.P = c0248ab;
        List<String> list2 = ui.S;
        defpackage.kb.e(list2, "startupStateModel.mediascopeApiKeys");
        this.Q = list2;
        this.R = ui.T;
        defpackage.kb.e(ui.U, "startupStateModel.easyCollectingConfig");
        this.S = ui.V;
        Wi wi = ui.W;
        defpackage.kb.e(wi, "startupStateModel.startupUpdateConfig");
        this.T = wi;
    }

    public final List<String> A() {
        return this.h;
    }

    public final long B() {
        return this.G;
    }

    public final long C() {
        return this.u;
    }

    public final boolean D() {
        return this.I;
    }

    public final List<C0528le> E() {
        return this.B;
    }

    public final Di F() {
        return this.A;
    }

    public final String G() {
        return this.k;
    }

    public final List<String> H() {
        return this.c;
    }

    public final List<Ei> I() {
        return this.x;
    }

    public final Fi J() {
        return this.E;
    }

    public final Gi K() {
        return this.C;
    }

    public final String L() {
        return this.l;
    }

    public final Hi M() {
        return this.t;
    }

    public final boolean N() {
        return this.w;
    }

    public final Wi O() {
        return this.T;
    }

    public final Xi P() {
        return this.z;
    }

    public final Yi Q() {
        return this.F;
    }

    public final Nl R() {
        return this.M;
    }

    public final Nl S() {
        return this.K;
    }

    public final C0362em T() {
        return this.J;
    }

    public final Nl U() {
        return this.L;
    }

    public final String V() {
        return this.a;
    }

    public final Hd W() {
        return this.s;
    }

    public final C0681ri b() {
        return this.R;
    }

    public final C0613p c() {
        return this.N;
    }

    public final C0706si d() {
        return this.O;
    }

    public final String e() {
        return this.m;
    }

    public final C0781vi f() {
        return this.q;
    }

    public final String g() {
        return this.y;
    }

    public final Map<String, List<String>> h() {
        return this.i;
    }

    public final String i() {
        return this.U;
    }

    public final String j() {
        return this.b;
    }

    public final String k() {
        return this.V;
    }

    public final List<String> l() {
        return this.g;
    }

    public final C0248ab m() {
        return this.P;
    }

    public final C0831xi n() {
        return this.S;
    }

    public final String o() {
        return this.n;
    }

    public final long p() {
        return this.H;
    }

    public final String q() {
        return this.j;
    }

    public final boolean r() {
        return this.v;
    }

    public final List<String> s() {
        return this.f;
    }

    public final List<String> t() {
        return this.e;
    }

    public String toString() {
        StringBuilder sbA = p12.a("StartupState(deviceId=");
        sbA.append(this.U);
        sbA.append(", deviceIdHash=");
        sbA.append(this.V);
        sbA.append(", startupStateModel=");
        sbA.append(this.W);
        sbA.append(')');
        return sbA.toString();
    }

    public final Ci u() {
        return this.D;
    }

    public final String v() {
        return this.p;
    }

    public final String w() {
        return this.o;
    }

    public final List<Zc> x() {
        return this.r;
    }

    public final List<String> y() {
        return this.d;
    }

    public final List<String> z() {
        return this.Q;
    }

    public final a a() {
        C0781vi c0781vi = this.W.s;
        defpackage.kb.e(c0781vi, "startupStateModel.collectingFlags");
        Ui.b bVarA = this.W.a(c0781vi);
        defpackage.kb.e(bVarA, "startupStateModel.buildUpon(collectingFlags)");
        return new a(bVarA).c(this.U).e(this.V);
    }

    public /* synthetic */ Ti(String str, String str2, Ui ui, ah0 ah0Var) {
        this(str, str2, ui);
    }
}
