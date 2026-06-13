package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class b4 implements dk2 {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public b4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        if (this.a.isAdded()) {
            AddPhoneDialogFragment.D2(this.a, str);
            this.a.btnYes.a();
        }
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        if (this.a.isAdded()) {
            if (!ma0.m(str)) {
                Toast.makeText(this.a.getActivity(), str, 0).show();
            }
            this.a.btnYes.a();
            this.a.j.d(new cz());
            this.a.dismissAllowingStateLoss();
        }
    }
}
