package defpackage;

import defpackage.dg1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mr1 implements dg1.e, Serializable {
    public final /* synthetic */ nr1 a;

    public /* synthetic */ mr1(nr1 nr1Var) {
        this.a = nr1Var;
    }

    @Override // dg1.e
    public final void c1(qs1 qs1Var) {
        nr1 nr1Var = this.a;
        kb.f(nr1Var, "this$0");
        if (qs1Var != null) {
            or1 or1Var = new or1(3);
            or1Var.b = qs1Var;
            nr1Var.c.add(or1Var);
            nr1Var.notifyDataSetChanged();
        }
    }
}
