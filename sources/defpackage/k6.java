package defpackage;

import carbon.widget.ProgressBar;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k6 implements dc2, l.a.b {
    public final /* synthetic */ Object a;

    public /* synthetic */ k6(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        ProgressBar progressBar = (ProgressBar) vt3Var.a;
        float barWidth = progressBar.getBarWidth() + progressBar.getBarPadding();
        float barWidth2 = progressBar.getBarWidth();
        vt3Var.setFloatValues(progressBar.getBarWidth(), barWidth);
        vt3Var.setDuration((long) ((barWidth - barWidth2) * 100.0f));
    }

    @Override // io.realm.l.a.b
    public final void m() {
        l lVar = (l) this.a;
        int i = he0.f;
        lVar.close();
    }
}
