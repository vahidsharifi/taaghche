package defpackage;

import android.content.Context;
import android.view.View;
import ir.taaghche.features.search.databinding.ItemTextBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class o92 extends rk {
    public final m41<View, Integer, jq3> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o92(Context context, ItemTextBinding itemTextBinding, m41<? super View, ? super Integer, jq3> m41Var) {
        super(context, itemTextBinding, m41Var);
        kb.f(context, "context");
        this.c = m41Var;
    }

    @Override // defpackage.rk
    public final void a(x42 x42Var) {
        kb.e(qk3.b(), "getCurrentTheme()");
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        kb.f(mcVar, "appTheme");
    }
}
