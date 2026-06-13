package defpackage;

import defpackage.v0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v0 v0Var = (v0) this.b;
                v0.c cVar = v0.H;
                v0Var.R2();
                v0Var.h.M();
                v0Var.s.appbar.i(true, false, true);
                v0Var.s.nested.scrollTo(0, 0);
                break;
            case 1:
                je jeVar = (je) this.b;
                if (jeVar.j.isSample()) {
                    jeVar.q.bookDetailsDownloadSampleAudioBtn.c();
                }
                break;
            case 2:
                ((dk3) this.b).r.bookDetailsBookCover.sendAccessibilityEvent(8);
                break;
            default:
                as1 as1Var = (as1) this.b;
                if (as1Var.C0.b && as1Var.E0.getAlpha() <= 0.0f) {
                    as1Var.E0.animate().alpha(1.0f).setDuration(200L);
                    break;
                }
                break;
        }
    }
}
