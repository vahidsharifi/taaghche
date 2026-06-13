package defpackage;

import android.widget.Toast;
import io.realm.l;

/* JADX INFO: loaded from: classes2.dex */
public final class kp0 implements dk2 {
    public final /* synthetic */ lp0 a;

    public kp0(lp0 lp0Var) {
        this.a = lp0Var;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        lp0 lp0Var = this.a;
        int i = lp0.s;
        lp0Var.h.Y();
        Toast.makeText(this.a.h, str, 1).show();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        lp0 lp0Var = this.a;
        int i = lp0.s;
        lp0Var.h.Y();
        lp0 lp0Var2 = this.a;
        dg1 dg1Var = lp0Var2.r.c;
        final int id = lp0Var2.p.getId();
        final dx dxVar = new dx(lp0Var2, 2);
        final he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            final l lVarB = he0Var.a.b();
            lVarB.f0(new l.a() { // from class: ee0
                @Override // io.realm.l.a
                public final void e(l lVar) {
                    int i2 = id;
                    vr2 vr2VarM0 = lVar.m0(qs1.class);
                    vr2VarM0.h("id", Integer.valueOf(i2));
                    vr2VarM0.m().a();
                }
            }, new l.a.b() { // from class: ae0
                @Override // io.realm.l.a.b
                public final void m() {
                    he0 he0Var2 = he0Var;
                    l lVar = lVarB;
                    Runnable runnable = dxVar;
                    he0Var2.getClass();
                    lVar.close();
                    if (runnable != null) {
                        runnable.run();
                    }
                    he0Var2.b.d(new jv2());
                }
            }, new ek3(lVarB));
        }
    }
}
