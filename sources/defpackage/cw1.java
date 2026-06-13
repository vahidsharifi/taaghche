package defpackage;

import defpackage.zx2;
import ir.taaghche.register.login.LoginFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class cw1 extends fp1 implements y31<zx2<? extends cp3>, jq3> {
    public final /* synthetic */ LoginFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw1(LoginFragment loginFragment) {
        super(1);
        this.a = loginFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends cp3> zx2Var) {
        zx2<? extends cp3> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "result");
        if (!(zx2Var2 instanceof zx2.c)) {
            if (zx2Var2 instanceof zx2.b) {
                this.a.K2(((zx2.b) zx2Var2).a);
            } else if (zx2Var2 instanceof zx2.a) {
                if (((zx2.a) zx2Var2).a) {
                    this.a.H2().btnLogin.c();
                } else {
                    this.a.H2().btnLogin.a();
                }
            }
        }
        return jq3.a;
    }
}
