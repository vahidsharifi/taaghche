package defpackage;

import android.location.Location;
import androidx.core.util.Consumer;
import ir.taaghche.register.otp.OtpViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iu1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((Consumer) this.b).accept((Location) this.c);
                break;
            default:
                OtpViewModel otpViewModel = (OtpViewModel) this.b;
                fh3 fh3Var = (fh3) this.c;
                kb.f(otpViewModel, "this$0");
                kb.f(fh3Var, "$subscriptionInfo");
                otpViewModel.h.o(fh3Var);
                List<em1> list = fh3Var.itemsOnDesk;
                if (list != null && list.size() > 0) {
                    otpViewModel.l.h(fh3Var.itemsOnDesk.get(0).bookId);
                }
                otpViewModel.k.C(fh3Var.itemsOnDesk);
                break;
        }
    }
}
