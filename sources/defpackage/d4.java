package defpackage;

import android.os.Handler;
import defpackage.no1;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class d4 implements no1.a {
    public final /* synthetic */ AddPhoneDialogFragment a;

    public d4(AddPhoneDialogFragment addPhoneDialogFragment) {
        this.a = addPhoneDialogFragment;
    }

    @Override // no1.a
    public final void a() {
        this.a.r = true;
    }

    @Override // no1.a
    public final void b() {
        this.a.a.requestFocus();
        new Handler().postDelayed(new py1(this, 1), 100L);
    }
}
