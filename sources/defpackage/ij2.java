package defpackage;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class ij2 {
    public final AudioPlayerService a;
    public final dj2 b;
    public hj2 c;

    public ij2(AudioPlayerService audioPlayerService, dj2 dj2Var) {
        kb.f(audioPlayerService, NotificationCompat.CATEGORY_SERVICE);
        kb.f(dj2Var, "mediaButtons");
        this.a = audioPlayerService;
        this.b = dj2Var;
    }

    public final void a() {
        if (this.a.r()) {
            this.b.c();
            Context baseContext = this.a.getBaseContext();
            kb.e(baseContext, "service.baseContext");
            hj2 hj2Var = new hj2(baseContext);
            this.c = hj2Var;
            NotificationCompat.Builder builderB = hj2Var.b(this.b.b, this.a.m());
            this.a.startForeground(7, builderB != null ? builderB.build() : null);
            AudioPlayerService.a aVar = AudioPlayerService.G;
            AudioPlayerService.H = true;
        }
    }
}
