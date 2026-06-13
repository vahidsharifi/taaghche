package defpackage;

import android.content.Context;
import android.view.View;
import butterknife.ButterKnife;

/* JADX INFO: loaded from: classes2.dex */
public final class ay extends eu3 {
    public int b;
    public View c;
    public Context d;
    public a e;
    public l51 f;
    public iq g;

    public interface a {
    }

    public ay(View view, Context context) {
        super(context);
        this.b = 0;
        this.f = null;
        this.g = null;
        this.d = context;
        ButterKnife.inject(this, view);
        this.c = view;
        view.setClickable(true);
        this.c.setContentDescription(null);
        this.c.setImportantForAccessibility(2);
        qk3.b();
        c(this.f, this.g);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.mc r18, defpackage.l51 r19, defpackage.iq r20) {
        /*
            Method dump skipped, instruction units count: 1079
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay.b(mc, l51, iq):void");
    }

    public final void c(l51 l51Var, iq iqVar) {
        this.f = l51Var;
        this.g = iqVar;
        if (l51Var == null || l51Var.getItems() == null || l51Var.getItems().length == 0) {
            return;
        }
        if (l51Var.getItems()[0].icon != null) {
            this.b = 1;
            b(qk3.b(), l51Var, iqVar);
        } else if (l51Var.getItems()[0].actionConfig != null) {
            this.b = 2;
            b(qk3.b(), l51Var, iqVar);
        }
    }
}
