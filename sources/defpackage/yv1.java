package defpackage;

import ir.taaghche.register.login.LoginFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class yv1 extends fp1 implements y31<Boolean, jq3> {
    public final /* synthetic */ LoginFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv1(LoginFragment loginFragment) {
        super(1);
        this.a = loginFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Boolean bool) {
        if (!bool.booleanValue()) {
            qk2.z(this.a.H2().getRoot());
        } else if (qk2.u(this.a.H2().edtLoginInputLayout)) {
            qk2.s(this.a.H2().edtLoginInputLayout);
        }
        return jq3.a;
    }
}
