package defpackage;

import defpackage.uk0;
import defpackage.zx2;
import ir.taaghche.register.login.LoginFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class aw1 extends fp1 implements y31<zx2<? extends String>, jq3> {
    public final /* synthetic */ LoginFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw1(LoginFragment loginFragment) {
        super(1);
        this.a = loginFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends String> zx2Var) {
        zx2<? extends String> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "result");
        if (zx2Var2 instanceof zx2.c) {
            LoginFragment loginFragment = this.a;
            if (loginFragment.o) {
                loginFragment.y2().P();
            } else {
                loginFragment.I2().n.d(new z61((String) ((zx2.c) zx2Var2).a));
                this.a.y2().finish();
            }
        } else if (zx2Var2 instanceof zx2.b) {
            LoginFragment loginFragment2 = this.a;
            int i = LoginFragment.r;
            loginFragment2.I2().n.d(new wv1(((zx2.b) zx2Var2).a));
        } else if (zx2Var2 instanceof zx2.a) {
            if (((zx2.a) zx2Var2).a) {
                this.a.y2().K(false, "", uk0.a.C0193a.a);
            } else {
                this.a.y2().F();
            }
        }
        return jq3.a;
    }
}
