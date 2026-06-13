package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.driving.PlayerDrivingModeFragment$setTapAnimation$1", f = "PlayerDrivingModeFragment.kt", l = {}, m = "invokeSuspend")
public final class bi2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ xh2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi2(xh2 xh2Var, x90<? super bi2> x90Var) {
        super(1, x90Var);
        this.a = xh2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new bi2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        bi2 bi2Var = (bi2) create(x90Var);
        jq3 jq3Var = jq3.a;
        bi2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        lp1 lp1Var = this.a.A;
        kb.c(lp1Var);
        lp1Var.d.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L);
        return jq3.a;
    }
}
