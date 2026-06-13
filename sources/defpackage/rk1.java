package defpackage;

import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rk1 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rk1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                y31 y31Var = (y31) this.b;
                kb.f(y31Var, "$tmp0");
                y31Var.invoke((u82) obj);
                break;
            default:
                LoginViewModel loginViewModel = (LoginViewModel) this.b;
                kb.f(loginViewModel, "this$0");
                loginViewModel.m();
                qa3.b(loginViewModel, null, 1, null);
                break;
        }
    }
}
