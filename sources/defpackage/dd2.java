package defpackage;

import defpackage.s72;
import defpackage.zx2;
import ir.taaghche.register.otp.OtpFragment;
import ir.taaghche.register.otp.OtpViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class dd2 extends fp1 implements y31<zx2<? extends c92>, jq3> {
    public final /* synthetic */ OtpFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd2(OtpFragment otpFragment) {
        super(1);
        this.a = otpFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends c92> zx2Var) {
        zx2<? extends c92> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "result");
        if (zx2Var2 instanceof zx2.c) {
            OtpFragment otpFragment = this.a;
            if (otpFragment.q) {
                String strValueOf = String.valueOf(otpFragment.I2().edtOtp.getText());
                OtpViewModel otpViewModelK2 = this.a.K2();
                otpViewModelK2.getClass();
                id2 id2Var = new id2();
                id2Var.a.put("code", strValueOf);
                otpViewModelK2.d(new s72.b(id2Var));
            } else if (otpFragment.p) {
                otpFragment.C2(((c92) ((zx2.c) zx2Var2).a).getMessage());
                this.a.y2().P();
            } else {
                otpFragment.C2(((c92) ((zx2.c) zx2Var2).a).getMessage());
                this.a.K2().m.e(new ht2(5));
                this.a.y2().finish();
            }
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
