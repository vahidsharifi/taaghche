package defpackage;

import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class w8 {
    public final c72 a;
    public final cq1<ip> b;
    public final cq1<u10> c;
    public final cq1<la0> d;
    public final cq1<p91> e;
    public final cq1<ge1> f;
    public final cq1<ms1> g;
    public final cq1<vc2> h;
    public final cq1<vf2> i;
    public final cq1<ek2> j;
    public final cq1<pw1> k;
    public final cq1<rn2> l;
    public final cq1<my2> m;
    public final cq1<qi3> n;
    public cq1<wm3> o;
    public cq1<pr1> p;
    public cq1<ua3> q;
    public cq1<ll1> r;
    public cq1<ph1> s;
    public cq1<nq2> t;
    public cq1<jh> u;
    public cq1<jl2> v;
    public cq1<a33> w;
    public cq1<os2> x;

    public w8(c72 c72Var, cq1<ip> cq1Var, cq1<u10> cq1Var2, cq1<la0> cq1Var3, cq1<p91> cq1Var4, cq1<ge1> cq1Var5, cq1<ms1> cq1Var6, cq1<vc2> cq1Var7, cq1<vf2> cq1Var8, cq1<ek2> cq1Var9, cq1<pw1> cq1Var10, cq1<rn2> cq1Var11, cq1<my2> cq1Var12, cq1<qi3> cq1Var13, cq1<wm3> cq1Var14, cq1<pr1> cq1Var15, cq1<ua3> cq1Var16, cq1<ll1> cq1Var17, cq1<ph1> cq1Var18, cq1<nq2> cq1Var19, cq1<jh> cq1Var20, cq1<jl2> cq1Var21, cq1<a33> cq1Var22, cq1<os2> cq1Var23) {
        kb.f(c72Var, "interceptor");
        kb.f(cq1Var, "bookService");
        kb.f(cq1Var2, "checkInService");
        kb.f(cq1Var3, "coreService");
        kb.f(cq1Var4, "highlightService");
        kb.f(cq1Var5, "hotPhraseService");
        kb.f(cq1Var6, "libraryService");
        kb.f(cq1Var7, "orderService");
        kb.f(cq1Var8, "payService");
        kb.f(cq1Var9, "postService");
        kb.f(cq1Var10, "loginService");
        kb.f(cq1Var11, "quoteService");
        kb.f(cq1Var12, "reviewService");
        kb.f(cq1Var13, "taaghcheService");
        kb.f(cq1Var14, "traceService");
        kb.f(cq1Var15, "libraryCategoryService");
        kb.f(cq1Var16, "shelfService");
        kb.f(cq1Var17, "invitationService");
        kb.f(cq1Var18, "inAppPurchaseService");
        kb.f(cq1Var19, "readingTimeService");
        kb.f(cq1Var20, "avatarService");
        kb.f(cq1Var21, "profileService");
        kb.f(cq1Var22, "defaultService");
        kb.f(cq1Var23, "recommendationFeedbackService");
        this.a = c72Var;
        this.b = cq1Var;
        this.c = cq1Var2;
        this.d = cq1Var3;
        this.e = cq1Var4;
        this.f = cq1Var5;
        this.g = cq1Var6;
        this.h = cq1Var7;
        this.i = cq1Var8;
        this.j = cq1Var9;
        this.k = cq1Var10;
        this.l = cq1Var11;
        this.m = cq1Var12;
        this.n = cq1Var13;
        this.o = cq1Var14;
        this.p = cq1Var15;
        this.q = cq1Var16;
        this.r = cq1Var17;
        this.s = cq1Var18;
        this.t = cq1Var19;
        this.u = cq1Var20;
        this.v = cq1Var21;
        this.w = cq1Var22;
        this.x = cq1Var23;
    }

    public final ip a() {
        ip ipVar = this.b.get();
        kb.e(ipVar, "bookService.get()");
        return ipVar;
    }

    public final u10 b() {
        u10 u10Var = this.c.get();
        kb.e(u10Var, "checkInService.get()");
        return u10Var;
    }

    public final ll1 c() {
        ll1 ll1Var = this.r.get();
        kb.e(ll1Var, "invitationService.get()");
        return ll1Var;
    }

    public final pr1 d() {
        pr1 pr1Var = this.p.get();
        kb.e(pr1Var, "libraryCategoryService.get()");
        return pr1Var;
    }

    public final ms1 e() {
        ms1 ms1Var = this.g.get();
        kb.e(ms1Var, "libraryService.get()");
        return ms1Var;
    }

    public final pw1 f() {
        pw1 pw1Var = this.k.get();
        kb.e(pw1Var, "loginService.get()");
        return pw1Var;
    }

    public final ek2 g() {
        ek2 ek2Var = this.j.get();
        kb.e(ek2Var, "postService.get()");
        return ek2Var;
    }

    public final rn2 h() {
        rn2 rn2Var = this.l.get();
        kb.e(rn2Var, "quoteService.get()");
        return rn2Var;
    }

    public final nq2 i() {
        nq2 nq2Var = this.t.get();
        kb.e(nq2Var, "readingTimeService.get()");
        return nq2Var;
    }

    public final my2 j() {
        my2 my2Var = this.m.get();
        kb.e(my2Var, "reviewService.get()");
        return my2Var;
    }

    public final void k(String str, String str2, String str3, String str4) {
        kb.f(str, RemoteConfigConstants.RequestFieldKey.APP_VERSION);
        kb.f(str2, "appVersionName");
        kb.f(str3, "appName");
        kb.f(str4, SettingsJsonConstants.SESSION_KEY);
        c72 c72Var = this.a;
        c72Var.getClass();
        c72Var.d = str;
        c72 c72Var2 = this.a;
        c72Var2.getClass();
        c72Var2.e = str2;
        c72 c72Var3 = this.a;
        c72Var3.getClass();
        c72Var3.c = str3;
        c72 c72Var4 = this.a;
        c72Var4.getClass();
        c72Var4.b = str4;
    }
}
