package defpackage;

import android.content.Context;
import android.view.View;
import defpackage.dk;

/* JADX INFO: loaded from: classes2.dex */
public final class pu2 implements dk.a {
    public final /* synthetic */ ju2 a;

    public pu2(ju2 ju2Var) {
        this.a = ju2Var;
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        ju2 ju2Var = this.a;
        if (ju2Var.m) {
            return;
        }
        Context contextRequireContext = ju2Var.requireContext();
        kb.e(contextRequireContext, "requireContext()");
        if (contextRequireContext.getResources().getConfiguration().orientation != 2) {
            ju2.w2(this.a, true);
            ju2.x2(this.a, false);
        }
    }
}
