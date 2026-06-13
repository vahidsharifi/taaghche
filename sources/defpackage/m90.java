package defpackage;

import androidx.core.widget.ContentLoadingProgressBar;
import ir.mservices.mybook.checkInBox.CheckInBoxHolder;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m90 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m90(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ContentLoadingProgressBar) this.b).hideOnUiThread();
                break;
            case 1:
                CheckInBoxHolder checkInBoxHolder = (CheckInBoxHolder) this.b;
                int i = CheckInBoxHolder.j;
                checkInBoxHolder.getClass();
                if (!ap.p()) {
                    checkInBoxHolder.c.addOnScrollListener(checkInBoxHolder.i);
                } else {
                    checkInBoxHolder.c.addOnScrollListener(checkInBoxHolder.h);
                }
                break;
            case 2:
                ((m62) this.b).d();
                break;
            case 3:
                ((mz) this.b).a.edtUserNameInputLayout.requestFocus();
                break;
            case 4:
                dk3 dk3Var = (dk3) this.b;
                int i2 = dk3.s;
                dk3Var.i();
                dk3Var.m();
                break;
            case 5:
                es1 es1Var = (es1) this.b;
                int i3 = es1.x0;
                es1Var.h.Y();
                es1Var.n3();
                break;
            default:
                ec2 ec2Var = (ec2) this.b;
                kb.f(ec2Var, "this$0");
                ec2Var.c.set(true);
                break;
        }
    }
}
