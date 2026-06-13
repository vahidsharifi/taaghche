package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.core.app.TaaghcheBaseApplication;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class no implements y31 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ no(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.y31
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                to toVar = (to) this.b;
                boolean z = to.l0;
                toVar.getClass();
                if (((gt2) obj).a == 2) {
                    toVar.n3();
                }
                break;
            case 1:
                e1 e1Var = ((MainActivity) this.b).W;
                String str = TaaghcheBaseApplication.a;
                kb.f(e1Var, "accountHandler");
                kb.f(str, "androidID");
                e1Var.h();
                e1Var.p();
                e1Var.l(str);
                e1Var.b();
                break;
            case 2:
                bz0 bz0Var = (bz0) this.b;
                bz0Var.v0 = null;
                bz0Var.q0.a(bz0Var.x0);
                break;
            default:
                sm smVar = (sm) this.b;
                smVar.b(smVar.i);
                break;
        }
        return null;
    }
}
