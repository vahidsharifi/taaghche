package defpackage;

import android.view.View;
import defpackage.v62;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w62 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w62(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                v62.b bVar = (v62.b) this.b;
                final d92 d92Var = (d92) this.c;
                dg1 dg1Var = v62.this.a.c;
                final x62 x62Var = new x62(bVar, d92Var);
                final he0 he0Var = (he0) dg1Var;
                synchronized (he0Var) {
                    final l lVarB = he0Var.a.b();
                    lVarB.f0(new l.a() { // from class: xd0
                        @Override // io.realm.l.a
                        public final void e(l lVar) {
                            d92 d92Var2 = d92Var;
                            vr2 vr2VarM0 = lVar.m0(d92.class);
                            vr2VarM0.h("id", Integer.valueOf(d92Var2.getId()));
                            d92 d92Var3 = (d92) vr2VarM0.p();
                            if (d92Var3 != null) {
                                d92Var3.deleteFromRealm();
                            }
                        }
                    }, new l.a.b() { // from class: be0
                        @Override // io.realm.l.a.b
                        public final void m() {
                            he0 he0Var2 = he0Var;
                            l lVar = lVarB;
                            Runnable runnable = x62Var;
                            d92 d92Var2 = d92Var;
                            he0Var2.getClass();
                            lVar.close();
                            if (runnable != null) {
                                runnable.run();
                            }
                            he0Var2.H(d92Var2, 3);
                        }
                    }, new cr1(lVarB));
                }
                return;
            default:
                ti3 ti3Var = (ti3) this.b;
                md3 md3Var = (md3) this.c;
                int i = ti3.Q;
                ti3Var.getClass();
                ti3Var.G = md3Var.id;
                ti3Var.A.setText(md3Var.title);
                to toVar = ti3Var.L;
                toVar.getClass();
                toVar.x3(md3Var.title);
                toVar.T.k = md3Var.id;
                toVar.n3();
                to toVar2 = ti3Var.M;
                toVar2.getClass();
                toVar2.x3(md3Var.title);
                toVar2.T.k = md3Var.id;
                toVar2.n3();
                return;
        }
    }
}
