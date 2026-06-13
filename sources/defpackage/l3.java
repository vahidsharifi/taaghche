package defpackage;

import android.os.Handler;
import defpackage.no1;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class l3 implements no1.a {
    public final /* synthetic */ AddEmailDialogFragment a;

    public l3(AddEmailDialogFragment addEmailDialogFragment) {
        this.a = addEmailDialogFragment;
    }

    @Override // no1.a
    public final void a() {
        this.a.n = true;
    }

    @Override // no1.a
    public final void b() {
        this.a.a.requestFocus();
        new Handler().postDelayed(new p90(this, 1), 100L);
    }
}
