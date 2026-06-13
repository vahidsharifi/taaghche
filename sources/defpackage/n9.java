package defpackage;

import defpackage.zx2;
import ir.taaghche.register.otp.OtpViewModel;
import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n9 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n9(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Callback callback = (Callback) this.b;
                ox2 ox2Var = (ox2) obj;
                if (ox2Var.b != 0 && ox2Var.b()) {
                    callback.success((cm2) ox2Var.b, null);
                } else {
                    callback.failure(null);
                }
                break;
            case 1:
                ((Callback) this.b).failure(null);
                break;
            default:
                OtpViewModel otpViewModel = (OtpViewModel) this.b;
                kb.f(otpViewModel, "this$0");
                otpViewModel.t.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(otpViewModel, null, 1, null);
                break;
        }
    }
}
