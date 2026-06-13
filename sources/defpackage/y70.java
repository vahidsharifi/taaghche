package defpackage;

import defpackage.nj1;
import java.io.IOException;
import okhttp3.internal.connection.RouteException;

/* JADX INFO: loaded from: classes3.dex */
public final class y70 implements nj1 {
    public final qb2 a;

    public y70(qb2 qb2Var) {
        this.a = qb2Var;
    }

    @Override // defpackage.nj1
    public final nx2 a(nj1.a aVar) {
        wq2 wq2Var = (wq2) aVar;
        yv2 yv2Var = wq2Var.f;
        if3 if3Var = wq2Var.b;
        boolean z = !yv2Var.b.equals("GET");
        qb2 qb2Var = this.a;
        if3Var.getClass();
        wq2 wq2Var2 = (wq2) aVar;
        try {
            hf1 hf1VarI = if3Var.e(wq2Var2.i, wq2Var2.j, wq2Var2.k, qb2Var.F, qb2Var.A, z).i(qb2Var, aVar, if3Var);
            synchronized (if3Var.d) {
                if3Var.n = hf1VarI;
            }
            return wq2Var.b(yv2Var, if3Var, hf1VarI, if3Var.b());
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }
}
