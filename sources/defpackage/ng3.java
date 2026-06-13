package defpackage;

import com.google.android.exoplayer2.ui.StyledPlayerControlView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ng3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ng3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((StyledPlayerControlView) this.b).updateProgress();
                break;
            case 1:
                to toVar = (to) this.b;
                boolean z = to.l0;
                toVar.P2();
                break;
            case 2:
                je.a((je) this.b);
                break;
            case 3:
                ((m62) this.b).d();
                break;
            case 4:
                w00 w00Var = (w00) this.b;
                int i = w00.a0;
                w00Var.h.onBackPressed();
                w00Var.h.V(new y80());
                break;
            default:
                oa3 oa3Var = (oa3) this.b;
                int i2 = oa3.m;
                kb.f(oa3Var, "this$0");
                oa3Var.y2();
                break;
        }
    }
}
