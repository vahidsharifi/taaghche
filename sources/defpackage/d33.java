package defpackage;

import defpackage.zx2;
import ir.taaghche.register.changePass.ChangePasswordViewModel;
import ir.taaghche.register.pass.PasswordViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d33 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d33(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                o33 o33Var = (o33) this.b;
                String str = (String) obj;
                int i = o33.B;
                kb.f(o33Var, "this$0");
                kb.f(str, "input");
                o33Var.c3(str);
                break;
            case 1:
                ChangePasswordViewModel changePasswordViewModel = (ChangePasswordViewModel) this.b;
                kb.f(changePasswordViewModel, "this$0");
                changePasswordViewModel.j.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(changePasswordViewModel, null, 1, null);
                break;
            default:
                PasswordViewModel passwordViewModel = (PasswordViewModel) this.b;
                kb.f(passwordViewModel, "this$0");
                passwordViewModel.p.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(passwordViewModel, null, 1, null);
                break;
        }
    }
}
