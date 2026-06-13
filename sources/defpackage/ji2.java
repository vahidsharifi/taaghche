package defpackage;

import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.ui.fragments.index.PlayerIndexFragment$addStickyScrollListener$1", f = "PlayerIndexFragment.kt", l = {}, m = "invokeSuspend")
public final class ji2 extends xh3 implements y31<x90<? super jq3>, Object> {
    public final /* synthetic */ ys2 a;
    public final /* synthetic */ ii2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji2(ys2 ys2Var, ii2 ii2Var, x90<? super ji2> x90Var) {
        super(1, x90Var);
        this.a = ys2Var;
        this.b = ii2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(x90<?> x90Var) {
        return new ji2(this.a, this.b, x90Var);
    }

    @Override // defpackage.y31
    public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
        ji2 ji2Var = (ji2) create(x90Var);
        jq3 jq3Var = jq3.a;
        ji2Var.invokeSuspend(jq3Var);
        return jq3Var;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        jk2.r(obj);
        ys2 ys2Var = this.a;
        BaseLinearLayoutManager baseLinearLayoutManager = this.b.E;
        if (baseLinearLayoutManager == null) {
            kb.m("indexRvLayoutManager");
            throw null;
        }
        ys2Var.a = baseLinearLayoutManager.findLastCompletelyVisibleItemPosition();
        AudioPlayerActivity audioPlayerActivity = this.b.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        if (audioPlayerService.h() <= this.a.a) {
            wh1 wh1Var = this.b.I;
            if (wh1Var != null) {
                wh1Var.b(false);
            }
        } else {
            wh1 wh1Var2 = this.b.I;
            if (wh1Var2 != null) {
                wh1Var2.b(true);
            }
        }
        return jq3.a;
    }
}
