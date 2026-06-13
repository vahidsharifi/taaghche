package defpackage;

import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 implements dk2 {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public c4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        if (this.a.getActivity() == null || !this.a.isAdded()) {
            return;
        }
        AddPhoneDialogFragment.C2(this.a);
        AddPhoneDialogFragment.D2(this.a, str);
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        if (this.a.getActivity() == null || !this.a.isAdded()) {
            return;
        }
        AddPhoneDialogFragment.C2(this.a);
        xc3.a().c();
        AddPhoneDialogFragment.D2(this.a, str);
        AddPhoneDialogFragment.B2(this.a);
    }
}
