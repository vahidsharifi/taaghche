package defpackage;

import android.os.Handler;
import android.os.Looper;
import defpackage.zx2;
import ir.taaghche.register.otp.OtpViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class pd2 implements gh3 {
    public final /* synthetic */ OtpViewModel a;
    public final /* synthetic */ c92 b;

    public pd2(OtpViewModel otpViewModel, c92 c92Var) {
        this.a = otpViewModel;
        this.b = c92Var;
    }

    @Override // defpackage.gh3
    public final void a(fh3 fh3Var) {
        kb.f(fh3Var, "subscriptionInfo");
        try {
            new Handler(Looper.getMainLooper()).post(new iu1(this.a, fh3Var, 1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        kb.f(str, "msg");
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        kb.f(str, "msg");
        this.a.q.setValue(new ht0<>(new zx2.c(this.b)));
        this.a.k();
    }
}
