package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cz1 implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                qv1 qv1Var = (qv1) obj;
                e1 e1Var = ((MainActivity) this.b).W;
                boolean z = qv1Var.a != qv1Var.b;
                kb.f(e1Var, "accountHandler");
                e1Var.q();
                e1Var.r();
                e1Var.h();
                e1Var.j();
                e1Var.p();
                e1Var.e();
                e1Var.b();
                e1Var.g();
                if (z) {
                    e1Var.n();
                }
                break;
            default:
                ((a92) this.b).p.c();
                break;
        }
        return null;
    }
}
