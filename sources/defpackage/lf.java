package defpackage;

import defpackage.fi2;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class lf extends fp1 implements y31<pe, jq3> {
    public final /* synthetic */ AudioPlayerService a;
    public final /* synthetic */ zn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf(AudioPlayerService audioPlayerService, zn znVar) {
        super(1);
        this.a = audioPlayerService;
        this.b = znVar;
    }

    @Override // defpackage.y31
    public final jq3 invoke(pe peVar) {
        pe peVar2 = peVar;
        kb.f(peVar2, "it");
        int i = peVar2.a;
        if (i == -1) {
            this.a.m().i(fi2.a.d.a);
        } else if (i == 200) {
            AudioPlayerService audioPlayerService = this.a;
            zn znVar = this.b;
            AudioPlayerService.a aVar = AudioPlayerService.G;
            audioPlayerService.x(znVar);
        } else if (i == 432) {
            AudioPlayerService audioPlayerService2 = this.a;
            AudioPlayerService.a aVar2 = AudioPlayerService.G;
            audioPlayerService2.y = audioPlayerService2.l().b(re.class).a(new mf(audioPlayerService2));
            AudioPlayerService audioPlayerService3 = this.a;
            kx3 kx3Var = audioPlayerService3.h;
            if (kx3Var == null) {
                kb.m("workerManager");
                throw null;
            }
            kx3Var.b(audioPlayerService3.d().getId());
        }
        um1 um1Var = this.a.s;
        if (um1Var != null) {
            st0.a(um1Var);
        }
        return jq3.a;
    }
}
