package defpackage;

import android.widget.Toast;
import androidx.lifecycle.AndroidViewModel;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel;
import ir.taaghche.register.otp.OtpViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t20 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AndroidViewModel b;

    public /* synthetic */ t20(AndroidViewModel androidViewModel, int i) {
        this.a = i;
        this.b = androidViewModel;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ChooseProfileAvatarViewModel chooseProfileAvatarViewModel = (ChooseProfileAvatarViewModel) this.b;
                kb.f(chooseProfileAvatarViewModel, "this$0");
                ((Throwable) obj).printStackTrace();
                Toast.makeText(chooseProfileAvatarViewModel.c, R.string.connection_error, 0).show();
                break;
            default:
                OtpViewModel otpViewModel = (OtpViewModel) this.b;
                kb.f(otpViewModel, "this$0");
                otpViewModel.r.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(otpViewModel, null, 1, null);
                break;
        }
    }
}
