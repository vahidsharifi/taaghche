package defpackage;

import android.graphics.drawable.Drawable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class k3 extends d72 {
    public final /* synthetic */ AddEmailDialogFragment b;

    public k3(AddEmailDialogFragment addEmailDialogFragment) {
        this.b = addEmailDialogFragment;
    }

    @Override // defpackage.d72
    public final void a(boolean z) {
        this.b.btnOtpLoading.b(z);
        ma0.a(this.b.getActivity(), this.b.txtOtpInputLayout, z, R.drawable.ic_confirm_code);
    }

    @Override // defpackage.d72
    public final void b() {
        TextInputLayout textInputLayout = this.b.txtOtpInputLayout;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        textInputLayout.setError(null);
    }
}
