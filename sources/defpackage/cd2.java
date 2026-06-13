package defpackage;

import ir.taaghche.register.otp.OtpFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class cd2 extends fp1 implements y31<Boolean, jq3> {
    public final /* synthetic */ OtpFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd2(OtpFragment otpFragment) {
        super(1);
        this.a = otpFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(Boolean bool) {
        if (!bool.booleanValue()) {
            qk2.z(this.a.I2().getRoot());
        } else if (qk2.u(this.a.I2().edtOtp)) {
            qk2.s(this.a.I2().edtOtp);
        }
        return jq3.a;
    }
}
