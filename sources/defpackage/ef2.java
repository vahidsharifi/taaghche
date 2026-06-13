package defpackage;

import ir.taaghche.register.pass.PasswordFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class ef2 extends fp1 implements y31<Boolean, jq3> {
    public final /* synthetic */ PasswordFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef2(PasswordFragment passwordFragment) {
        super(1);
        this.a = passwordFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Boolean bool) {
        if (!bool.booleanValue()) {
            qk2.z(this.a.G2().getRoot());
        } else if (qk2.u(this.a.G2().edtPasswordInputLayout)) {
            qk2.s(this.a.G2().edtPasswordInputLayout);
        }
        return jq3.a;
    }
}
