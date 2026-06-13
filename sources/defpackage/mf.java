package defpackage;

import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class mf extends fp1 implements y31<re, jq3> {
    public final /* synthetic */ AudioPlayerService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(AudioPlayerService audioPlayerService) {
        super(1);
        this.a = audioPlayerService;
    }

    @Override // defpackage.y31
    public final jq3 invoke(re reVar) {
        re reVar2 = reVar;
        kb.f(reVar2, "it");
        if (reVar2.a.getId() == this.a.d().getId()) {
            AudioPlayerService audioPlayerService = this.a;
            jp jpVar = reVar2.a;
            audioPlayerService.getClass();
            jpVar.swapAudioFilesOnLocal(jpVar.getAudioFilesOnLocal());
            oi3 oi3Var = audioPlayerService.f;
            if (oi3Var == null) {
                kb.m("appRepository");
                throw null;
            }
            jp jpVarP = ((he0) oi3Var.c).p(audioPlayerService.d().getId());
            if (jpVarP != null) {
                jpVarP.copyServerObject(audioPlayerService.d());
                jpVarP.setCoverUri(audioPlayerService.d().getCoverUri());
                audioPlayerService.l = jpVarP;
            }
            audioPlayerService.x(audioPlayerService.e());
            um1 um1Var = this.a.y;
            if (um1Var != null) {
                st0.a(um1Var);
            }
        }
        return jq3.a;
    }
}
