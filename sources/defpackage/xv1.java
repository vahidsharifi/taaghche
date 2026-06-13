package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import defpackage.s72;
import ir.taaghche.register.login.LoginFragment;
import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class xv1 extends fp1 implements y31<s51, jq3> {
    public final /* synthetic */ LoginFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv1(LoginFragment loginFragment) {
        super(1);
        this.a = loginFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(s51 s51Var) {
        s51 s51Var2 = s51Var;
        kb.f(s51Var2, "response");
        String message = s51Var2.getMessage();
        int errorType = s51Var2.getErrorType();
        if (errorType == 1) {
            LoginFragment loginFragment = this.a;
            int i = LoginFragment.r;
            LoginViewModel loginViewModelI2 = loginFragment.I2();
            boolean z = this.a.o;
            String message2 = s51Var2.getMessage();
            loginViewModelI2.getClass();
            loginViewModelI2.d(new s72.b(new hw1(z, message2)));
        } else if (errorType == 2) {
            LoginFragment loginFragment2 = this.a;
            int i2 = LoginFragment.r;
            LoginViewModel loginViewModelI22 = loginFragment2.I2();
            kb.c(message);
            LoginFragment loginFragment3 = this.a;
            boolean z2 = loginFragment3.o;
            boolean z3 = loginFragment3.n;
            loginViewModelI22.getClass();
            loginViewModelI22.d(new s72.b(new gw1(message, z3, z2)));
        } else if (errorType != 3) {
            this.a.K2(s51Var2.getMessage());
        } else {
            LoginFragment loginFragment4 = this.a;
            int i3 = LoginFragment.r;
            LoginViewModel loginViewModelI23 = loginFragment4.I2();
            kb.c(message);
            LoginFragment loginFragment5 = this.a;
            boolean z4 = loginFragment5.o;
            boolean z5 = loginFragment5.n;
            loginViewModelI23.getClass();
            loginViewModelI23.d(new s72.b(new fw1(message, z5, z4)));
        }
        GoogleSignInClient googleSignInClient = this.a.y2().f;
        if (googleSignInClient != null) {
            googleSignInClient.signOut();
        }
        return jq3.a;
    }
}
