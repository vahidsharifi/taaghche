package defpackage;

import defpackage.zx2;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.taaghche.register.otp.OtpFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class gd2 extends fp1 implements y31<zx2<? extends s51>, jq3> {
    public final /* synthetic */ OtpFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd2(OtpFragment otpFragment) {
        super(1);
        this.a = otpFragment;
    }

    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends s51> zx2Var) {
        zx2<? extends s51> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "result");
        if (!(zx2Var2 instanceof zx2.c)) {
            if (zx2Var2 instanceof zx2.b) {
                zx2.b bVar = (zx2.b) zx2Var2;
                String str = bVar.a;
                if (!(str == null || str.length() == 0)) {
                    OtpFragment.G2(this.a, bVar.a);
                }
            } else if (zx2Var2 instanceof zx2.a) {
                if (((zx2.a) zx2Var2).a) {
                    LProgressWheel lProgressWheel = this.a.I2().otpProgressbar;
                    kb.e(lProgressWheel, "binding.otpProgressbar");
                    lProgressWheel.setVisibility(0);
                    TextView textView = this.a.I2().txtRetry;
                    kb.e(textView, "binding.txtRetry");
                    textView.setVisibility(8);
                    TextView textView2 = this.a.I2().txtRetryTitle;
                    kb.e(textView2, "binding.txtRetryTitle");
                    textView2.setVisibility(8);
                } else {
                    LProgressWheel lProgressWheel2 = this.a.I2().otpProgressbar;
                    kb.e(lProgressWheel2, "binding.otpProgressbar");
                    lProgressWheel2.setVisibility(8);
                    TextView textView3 = this.a.I2().txtRetry;
                    kb.e(textView3, "binding.txtRetry");
                    textView3.setVisibility(8);
                    TextView textView4 = this.a.I2().txtRetryTitle;
                    kb.e(textView4, "binding.txtRetryTitle");
                    textView4.setVisibility(8);
                }
            }
        }
        return jq3.a;
    }
}
