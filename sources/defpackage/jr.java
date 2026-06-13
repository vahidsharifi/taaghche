package defpackage;

import android.view.ViewGroup;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class jr extends bd0<n22> {
    public jr(ViewGroup viewGroup) {
        super(viewGroup, R.layout.carbon_bottomsheet_row);
    }

    @Override // defpackage.bd0, defpackage.a70
    public final void a(Object obj) {
        n22 n22Var = (n22) obj;
        super.a(n22Var);
        ((kv) this.a).a.setImageDrawable(n22Var.a(this.b.getContext()));
    }
}
