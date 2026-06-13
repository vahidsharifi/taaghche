package defpackage;

import androidx.core.widget.ContentLoadingProgressBar;
import defpackage.v0;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p90 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p90(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ContentLoadingProgressBar) this.b).lambda$new$1();
                break;
            case 1:
                AddEmailDialogFragment addEmailDialogFragment = ((l3) this.b).a;
                int i = addEmailDialogFragment.l;
                if (i == -1) {
                    addEmailDialogFragment.edtAddEmailTxt.requestFocus();
                } else if (i == 1 || i == 2) {
                    addEmailDialogFragment.edtOtpInputLayout.requestFocus();
                }
                break;
            case 2:
                qk2.z(((qb0) this.b).i.textInputLayout);
                break;
            case 3:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.R2();
                v0Var.h.M();
                v0Var.s.appbar.i(true, false, true);
                v0Var.s.nested.scrollTo(0, 0);
                break;
            case 4:
                je jeVar = (je) this.b;
                int i2 = je.r;
                jeVar.b();
                break;
            case 5:
                dk3 dk3Var = (dk3) this.b;
                int i3 = dk3.s;
                dk3Var.i();
                dk3Var.m();
                break;
            default:
                es1.this.u3();
                break;
        }
    }
}
