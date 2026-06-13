package defpackage;

import defpackage.s72;
import ir.taaghche.register.login.LoginFragment;
import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class zv1 extends fp1 implements y31<s51, jq3> {
    public final /* synthetic */ LoginFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv1(LoginFragment loginFragment) {
        super(1);
        this.a = loginFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(s51 s51Var) {
        s51 s51Var2 = s51Var;
        kb.f(s51Var2, "response");
        LoginFragment loginFragment = this.a;
        int i = LoginFragment.r;
        String str = loginFragment.I2().g.get();
        String string = str != null ? eg3.M(str).toString() : null;
        int errorType = s51Var2.getErrorType();
        if (errorType == 1) {
            LoginViewModel loginViewModelI2 = this.a.I2();
            boolean z = this.a.o;
            String message = s51Var2.getMessage();
            loginViewModelI2.getClass();
            loginViewModelI2.d(new s72.b(new hw1(z, message)));
        } else if (errorType == 2) {
            LoginViewModel loginViewModelI22 = this.a.I2();
            kb.c(string);
            LoginFragment loginFragment2 = this.a;
            boolean z2 = loginFragment2.o;
            boolean z3 = loginFragment2.n;
            loginViewModelI22.getClass();
            loginViewModelI22.d(new s72.b(new gw1(string, z3, z2)));
        } else if (errorType != 3) {
            this.a.K2(s51Var2.getMessage());
        } else {
            LoginViewModel loginViewModelI23 = this.a.I2();
            kb.c(string);
            LoginFragment loginFragment3 = this.a;
            boolean z4 = loginFragment3.o;
            boolean z5 = loginFragment3.n;
            loginViewModelI23.getClass();
            loginViewModelI23.d(new s72.b(new fw1(string, z5, z4)));
        }
        return jq3.a;
    }
}
