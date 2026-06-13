package defpackage;

import android.widget.LinearLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.index.PlayerIndexFragment$setIndexListeners$4$1", f = "PlayerIndexFragment.kt", l = {}, m = "invokeSuspend")
public final class pi2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ ii2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi2(ii2 ii2Var, x90<? super pi2> x90Var) {
        super(1, x90Var);
        this.a = ii2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new pi2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        pi2 pi2Var = (pi2) create(x90Var);
        jq3 jq3Var = jq3.a;
        pi2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        e31 e31Var = this.a.C;
        kb.c(e31Var);
        LinearLayout linearLayout = (LinearLayout) e31Var.a.findViewById(R.id.llDownloadAll);
        if (linearLayout != null) {
            linearLayout.setEnabled(true);
        }
        return jq3.a;
    }
}
