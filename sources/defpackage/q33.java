package defpackage;

import android.os.Bundle;
import android.view.View;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class q33 extends fp1 implements y31<View, jq3> {
    public final /* synthetic */ o33 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q33(o33 o33Var) {
        super(1);
        this.a = o33Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(View view) {
        kb.f(view, "it");
        if (wv2.m()) {
            o33 o33Var = this.a;
            int i = o33.B;
            int iE = o33Var.U2().c.e();
            if (iE == -1) {
                iE = 0;
            }
            y23 y23Var = ic.a;
            if (y23Var != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("user_id", iE);
                y23Var.c("sch_click_previousText", bundle);
            }
        } else {
            o33 o33Var2 = this.a;
            int i2 = o33.B;
            MservicesActivity mservicesActivity = o33Var2.h;
            mservicesActivity.a(mservicesActivity.getResources().getString(R.string.network_error), null);
        }
        return jq3.a;
    }
}
