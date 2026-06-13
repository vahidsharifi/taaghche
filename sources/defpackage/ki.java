package defpackage;

import android.app.Dialog;
import android.view.View;
import ir.taaghche.generics.base.BaseActivity;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ki implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Dialog b;

    public /* synthetic */ ki(Dialog dialog, int i) {
        this.a = i;
        this.b = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Dialog dialog = this.b;
                int i = BaseActivity.i;
                kb.f(dialog, "$dialog");
                dialog.dismiss();
                break;
            default:
                Dialog dialog2 = this.b;
                int i2 = MservicesActivity.I;
                dialog2.dismiss();
                break;
        }
    }
}
