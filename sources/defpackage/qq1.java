package defpackage;

import android.os.Bundle;
import defpackage.dg1;
import defpackage.je;
import defpackage.p62;
import ir.mservices.mybook.fragments.SendGiftFragment;
import ir.mservices.presentation.SwitchButton;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qq1 implements dg1.d, p62.d, SwitchButton.c {
    public final /* synthetic */ Object a;

    public /* synthetic */ qq1(Object obj) {
        this.a = obj;
    }

    @Override // ir.mservices.presentation.SwitchButton.c
    public final void a(boolean z) {
        as1 as1Var = (as1) this.a;
        int iE = as1Var.B0.e();
        kr1 kr1Var = ic.b;
        if (kr1Var != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("user_id", iE);
            kr1Var.c("lb_click_showRead", bundle);
        }
        if (z) {
            as1Var.Q = 1;
        } else {
            as1Var.Q = 10;
        }
        as1Var.o3();
        as1Var.S0 = Boolean.valueOf(z);
    }

    @Override // p62.d
    public final void b(Object obj) {
        je.c cVar = (je.c) this.a;
        Bundle bundle = (Bundle) obj;
        cVar.getClass();
        if (bundle != null) {
            SendGiftFragment.x2(je.this.j.serialize(bundle)).show(je.this.i.getSupportFragmentManager(), (String) null);
        }
    }

    @Override // dg1.d
    public final void c(int i) {
        xq1 xq1Var = (xq1) this.a;
        xq1Var.q.c(xq1Var.B.getId());
    }
}
