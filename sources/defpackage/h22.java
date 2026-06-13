package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.util.MimeTypes;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class h22 extends ContentObserver {
    public final AudioPlayerService a;
    public boolean b;
    public final AudioManager c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h22(AudioPlayerService audioPlayerService) {
        super(new Handler(Looper.getMainLooper()));
        kb.f(audioPlayerService, "playerService");
        this.a = audioPlayerService;
        Object systemService = audioPlayerService.getBaseContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        kb.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.c = (AudioManager) systemService;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean z2 = this.c.getStreamVolume(3) == 0;
        this.b = z2;
        if (z2) {
            AudioPlayerService.a aVar = AudioPlayerService.G;
            if (AudioPlayerService.H) {
                this.a.m().k();
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_content_back", new Bundle());
                    return;
                }
                return;
            }
        }
        Context baseContext = this.a.getBaseContext();
        kb.e(baseContext, "playerService.baseContext");
        baseContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("VolumeDialogDisplay", false).apply();
    }
}
