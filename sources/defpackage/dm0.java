package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bm0;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class dm0<Type extends bm0> implements a70<Type> {
    public final View a;

    public dm0(ViewGroup viewGroup) {
        kb.g(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.carbon_row_divider, viewGroup, false);
        kb.b(viewInflate, "LayoutInflater.from(pare…w_divider, parent, false)");
        this.a = viewInflate;
    }

    @Override // defpackage.a70
    public final /* synthetic */ void a(Object obj) {
    }

    @Override // defpackage.a70
    public final View getView() {
        return this.a;
    }
}
