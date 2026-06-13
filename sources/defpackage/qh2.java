package defpackage;

import android.widget.LinearLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.control.PlayerControlFragment$setControlListeners$7$1", f = "PlayerControlFragment.kt", l = {}, m = "invokeSuspend")
public final class qh2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ oh2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh2(oh2 oh2Var, x90<? super qh2> x90Var) {
        super(1, x90Var);
        this.a = oh2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new qh2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        qh2 qh2Var = (qh2) create(x90Var);
        jq3 jq3Var = jq3.a;
        qh2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        c31 c31Var = this.a.B;
        kb.c(c31Var);
        LinearLayout linearLayout = (LinearLayout) c31Var.a.findViewById(R.id.llDownloadFile);
        if (linearLayout != null) {
            linearLayout.setEnabled(true);
        }
        return jq3.a;
    }
}
