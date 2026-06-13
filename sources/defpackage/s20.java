package defpackage;

import android.widget.Toast;
import androidx.lifecycle.AndroidViewModel;
import defpackage.wc3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel;
import ir.taaghche.register.otp.OtpViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s20 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AndroidViewModel b;

    public /* synthetic */ s20(AndroidViewModel androidViewModel, int i) {
        this.a = i;
        this.b = androidViewModel;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ChooseProfileAvatarViewModel chooseProfileAvatarViewModel = (ChooseProfileAvatarViewModel) this.b;
                Throwable th = (Throwable) obj;
                kb.f(chooseProfileAvatarViewModel, "this$0");
                pa.d(th);
                pa.i(th);
                Toast.makeText(chooseProfileAvatarViewModel.c, R.string.connection_error, 0).show();
                break;
            default:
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
        }
    }
}
