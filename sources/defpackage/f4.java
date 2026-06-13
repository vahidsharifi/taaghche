package defpackage;

import android.graphics.drawable.Drawable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends d72 {
    public final /* synthetic */ AddPhoneDialogFragment b;

    public f4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.b = addPhoneDialogFragment;
    }

    @Override // defpackage.d72
    public final void a(boolean z) {
        this.b.btnAddPhoneLoading.b(z);
        ma0.a(this.b.getActivity(), this.b.txtPhoneInputLayout, z, R.drawable.ic_phone);
    }

    @Override // defpackage.d72
    public final void b() {
        TextInputLayout textInputLayout = this.b.txtPhoneInputLayout;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        textInputLayout.setError(null);
    }
}
