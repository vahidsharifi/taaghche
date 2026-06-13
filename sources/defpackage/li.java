package defpackage;

import android.app.Dialog;
import android.view.View;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.BaseActivity;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class li implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ li(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Dialog dialog = (Dialog) this.b;
                Runnable runnable = (Runnable) this.c;
                int i = BaseActivity.i;
                kb.f(dialog, "$dialog");
                dialog.dismiss();
                if (runnable != null) {
                    runnable.run();
                }
                break;
            case 1:
                Dialog dialog2 = (Dialog) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i2 = MservicesActivity.I;
                dialog2.dismiss();
                if (runnable2 != null) {
                    runnable2.run();
                }
                break;
            default:
                to toVar = (to) this.b;
                vt1 vt1Var = (vt1) this.c;
                boolean z = to.l0;
                ((MainActivity) toVar.h).I0(vt1Var.a, null);
                break;
        }
    }
}
