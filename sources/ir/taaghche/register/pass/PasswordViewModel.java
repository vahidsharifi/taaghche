package ir.taaghche.register.pass;

import android.app.Application;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import defpackage.bp3;
import defpackage.c23;
import defpackage.c92;
import defpackage.cp3;
import defpackage.d33;
import defpackage.e33;
import defpackage.e51;
import defpackage.eg3;
import defpackage.el1;
import defpackage.g60;
import defpackage.gp1;
import defpackage.he0;
import defpackage.hf2;
import defpackage.ht0;
import defpackage.jf2;
import defpackage.kb;
import defpackage.kf2;
import defpackage.kx3;
import defpackage.m70;
import defpackage.ox2;
import defpackage.pk2;
import defpackage.qa3;
import defpackage.rt0;
import defpackage.s51;
import defpackage.s72;
import defpackage.t51;
import defpackage.tf3;
import defpackage.v5;
import defpackage.v9;
import defpackage.w8;
import defpackage.w83;
import defpackage.wv2;
import defpackage.xa2;
import defpackage.zx2;
import io.adtrace.sdk.AdTrace;
import io.adtrace.sdk.AdTraceEvent;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class PasswordViewModel extends qa3 {
    public final Application f;
    public final w8 g;
    public final g60 h;
    public final kx3 i;
    public final v9 j;
    public final he0 k;
    public final pk2 l;
    public final rt0 m;
    public final ObservableField<String> n;
    public final ObservableField<String> o;
    public MutableLiveData<ht0<zx2<c92>>> p;

    public final class a extends w83 {
        public a(e51 e51Var) {
            super(PasswordViewModel.this.f, PasswordViewModel.this.g, PasswordViewModel.this.h, PasswordViewModel.this.i, e51Var, false);
        }

        @Override // defpackage.t51
        public final void a() {
            PasswordViewModel.e(PasswordViewModel.this);
            qa3.b(PasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            PasswordViewModel.e(PasswordViewModel.this);
            String message = ((c92) s51Var).getMessage();
            if (message != null) {
                PasswordViewModel.this.p.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void d() {
            PasswordViewModel.e(PasswordViewModel.this);
            qa3.b(PasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            PasswordViewModel.e(PasswordViewModel.this);
        }

        @Override // defpackage.w83
        public final void f(c92 c92Var) {
            PasswordViewModel passwordViewModel = PasswordViewModel.this;
            passwordViewModel.getClass();
            passwordViewModel.j.M(new kf2(passwordViewModel, c92Var));
            AdTrace.trackEvent(new AdTraceEvent("0or3y3"));
        }
    }

    public final class b extends t51<cp3> {
        public final boolean e;
        public final boolean f;

        public b(boolean z, boolean z2) {
            super(PasswordViewModel.this.g, PasswordViewModel.this.h, PasswordViewModel.this.i, false);
            this.e = z;
            this.f = z2;
        }

        @Override // defpackage.t51
        public final void a() {
            qa3.b(PasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            String message = ((cp3) s51Var).getMessage();
            if (message != null) {
                PasswordViewModel.this.p.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            if (this.f) {
                PasswordViewModel passwordViewModel = PasswordViewModel.this;
                hf2 hf2Var = new hf2(String.valueOf(passwordViewModel.n.get()), this.e);
                hf2Var.a.put("isForgetPass", Boolean.TRUE);
                passwordViewModel.d(new s72.b(hf2Var));
                return;
            }
            PasswordViewModel passwordViewModel2 = PasswordViewModel.this;
            hf2 hf2Var2 = new hf2(String.valueOf(passwordViewModel2.n.get()), this.e);
            hf2Var2.a.put("isPassword", Boolean.TRUE);
            passwordViewModel2.d(new s72.b(hf2Var2));
        }

        @Override // defpackage.t51
        public final void d() {
            qa3.b(PasswordViewModel.this, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordViewModel(Application application, w8 w8Var, g60 g60Var, kx3 kx3Var, v9 v9Var, he0 he0Var, pk2 pk2Var, rt0 rt0Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workerManager");
        kb.f(he0Var, "dbRepository");
        kb.f(pk2Var, "prefs");
        kb.f(rt0Var, "eventFlowBus");
        this.f = application;
        this.g = w8Var;
        this.h = g60Var;
        this.i = kx3Var;
        this.j = v9Var;
        this.k = he0Var;
        this.l = pk2Var;
        this.m = rt0Var;
        this.n = new ObservableField<>("");
        this.o = new ObservableField<>("");
        this.p = new MutableLiveData<>();
    }

    public static final void e(PasswordViewModel passwordViewModel) {
        passwordViewModel.p.setValue(new ht0<>(new zx2.a(false)));
    }

    public final void f() {
        d(s72.c.a);
    }

    public final void g(boolean z) {
        String strD;
        if (!wv2.m()) {
            a();
            return;
        }
        c();
        String str = this.n.get();
        if (str == null || (strD = eg3.M(str).toString()) == null) {
            strD = "";
        }
        if (!tf3.g(strD)) {
            strD = tf3.d(strD);
        }
        xa2<ox2<cp3>> xa2VarB = this.g.f().b(new bp3(strD, true));
        kb.f(xa2VarB, "<this>");
        xa2<ox2<cp3>> xa2VarH = xa2VarB.d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new b(z, true), new el1(this, 1));
        xa2VarH.f(gp1Var);
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }

    public final void h(boolean z) {
        String strD;
        if (!wv2.m()) {
            a();
            return;
        }
        if (!wv2.m()) {
            a();
            return;
        }
        c();
        String str = this.n.get();
        if (str == null || (strD = eg3.M(str).toString()) == null) {
            strD = "";
        }
        if (!tf3.g(strD)) {
            strD = tf3.d(strD);
        }
        xa2<ox2<cp3>> xa2VarB = this.g.f().b(new bp3(strD, true));
        kb.f(xa2VarB, "<this>");
        xa2<ox2<cp3>> xa2VarH = xa2VarB.d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new b(z, false), new e33(this, 2));
        xa2VarH.f(gp1Var);
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }

    public final void i() {
        String strD;
        boolean z;
        if (!wv2.m()) {
            a();
            return;
        }
        String str = this.n.get();
        if (str == null || (strD = eg3.M(str).toString()) == null) {
            strD = "";
        }
        if (strD.length() == 0) {
            String string = getApplication().getResources().getString(R.string.single_empty_input);
            kb.e(string, "getApplication<Applicati…tring.single_empty_input)");
            this.p.setValue(new ht0<>(new zx2.b(string)));
            z = false;
        } else {
            z = true;
        }
        if (z) {
            c();
            this.p.setValue(new ht0<>(new zx2.a(true)));
            if (!tf3.g(strD)) {
                strD = tf3.d(strD);
            }
            String strA = wv2.a(String.valueOf(this.o.get()));
            kb.e(strA, "SHA1(password.get().toString())");
            jf2 jf2Var = new jf2(strD, strA);
            String str2 = this.n.get();
            String string2 = str2 != null ? eg3.M(str2).toString() : null;
            e51 e51Var = new e51();
            e51Var.c = false;
            e51Var.b = tf3.g(string2) ? "email" : "phone";
            xa2<ox2<c92>> xa2VarE = this.g.f().e(jf2Var);
            kb.f(xa2VarE, "<this>");
            xa2<ox2<c92>> xa2VarH = xa2VarE.d(v5.a()).h(c23.c);
            gp1 gp1Var = new gp1(new a(e51Var), new d33(this, 2));
            xa2VarH.f(gp1Var);
            m70 m70Var = this.a;
            if (m70Var != null) {
                m70Var.a(gp1Var);
            }
        }
    }
}
