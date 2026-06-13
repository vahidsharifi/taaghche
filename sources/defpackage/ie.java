package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ie implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ bg b;
    public final /* synthetic */ tn c;

    public /* synthetic */ ie(tn tnVar, bg bgVar, int i) {
        this.a = i;
        this.c = tnVar;
        this.b = bgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((je) this.c).i(this.b);
                break;
            default:
                dk3 dk3Var = (dk3) this.c;
                bg bgVar = this.b;
                int i = dk3.s;
                dk3Var.e(bgVar);
                break;
        }
    }
}
