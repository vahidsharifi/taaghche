package defpackage;

import android.os.CountDownTimer;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class u4 {
    public final AudioPlayerService a;
    public CountDownTimer b;

    public u4(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.a = audioPlayerService;
    }
}
