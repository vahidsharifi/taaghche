package defpackage;

import android.view.View;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class p33 extends fp1 implements y31<View, jq3> {
    public final /* synthetic */ o33 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p33(o33 o33Var) {
        super(1);
        this.a = o33Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(View view) {
        kb.f(view, "it");
        o33 o33Var = this.a;
        b33 b33Var = o33Var.s;
        if (b33Var != null) {
            py1 py1Var = new py1(o33Var, 5);
            g40 g40Var = new g40();
            g40Var.h = new xy1(py1Var);
            g40Var.show(((MainActivity) b33Var).getSupportFragmentManager(), "");
        }
        return jq3.a;
    }
}
