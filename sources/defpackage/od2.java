package defpackage;

import defpackage.zx2;
import ir.taaghche.register.otp.OtpViewModel;
import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class od2 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                OtpViewModel otpViewModel = (OtpViewModel) this.b;
                kb.f(otpViewModel, "this$0");
                otpViewModel.s.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(otpViewModel, null, 1, null);
                break;
            default:
                ((Callback) this.b).failure(null);
                break;
        }
    }
}
