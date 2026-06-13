package ir.taaghche.register.changePass;

import android.app.Application;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import defpackage.c23;
import defpackage.d33;
import defpackage.e33;
import defpackage.g1;
import defpackage.g60;
import defpackage.gp1;
import defpackage.gz;
import defpackage.ht0;
import defpackage.kb;
import defpackage.kx3;
import defpackage.m70;
import defpackage.ox2;
import defpackage.qa3;
import defpackage.s51;
import defpackage.s72;
import defpackage.s82;
import defpackage.t51;
import defpackage.v5;
import defpackage.w8;
import defpackage.wv2;
import defpackage.x80;
import defpackage.xa2;
import defpackage.zx2;

/* JADX INFO: loaded from: classes3.dex */
public final class ChangePasswordViewModel extends qa3 {
    public final w8 f;
    public final g60 g;
    public final kx3 h;
    public final ObservableField<String> i;
    public MutableLiveData<ht0<zx2<s51>>> j;
    public MutableLiveData<ht0<zx2<s51>>> k;

    public final class a extends t51<s51> {
        public a() {
            super(ChangePasswordViewModel.this.f, ChangePasswordViewModel.this.g, ChangePasswordViewModel.this.h, false);
        }

        @Override // defpackage.t51
        public final void a() {
            ChangePasswordViewModel.e(ChangePasswordViewModel.this);
            qa3.b(ChangePasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            ChangePasswordViewModel.e(ChangePasswordViewModel.this);
            String message = s51Var.getMessage();
            if (message != null) {
                ChangePasswordViewModel.this.j.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            ChangePasswordViewModel.e(ChangePasswordViewModel.this);
            String strValueOf = String.valueOf(ChangePasswordViewModel.this.i.get());
            gz gzVar = new gz();
            gzVar.a.put("isProfile", Boolean.TRUE);
            gzVar.a.put("password", strValueOf);
            ChangePasswordViewModel.this.d(new s72.b(gzVar));
        }

        @Override // defpackage.t51
        public final void d() {
            ChangePasswordViewModel.e(ChangePasswordViewModel.this);
            qa3.b(ChangePasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            ChangePasswordViewModel.e(ChangePasswordViewModel.this);
        }
    }

    public final class b extends t51<s51> {
        public b() {
            super(ChangePasswordViewModel.this.f, ChangePasswordViewModel.this.g, ChangePasswordViewModel.this.h, false);
        }

        @Override // defpackage.t51
        public final void a() {
            ChangePasswordViewModel.f(ChangePasswordViewModel.this);
            qa3.b(ChangePasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            ChangePasswordViewModel.f(ChangePasswordViewModel.this);
            String message = s51Var.getMessage();
            if (message != null) {
                ChangePasswordViewModel.this.k.setValue(new ht0<>(new zx2.b(message)));
            }
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            ChangePasswordViewModel.f(ChangePasswordViewModel.this);
            ChangePasswordViewModel.this.k.setValue(new ht0<>(new zx2.c(s51Var)));
        }

        @Override // defpackage.t51
        public final void d() {
            ChangePasswordViewModel.f(ChangePasswordViewModel.this);
            qa3.b(ChangePasswordViewModel.this, null, 1, null);
        }

        @Override // defpackage.t51
        public final void e() {
            ChangePasswordViewModel.f(ChangePasswordViewModel.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangePasswordViewModel(Application application, w8 w8Var, g60 g60Var, kx3 kx3Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workerManager");
        this.f = w8Var;
        this.g = g60Var;
        this.h = kx3Var;
        this.i = new ObservableField<>("");
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
    }

    public static final void e(ChangePasswordViewModel changePasswordViewModel) {
        changePasswordViewModel.j.setValue(new ht0<>(new zx2.a(false)));
    }

    public static final void f(ChangePasswordViewModel changePasswordViewModel) {
        changePasswordViewModel.k.setValue(new ht0<>(new zx2.a(false)));
    }

    public final void g() {
        if (!wv2.m()) {
            a();
            return;
        }
        this.j.setValue(new ht0<>(new zx2.a(true)));
        g1 g1VarD = this.g.d();
        String str = g1VarD.phone;
        if (str == null) {
            str = g1VarD.email;
        }
        kb.e(str, "contact");
        xa2<ox2<s51>> xa2VarJ = this.f.f().j(new x80(str));
        kb.f(xa2VarJ, "<this>");
        xa2<ox2<s51>> xa2VarH = xa2VarJ.d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new a(), new d33(this, 1));
        xa2VarH.f(gp1Var);
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }

    public final void h(String str) {
        kb.f(str, "code");
        if (!wv2.m()) {
            a();
            return;
        }
        this.k.setValue(new ht0<>(new zx2.a(true)));
        String strA = wv2.a(String.valueOf(this.i.get()));
        kb.e(strA, "SHA1(password.get().toString())");
        xa2<ox2<s51>> xa2VarC = this.f.f().c(new s82(str, strA));
        kb.f(xa2VarC, "<this>");
        xa2<ox2<s51>> xa2VarH = xa2VarC.d(v5.a()).h(c23.c);
        gp1 gp1Var = new gp1(new b(), new e33(this, 1));
        xa2VarH.f(gp1Var);
        m70 m70Var = this.a;
        if (m70Var != null) {
            m70Var.a(gp1Var);
        }
    }
}
