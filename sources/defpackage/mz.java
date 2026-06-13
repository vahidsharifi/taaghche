package defpackage;

import android.os.Handler;
import defpackage.no1;
import ir.mservices.mybook.dialogfragments.ChangeUsernameDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class mz implements no1.a {
    public final /* synthetic */ ChangeUsernameDialogFragment a;

    public mz(ChangeUsernameDialogFragment changeUsernameDialogFragment) {
        this.a = changeUsernameDialogFragment;
    }

    @Override // no1.a
    public final void a() {
        this.a.m = true;
    }

    @Override // no1.a
    public final void b() {
        this.a.a.requestFocus();
        new Handler().postDelayed(new m90(this, 3), 100L);
    }
}
