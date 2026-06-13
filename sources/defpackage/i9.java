package defpackage;

import ir.taaghche.register.login.LoginViewModel;
import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i9 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i9(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((Callback) this.b).failure(null);
                break;
            case 1:
                Callback callback = (Callback) this.b;
                ox2 ox2Var = (ox2) obj;
                if (ox2Var.b != 0 && ox2Var.b()) {
                    callback.success((qn2) ox2Var.b, null);
                } else {
                    callback.failure(null);
                }
                break;
            default:
                LoginViewModel loginViewModel = (LoginViewModel) this.b;
                kb.f(loginViewModel, "this$0");
                loginViewModel.h();
                qa3.b(loginViewModel, null, 1, null);
                break;
        }
    }
}
