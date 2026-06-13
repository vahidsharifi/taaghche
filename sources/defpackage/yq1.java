package defpackage;

import android.widget.Toast;
import io.realm.l;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class yq1 implements dk2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xq1 b;

    public yq1(xq1 xq1Var, int i) {
        this.b = xq1Var;
        this.a = i;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        xq1 xq1Var = this.b;
        Toast.makeText(xq1Var.J, xq1Var.J.getResources().getString(R.string.server_error), 1).show();
        this.b.J.Y();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        xq1 xq1Var = this.b;
        dg1 dg1Var = xq1Var.p.c;
        final jp jpVar = xq1Var.B;
        final int i = this.a;
        final lu1 lu1Var = new lu1(this, 2);
        final he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            final l lVarB = he0Var.a.b();
            lVarB.f0(new l.a() { // from class: fe0
                @Override // io.realm.l.a
                public final void e(l lVar) {
                    jp jpVarR;
                    he0 he0Var2 = he0Var;
                    int i2 = i;
                    jp jpVar2 = jpVar;
                    qs1 qs1VarS = he0Var2.s(lVar, i2);
                    if (qs1VarS == null || (jpVarR = he0Var2.r(lVar, jpVar2.getId())) == null) {
                        return;
                    }
                    jpVarR.removeLibraryUserCategory(qs1VarS);
                    lVar.k0(jpVarR);
                }
            }, new l.a.b() { // from class: zd0
                @Override // io.realm.l.a.b
                public final void m() {
                    he0 he0Var2 = he0Var;
                    l lVar = lVarB;
                    Runnable runnable = lu1Var;
                    he0Var2.getClass();
                    lVar.close();
                    if (runnable != null) {
                        runnable.run();
                    }
                    he0Var2.b.d(new hv2());
                }
            }, new ni1(lVarB));
        }
        this.b.J.Y();
    }
}
