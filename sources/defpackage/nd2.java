package defpackage;

import defpackage.wc3;
import ir.taaghche.register.otp.OtpViewModel;
import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nd2 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                OtpViewModel otpViewModel = (OtpViewModel) this.b;
                kb.f(otpViewModel, "this$0");
                wc3.a().getClass();
                wc3.a aVar = wc3.d;
                if (aVar != null) {
                    aVar.cancel();
                    wc3.d.onFinish();
                }
                otpViewModel.k();
                qa3.b(otpViewModel, null, 1, null);
                break;
            default:
                Callback callback = (Callback) this.b;
                ox2 ox2Var = (ox2) obj;
                if (ox2Var.b != 0 && ox2Var.b()) {
                    callback.success((e60) ox2Var.b, null);
                } else {
                    callback.failure(null);
                }
                break;
        }
    }
}
