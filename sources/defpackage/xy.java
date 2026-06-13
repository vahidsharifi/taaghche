package defpackage;

import android.view.View;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xy implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xy(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                zy zyVar = (zy) this.b;
                int i = zy.q;
                zyVar.C2(0);
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                qk2.x(-xq1Var.B.getId(), xq1Var.J);
                ((he0) xq1Var.p.c).K(xq1Var.B, new qq1(xq1Var));
                return;
            case 2:
                ((dk3) this.b).o.c();
                return;
            case 3:
                gk0 gk0Var = (gk0) this.b;
                int i2 = gk0.U;
                kb.f(gk0Var, "this$0");
                ReadingDeskViewModel readingDeskViewModelK2 = gk0Var.K2();
                oj0 oj0Var = gk0Var.P;
                readingDeskViewModelK2.getClass();
                kb.f(oj0Var, "callback");
                jp jpVarD = readingDeskViewModelK2.d();
                if (jpVarD != null) {
                    readingDeskViewModelK2.k(jpVarD, oj0Var, false, false);
                }
                gk0Var.K2().k(gk0Var.O, gk0Var.P, true, true);
                return;
            case 4:
                g63 g63Var = (g63) this.b;
                int i3 = g63.y;
                kb.f(g63Var, "this$0");
                g63Var.z2();
                return;
            default:
                eh2 eh2Var = (eh2) this.b;
                int i4 = eh2.e;
                kb.f(eh2Var, "this$0");
                gf gfVar = eh2Var.b;
                if (gfVar != null) {
                    gfVar.A2(true);
                    return;
                } else {
                    kb.m("parentFragment");
                    throw null;
                }
        }
    }
}
