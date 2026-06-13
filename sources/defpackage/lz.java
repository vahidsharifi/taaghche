package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.ChangeUsernameDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class lz extends d72 {
    public final /* synthetic */ ChangeUsernameDialogFragment b;

    public lz(ChangeUsernameDialogFragment changeUsernameDialogFragment) {
        this.b = changeUsernameDialogFragment;
    }

    @Override // defpackage.d72
    public final void a(boolean z) {
        this.b.buttonUserNameLoading.b(z);
        ma0.a(this.b.getActivity(), this.b.txtUserNameInputLayout, z, R.drawable.bottom_navigation_profile);
    }

    @Override // defpackage.d72
    public final void b() {
        ChangeUsernameDialogFragment changeUsernameDialogFragment = this.b;
        int i = ChangeUsernameDialogFragment.n;
        changeUsernameDialogFragment.D2(null);
    }
}
