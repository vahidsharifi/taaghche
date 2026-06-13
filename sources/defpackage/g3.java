package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class g3 implements dk2 {
    public final /* synthetic */ AddEmailDialogFragment a;

    public g3(AddEmailDialogFragment addEmailDialogFragment) {
        this.a = addEmailDialogFragment;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        if (this.a.getActivity() == null || !this.a.isAdded()) {
            return;
        }
        if (!ma0.m(str)) {
            AddEmailDialogFragment.C2(this.a, str);
        }
        this.a.btnYes.a();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        if (this.a.getActivity() == null || !this.a.isAdded()) {
            return;
        }
        if (!ma0.m(str)) {
            Toast.makeText(this.a.getActivity(), str, 0).show();
        }
        this.a.btnYes.a();
        this.a.j.d(new cz());
        this.a.dismissAllowingStateLoss();
    }
}
