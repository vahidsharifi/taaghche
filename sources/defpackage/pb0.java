package defpackage;

import defpackage.dg1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pb0 implements dg1.e, Serializable {
    public final /* synthetic */ qb0 a;

    @Override // dg1.e
    public final void c1(qs1 qs1Var) {
        qb0 qb0Var = this.a;
        dg1.e eVar = qb0Var.j;
        if (eVar != null) {
            eVar.c1(qs1Var);
        }
        qb0Var.dismissAllowingStateLoss();
    }
}
