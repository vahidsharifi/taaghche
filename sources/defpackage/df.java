package defpackage;

import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.activity.AudioPlayerActivity$attachPlayerControlFragment$1$1$1", f = "AudioPlayerActivity.kt", l = {}, m = "invokeSuspend")
public final class df extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ AudioPlayerActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(AudioPlayerActivity audioPlayerActivity, x90<? super df> x90Var) {
        super(1, x90Var);
        this.a = audioPlayerActivity;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new df(this.a, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        df dfVar = (df) create(x90Var);
        jq3 jq3Var = jq3.a;
        dfVar.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        gf gfVar = this.a.O;
        if (gfVar != null) {
            gfVar.m.b(gfVar.E2().g.b(we.class).a(new jf(gfVar)));
            gfVar.m.b(gfVar.E2().g.b(ve.class).a(new Cif(gfVar)));
            gfVar.m.b(gfVar.E2().g.b(oe.class).a(new hf(gfVar)));
        }
        return jq3.a;
    }
}
