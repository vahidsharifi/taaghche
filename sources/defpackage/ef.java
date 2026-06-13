package defpackage;

import android.os.Handler;
import android.os.Looper;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class ef extends fp1 implements y31<ne3, jq3> {
    public final /* synthetic */ AudioPlayerActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(AudioPlayerActivity audioPlayerActivity) {
        super(1);
        this.a = audioPlayerActivity;
    }

    @Override // defpackage.y31
    public final jq3 invoke(ne3 ne3Var) {
        ne3 ne3Var2 = ne3Var;
        kb.f(ne3Var2, "it");
        AudioPlayerService.a aVar = AudioPlayerService.G;
        if (AudioPlayerService.H && ne3Var2.b != 3 && ne3Var2.d) {
            AudioPlayerService audioPlayerService = this.a.M;
            kb.c(audioPlayerService);
            if (audioPlayerService.d().isBorrowed()) {
                new Handler(Looper.getMainLooper()).postDelayed(new ud2(this.a, 9), 1500L);
            }
        }
        return jq3.a;
    }
}
