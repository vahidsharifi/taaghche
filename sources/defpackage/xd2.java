package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.wd2;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class xd2<Type extends wd2> implements a70<Type> {
    public final View a;

    public xd2(ViewGroup viewGroup) {
        kb.g(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.carbon_row_padding, viewGroup, false);
        kb.b(viewInflate, "LayoutInflater.from(pare…w_padding, parent, false)");
        this.a = viewInflate;
    }

    @Override // defpackage.a70
    public final void a(Object obj) {
        wd2 wd2Var = (wd2) obj;
        kb.g(wd2Var, "data");
        this.a.setMinimumHeight(wd2Var.a);
    }

    @Override // defpackage.a70
    public final View getView() {
        return this.a;
    }
}
