package defpackage;

import android.view.ViewGroup;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class sz0 extends bd0<n22> {
    public sz0(ViewGroup viewGroup) {
        super(viewGroup, R.layout.carbon_floatingactionmenu_right);
    }

    @Override // defpackage.bd0, defpackage.a70
    public final void a(Object obj) {
        n22 n22Var = (n22) obj;
        super.a(n22Var);
        ((qv) this.a).a.setImageDrawable(n22Var.a(this.b.getContext()));
    }
}
