package defpackage;

import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class rp2 extends fp1 implements y31<wj0, jq3> {
    public final /* synthetic */ jp2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp2(jp2 jp2Var) {
        super(1);
        this.a = jp2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(wj0 wj0Var) {
        wj0 wj0Var2 = wj0Var;
        kb.f(wj0Var2, "it");
        if (!wj0Var2.a) {
            iq2.a.b(this.a.a.getParentActivity());
            jp2 jp2Var = this.a;
            jp2Var.t();
            AudioPlayerActivity parentActivity = jp2Var.a.getParentActivity();
            String string = jp2Var.a.getContext().getString(R.string.server_error);
            kb.e(string, "parentLayout.context.get…ng(R.string.server_error)");
            parentActivity.g0(string);
        } else if (wj0Var2.b > 0) {
            qp2 qp2Var = new qp2(this.a, null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(1000L, qp2Var, null), 3);
        } else {
            jp2 jp2Var2 = this.a;
            jp2Var2.h(jp2Var2.b.e());
            iq2.a.b(this.a.a.getParentActivity());
        }
        return jq3.a;
    }
}
