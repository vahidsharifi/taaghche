package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.index.PlayerIndexFragment$inflateBottomPanel$2", f = "PlayerIndexFragment.kt", l = {}, m = "invokeSuspend")
public final class ni2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ ii2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni2(ii2 ii2Var, x90<? super ni2> x90Var) {
        super(1, x90Var);
        this.a = ii2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new ni2(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        ni2 ni2Var = (ni2) create(x90Var);
        jq3 jq3Var = jq3.a;
        ni2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        this.a.A2(true);
        return jq3.a;
    }
}
