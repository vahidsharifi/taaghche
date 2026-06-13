package defpackage;

import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: renamed from: if, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class Cif extends fp1 implements y31<ve, jq3> {
    public final /* synthetic */ gf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(gf gfVar) {
        super(1);
        this.a = gfVar;
    }

    @Override // defpackage.y31
    public final jq3 invoke(ve veVar) {
        kb.f(veVar, "it");
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModelE2 = this.a.E2();
        AudioPlayerActivity audioPlayerActivity = this.a.i;
        kb.c(audioPlayerActivity);
        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
        kb.c(audioPlayerService);
        audioPlayerFragmentViewModelE2.h(audioPlayerService.d());
        return jq3.a;
    }
}
