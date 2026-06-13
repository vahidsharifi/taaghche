package defpackage;

import android.view.View;
import androidx.core.app.ActivityCompat;
import defpackage.hl1;
import defpackage.xh2;
import ir.taaghche.register.bottomSheet.DuplicateAccountBottomSheet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tq1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tq1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                xq1 xq1Var = (xq1) this.b;
                int i = xq1.K;
                xq1Var.F2();
                break;
            case 1:
                je jeVar = (je) this.b;
                jeVar.l.j = true;
                jeVar.o.j = true;
                jeVar.n.j = true;
                jeVar.p.j = true;
                jeVar.m.w();
                break;
            case 2:
                dk3 dk3Var = (dk3) this.b;
                int i2 = dk3.s;
                dk3Var.getClass();
                hl hlVar = new hl();
                hlVar.y = dk3Var;
                hlVar.y2(dk3Var.d.b(dk3Var.k.isAudioBook(), dk3Var.k.getId(), dk3Var.k.getCoverUri()).toString(), ma0.d(dk3Var.k.getCoverUri()), qk2.p(dk3Var.r.bookDetailsBookCover), false);
                hlVar.show(dk3Var.j.getSupportFragmentManager(), "safdfdsad");
                break;
            case 3:
                g10 g10Var = (g10) this.b;
                int i3 = g10.y;
                ActivityCompat.requestPermissions(g10Var.h, g10Var.r, 1115);
                break;
            case 4:
                fk1 fk1Var = (fk1) this.b;
                int i4 = o51.c;
                kb.f(fk1Var, "$listener");
                fk1Var.h(hl1.c.a);
                break;
            case 5:
                gk0 gk0Var = (gk0) this.b;
                int i5 = gk0.U;
                kb.f(gk0Var, "this$0");
                gk0Var.G2();
                break;
            case 6:
                mq2 mq2Var = (mq2) this.b;
                int i6 = mq2.l;
                kb.f(mq2Var, "this$0");
                mq2Var.d();
                break;
            case 7:
                ti3 ti3Var = (ti3) this.b;
                to toVar = ti3Var.L;
                if (toVar.p.h == 15) {
                    toVar.z3();
                    ti3Var.M.z3();
                    ti3Var.C.setVisibility(8);
                    ti3Var.D.setVisibility(0);
                } else {
                    toVar.A3();
                    ti3Var.M.A3();
                    ti3Var.C.setVisibility(0);
                    ti3Var.D.setVisibility(8);
                }
                ti3Var.h.M();
                break;
            case 8:
                i53 i53Var = (i53) this.b;
                int i7 = i53.p;
                i53Var.x2();
                break;
            case 9:
                xh2 xh2Var = (xh2) this.b;
                xh2.a aVar = xh2.D;
                kb.f(xh2Var, "this$0");
                xh2Var.T1();
                break;
            default:
                DuplicateAccountBottomSheet duplicateAccountBottomSheet = (DuplicateAccountBottomSheet) this.b;
                int i8 = DuplicateAccountBottomSheet.r;
                kb.f(duplicateAccountBottomSheet, "this$0");
                duplicateAccountBottomSheet.B2().e();
                duplicateAccountBottomSheet.B2().f(duplicateAccountBottomSheet.p, true ^ duplicateAccountBottomSheet.o);
                duplicateAccountBottomSheet.dismissAllowingStateLoss();
                break;
        }
    }
}
