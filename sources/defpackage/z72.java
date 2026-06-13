package defpackage;

import android.view.ViewGroup;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class z72 extends bd0<n22> {
    public z72(ViewGroup viewGroup) {
        super(viewGroup, R.layout.carbon_navigation_row);
    }

    @Override // defpackage.bd0, defpackage.a70
    public final void a(Object obj) {
        n22 n22Var = (n22) obj;
        super.a(n22Var);
        ((sv) this.a).a.setImageDrawable(n22Var.a(this.b.getContext()));
    }
}
