package defpackage;

import ir.taaghche.register.pass.PasswordViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class el1 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ el1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                y31 y31Var = (y31) this.b;
                kb.f(y31Var, "$tmp0");
                y31Var.invoke((ox2) obj);
                break;
            default:
                PasswordViewModel passwordViewModel = (PasswordViewModel) this.b;
                kb.f(passwordViewModel, "this$0");
                qa3.b(passwordViewModel, null, 1, null);
                break;
        }
    }
}
