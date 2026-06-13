package defpackage;

import android.view.View;
import carbon.widget.AutoCompleteEditText;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i6 implements dc2, AutoCompleteEditText.c {
    public final /* synthetic */ Object a;

    public /* synthetic */ i6(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        View view = vt3Var.a;
        if (view.getVisibility() != 0) {
            view.setAlpha(0.0f);
        }
        float alpha = view.getAlpha();
        vt3Var.setFloatValues(alpha, 1.0f);
        vt3Var.setDuration((long) ((1.0f - alpha) * 200.0f));
    }
}
