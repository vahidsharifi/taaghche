package defpackage;

import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class o3 implements dk2 {
    public final /* synthetic */ AddEmailDialogFragment a;

    public o3(AddEmailDialogFragment addEmailDialogFragment) {
        this.a = addEmailDialogFragment;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        if (this.a.getActivity() == null || !this.a.isAdded()) {
            return;
        }
        AddEmailDialogFragment.B2(this.a);
        AddEmailDialogFragment.C2(this.a, str);
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        if (this.a.getActivity() == null || !this.a.isAdded()) {
            return;
        }
        AddEmailDialogFragment.B2(this.a);
        xc3.a().c();
        AddEmailDialogFragment.C2(this.a, str);
        AddEmailDialogFragment.D2(this.a);
    }
}
