package defpackage;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class ts1 extends rk {
    public final z82 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(Context context, z82 z82Var, m41<? super View, ? super Integer, jq3> m41Var) {
        super(context, z82Var, m41Var);
        kb.f(context, "context");
        this.c = z82Var;
    }

    @Override // defpackage.rk
    public final void a(x42 x42Var) {
        Object obj = x42Var.a;
        if (obj instanceof jp) {
            kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
            this.c.setBook((jp) obj);
            kb.e(qk3.b(), "getCurrentTheme()");
        }
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        kb.f(mcVar, "appTheme");
    }
}
