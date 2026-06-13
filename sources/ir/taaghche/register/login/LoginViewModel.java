package ir.taaghche.register.login;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import defpackage.bp3;
import defpackage.c23;
import defpackage.c92;
import defpackage.cp3;
import defpackage.e51;
import defpackage.eg3;
import defpackage.ew1;
import defpackage.g60;
import defpackage.gp1;
import defpackage.he0;
import defpackage.ht0;
import defpackage.i9;
import defpackage.jw1;
import defpackage.kb;
import defpackage.kj;
import defpackage.kw1;
import defpackage.kx3;
import defpackage.m70;
import defpackage.nw1;
import defpackage.ox2;
import defpackage.pk2;
import defpackage.qa3;
import defpackage.rk1;
import defpackage.rt0;
import defpackage.s51;
import defpackage.s72;
import defpackage.sk1;
import defpackage.sp2;
import defpackage.sw1;
import defpackage.t51;
import defpackage.tf3;
import defpackage.v5;
import defpackage.v9;
import defpackage.w8;
import defpackage.w83;
import defpackage.wv2;
import defpackage.x80;
import defpackage.xa2;
import defpackage.zx2;
import io.adtrace.sdk.AdTrace;
import io.adtrace.sdk.AdTraceEvent;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LoginViewModel extends kj {
    public final Application h;
    public final w8 i;
    public final pk2 j;
    public final kx3 k;
    public final v9 l;
    public final he0 m;
    public final rt0 n;
    public MutableLiveData<ht0<zx2<cp3>>> o;
    public MutableLiveData<ht0<zx2<String>>> p;
    public MutableLiveData<ht0<zx2<String>>> q;
    public MutableLiveData<ht0<s51>> r;
    public MutableLiveData<ht0<s51>> s;

    public final class a extends w83 {
        public final String g;

        public a(e51 e51Var, String str) {
            super(LoginViewModel.this.h, LoginViewModel.this.i, LoginViewModel.this.f, LoginViewModel.this.k, e51Var, false);
            this.g = str;
        }

        @Override // defpackage.t51
        public final void a() {
            LoginViewModel.this.h();
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            c92 c92Var = (c92) s51Var;
            c92Var.setMessage(this.g);
            LoginViewModel.this.s.setValue(new ht0<>(c92Var));
            LoginViewModel.this.h();
        }

        @Override // defpackage.t51
        public final void d() {
            LoginViewModel.this.h();
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            LoginViewModel.this.h();
        }

        @Override // defpackage.w83
        public final void f(c92 c92Var) {
            LoginViewModel loginViewModel = LoginViewModel.this;
            loginViewModel.getClass();
            loginViewModel.l.M(new sw1(true, loginViewModel, c92Var));
            AdTrace.trackEvent(new AdTraceEvent("0or3y3"));
        }
    }

    public final class b extends w83 {
        public final String g;

        public b(e51 e51Var, String str) {
            super(LoginViewModel.this.h, LoginViewModel.this.i, LoginViewModel.this.f, LoginViewModel.this.k, e51Var, false);
            this.g = str;
        }

        @Override // defpackage.t51
        public final void a() {
            LoginViewModel.f(LoginViewModel.this);
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            c92 c92Var = (c92) s51Var;
            c92Var.setMessage(this.g);
            LoginViewModel.this.s.setValue(new ht0<>(c92Var));
            LoginViewModel.f(LoginViewModel.this);
        }

        @Override // defpackage.t51
        public final void d() {
            LoginViewModel.f(LoginViewModel.this);
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            LoginViewModel.f(LoginViewModel.this);
        }

        @Override // defpackage.w83
        public final void f(c92 c92Var) {
            LoginViewModel loginViewModel = LoginViewModel.this;
            loginViewModel.getClass();
            loginViewModel.l.M(new sw1(false, loginViewModel, c92Var));
            AdTrace.trackEvent(new AdTraceEvent("0or3y3"));
        }
    }

    public final class c extends t51<s51> {
        public final boolean e;

        public c(boolean z) {
            super(LoginViewModel.this.i, LoginViewModel.this.f, LoginViewModel.this.k, false);
            this.e = z;
        }

        @Override // defpackage.t51
        public final void a() {
            LoginViewModel.this.m();
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            LoginViewModel.this.m();
            LoginViewModel.this.r.setValue(new ht0<>(s51Var));
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            LoginViewModel.this.e(this.e, true);
            LoginViewModel.this.m();
        }

        @Override // defpackage.t51
        public final void d() {
            LoginViewModel.this.m();
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            LoginViewModel.this.m();
        }
    }

    public final class d extends t51<cp3> {
        public final boolean e;

        public d(boolean z) {
            super(LoginViewModel.this.i, LoginViewModel.this.f, LoginViewModel.this.k, false);
            this.e = z;
        }

        @Override // defpackage.t51
        public final void a() {
            LoginViewModel.this.m();
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            LoginViewModel.this.m();
            LoginViewModel.this.r.setValue(new ht0<>((cp3) s51Var));
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            if (((cp3) s51Var).getLoginWithPassword()) {
                LoginViewModel loginViewModel = LoginViewModel.this;
                loginViewModel.d(new s72.b(new jw1(String.valueOf(loginViewModel.g.get()), this.e)));
            } else {
                LoginViewModel.this.e(this.e, false);
            }
            LoginViewModel.this.m();
        }

        @Override // defpackage.t51
        public final void d() {
            LoginViewModel.this.m();
            qa3.b(LoginViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            LoginViewModel.this.m();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel(Application application, w8 w8Var, g60 g60Var, pk2 pk2Var, kx3 kx3Var, v9 v9Var, he0 he0Var, rt0 rt0Var) {
        super(application, g60Var);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(pk2Var, "prefs");
        kb.f(kx3Var, "workerManager");
        kb.f(he0Var, "dbRepository");
        kb.f(rt0Var, "eventFlowBus");
        this.h = application;
        this.i = w8Var;
        this.j = pk2Var;
        this.k = kx3Var;
        this.l = v9Var;
        this.m = he0Var;
        this.n = rt0Var;
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
    }

    public static final void f(LoginViewModel loginViewModel) {
        loginViewModel.q.setValue(new ht0<>(new zx2.a(false)));
    }

    public final e51 g(boolean z) {
        String str = this.g.get();
        String string = str != null ? eg3.M(str).toString() : null;
        e51 e51Var = new e51();
        e51Var.c = z;
        e51Var.b = tf3.g(string) ? "email" : "phone";
        return e51Var;
    }

    public final void h() {
        this.p.setValue(new ht0<>(new zx2.a(false)));
    }

    public final boolean i(String str) {
        if (str.length() == 0) {
            String string = getApplication().getResources().getString(R.string.single_empty_input);
            kb.e(string, "getApplication<Applicati…tring.single_empty_input)");
            this.o.setValue(new ht0<>(new zx2.b(string)));
            return false;
        }
        if (tf3.g(str) || tf3.a.matcher(str).matches()) {
            return true;
        }
        String string2 = getApplication().getResources().getString(R.string.invalid_email_or_phone);
        kb.e(string2, "getApplication<Applicati…g.invalid_email_or_phone)");
        this.o.setValue(new ht0<>(new zx2.b(string2)));
        return false;
    }

    public final void j(boolean z, boolean z2) {
        d(new s72.b(new ew1(!z2, z)));
    }

    public final void k(boolean z) {
        if (!wv2.m()) {
            a();
        } else {
            c();
            d(new s72.b(new kw1(wv2.b(true, this.f.g().terms, this.f.i()), z)));
        }
    }

    public final void l(boolean z) {
        String string;
        if (!wv2.m()) {
            a();
            return;
        }
        String str = this.g.get();
        if (str == null || (string = eg3.M(str).toString()) == null) {
            string = "";
        }
        if (i(string)) {
            c();
            this.j.a.edit().putString("PREFS_LAST_ACCOUNT_MAIL", string).apply();
            this.o.setValue(new ht0<>(new zx2.a(true)));
            xa2<ox2<s51>> xa2VarI = this.i.f().i(new x80(string));
            kb.f(xa2VarI, "<this>");
            xa2<ox2<s51>> xa2VarH = xa2VarI.d(v5.a()).h(c23.c);
            gp1 gp1Var = new gp1(new c(z), new rk1(this, 1));
            xa2VarH.f(gp1Var);
            m70 m70Var = this.a;
            if (m70Var != null) {
                m70Var.a(gp1Var);
            }
        }
    }

    public final void m() {
        this.o.setValue(new ht0<>(new zx2.a(false)));
    }

    public final void n(String str, String str2) {
        xa2<ox2<c92>> xa2VarA = this.i.f().a(new nw1(this.f.i(), (String) null, (String) null, (String) null, this.f.h(), str2, true));
        kb.f(xa2VarA, "<this>");
        xa2<ox2<c92>> xa2VarH = xa2VarA.d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new a(g(false), str), new i9(this, 2));
        xa2VarH.f(gp1Var);
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }

    public final void o(String str, String str2) {
        xa2<ox2<c92>> xa2VarH = this.i.f().h(new nw1(this.f.i(), (String) null, (String) null, (String) null, this.f.h(), str2, true));
        kb.f(xa2VarH, "<this>");
        xa2<ox2<c92>> xa2VarH2 = xa2VarH.d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new b(g(true), str), new sp2(this, 2));
        xa2VarH2.f(gp1Var);
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }

    public final void p(boolean z) {
        String strD;
        if (!wv2.m()) {
            a();
            return;
        }
        String str = this.g.get();
        if (str == null || (strD = eg3.M(str).toString()) == null) {
            strD = "";
        }
        if (i(strD)) {
            c();
            this.j.a.edit().putString("PREFS_LAST_ACCOUNT_MAIL", strD).apply();
            this.o.setValue(new ht0<>(new zx2.a(true)));
            if (!tf3.g(strD)) {
                strD = tf3.d(strD);
            }
            xa2<ox2<cp3>> xa2VarB = this.i.f().b(new bp3(strD, false));
            kb.f(xa2VarB, "<this>");
            xa2<ox2<cp3>> xa2VarH = xa2VarB.d(v5.a()).h(c23.c);
            gp1 gp1Var = new gp1(new d(z), new sk1(this, 1));
            xa2VarH.f(gp1Var);
            m70 m70Var = this.a;
            if (m70Var != null) {
                m70Var.a(gp1Var);
            }
        }
    }
}
