package defpackage;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.xh2;
import io.realm.l;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.register.bottomSheet.MultipleDeviceBottomSheet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sq1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m41<View, Integer, jq3> m41Var;
        switch (this.a) {
            case 0:
                xq1 xq1Var = (xq1) this.b;
                int i = xq1.K;
                xq1Var.F2();
                return;
            case 1:
                je jeVar = (je) this.b;
                jeVar.i.getClass();
                AudioPlayerService.a aVar = AudioPlayerService.G;
                if (AudioPlayerService.H && (jeVar.i.h(jeVar.j.getId()) || jeVar.i.f(jeVar.j.getId()))) {
                    jeVar.n();
                }
                jeVar.l.n = true;
                jeVar.o.n = true;
                jeVar.p.n = true;
                jeVar.m.n = true;
                jeVar.n.w();
                return;
            case 2:
                q10 q10Var = (q10) this.b;
                q10Var.g.d(new o10());
                q10Var.dismissAllowingStateLoss();
                return;
            case 3:
                es1 es1Var = (es1) this.b;
                int i2 = es1.x0;
                es1Var.h.W();
                dg1 dg1Var = es1Var.s0.c;
                m90 m90Var = new m90(es1Var, 5);
                k2 k2Var = new k2(es1Var);
                he0 he0Var = (he0) dg1Var;
                synchronized (he0Var) {
                    l lVarB = he0Var.a.b();
                    lVarB.f0(new gg0(he0Var, k2Var), new bg0(lVarB, m90Var), new vf0(lVarB, m90Var));
                }
                return;
            case 4:
                gk0 gk0Var = (gk0) this.b;
                int i3 = gk0.U;
                kb.f(gk0Var, "this$0");
                Context contextRequireContext = gk0Var.requireContext();
                kb.e(contextRequireContext, "requireContext()");
                gk0Var.S = gk0Var.K2().k.b(c61.class).a(new hk0(gk0Var, contextRequireContext));
                gk0Var.K2().g(gk0Var.O);
                gk0Var.J.W();
                return;
            case 5:
                rk rkVar = (rk) this.b;
                int i4 = rk.b;
                kb.f(rkVar, "this$0");
                if (view == null || rkVar.getAdapterPosition() == -1 || (m41Var = rkVar.a) == null) {
                    return;
                }
                m41Var.mo4invoke(view, Integer.valueOf(rkVar.getAdapterPosition()));
                return;
            case 6:
                xh2 xh2Var = (xh2) this.b;
                xh2.a aVar2 = xh2.D;
                kb.f(xh2Var, "this$0");
                lp1 lp1Var = xh2Var.A;
                kb.c(lp1Var);
                ConstraintLayout constraintLayout = lp1Var.a;
                kb.e(constraintLayout, "controlBinding.root");
                xh2Var.c3(constraintLayout);
                mp1 mp1Var = xh2Var.B;
                kb.c(mp1Var);
                ConstraintLayout constraintLayout2 = mp1Var.a;
                kb.e(constraintLayout2, "guideBinding.root");
                xh2Var.b3(constraintLayout2);
                return;
            default:
                MultipleDeviceBottomSheet multipleDeviceBottomSheet = (MultipleDeviceBottomSheet) this.b;
                int i5 = MultipleDeviceBottomSheet.q;
                kb.f(multipleDeviceBottomSheet, "this$0");
                multipleDeviceBottomSheet.B2().e();
                multipleDeviceBottomSheet.dismissAllowingStateLoss();
                return;
        }
    }
}
