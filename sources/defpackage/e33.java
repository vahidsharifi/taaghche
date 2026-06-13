package defpackage;

import android.widget.Toast;
import defpackage.zx2;
import ir.taaghche.register.changePass.ChangePasswordViewModel;
import ir.taaghche.register.pass.PasswordViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e33 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e33(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                o33 o33Var = (o33) this.b;
                Throwable th = (Throwable) obj;
                int i = o33.B;
                kb.f(o33Var, "this$0");
                kb.f(th, "throwable");
                String message = th.getMessage();
                if (!(message == null || message.isEmpty())) {
                    Toast.makeText(o33Var.getActivity(), th.getMessage(), 1).show();
                }
                break;
            case 1:
                ChangePasswordViewModel changePasswordViewModel = (ChangePasswordViewModel) this.b;
                kb.f(changePasswordViewModel, "this$0");
                changePasswordViewModel.k.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(changePasswordViewModel, null, 1, null);
                break;
            default:
                PasswordViewModel passwordViewModel = (PasswordViewModel) this.b;
                kb.f(passwordViewModel, "this$0");
                qa3.b(passwordViewModel, null, 1, null);
                break;
        }
    }
}
