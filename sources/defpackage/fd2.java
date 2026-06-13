package defpackage;

import defpackage.zx2;
import ir.taaghche.register.otp.OtpFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class fd2 extends fp1 implements y31<zx2<? extends s51>, jq3> {
    public final /* synthetic */ OtpFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd2(OtpFragment otpFragment) {
        super(1);
        this.a = otpFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends s51> zx2Var) {
        zx2<? extends s51> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "result");
        if (zx2Var2 instanceof zx2.c) {
            this.a.y2().finish();
        } else if (zx2Var2 instanceof zx2.b) {
            zx2.b bVar = (zx2.b) zx2Var2;
            String str = bVar.a;
            if (!(str == null || str.length() == 0)) {
                OtpFragment.G2(this.a, bVar.a);
            }
        } else if (zx2Var2 instanceof zx2.a) {
            if (((zx2.a) zx2Var2).a) {
                this.a.I2().btnOtp.c();
            } else {
                this.a.I2().btnOtp.a();
            }
        }
        return jq3.a;
    }
}
