package defpackage;

import androidx.core.widget.ContentLoadingProgressBar;
import defpackage.c71;
import defpackage.v0;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o90 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o90(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ContentLoadingProgressBar) this.b).lambda$new$0();
                break;
            case 1:
                ((xq1) this.b).y.e(new w2());
                break;
            case 2:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.J2(false);
                break;
            case 3:
                SendCommentNewFragment.c cVar2 = (SendCommentNewFragment.c) this.b;
                int i = SendCommentNewFragment.P;
                cVar2.a();
                break;
            case 4:
                dk3 dk3Var = (dk3) this.b;
                int i2 = dk3.s;
                dk3Var.i();
                dk3Var.m();
                break;
            default:
                c71.a aVar = (c71.a) this.b;
                if (aVar != null) {
                    w00 w00Var = ((x00) aVar).a;
                    int i3 = w00.a0;
                    w00Var.h.onBackPressed();
                }
                break;
        }
    }
}
