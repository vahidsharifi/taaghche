package ir.taaghche.player.receiver;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.KeyEvent;
import defpackage.kb;
import defpackage.ug1;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaButtonsReceiver extends Hilt_MediaButtonsReceiver {
    public final AudioPlayerService c;

    public MediaButtonsReceiver(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.c = audioPlayerService;
    }

    @Override // ir.taaghche.player.receiver.Hilt_MediaButtonsReceiver, ir.taaghche.downloader.service.HiltBroadcastReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kb.f(context, "context");
        kb.f(intent, "intent");
        super.onReceive(context, intent);
        Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (parcelableExtra != null) {
            KeyEvent keyEvent = (KeyEvent) parcelableExtra;
            if (keyEvent.getAction() != 0) {
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 79) {
                AudioPlayerService audioPlayerService = this.c;
                audioPlayerService.z("headphone");
                audioPlayerService.m().r();
                return;
            }
            switch (keyCode) {
                case 85:
                    AudioPlayerService.a aVar = AudioPlayerService.G;
                    if (AudioPlayerService.H) {
                        AudioPlayerService audioPlayerService2 = this.c;
                        audioPlayerService2.z("lock_screen");
                        audioPlayerService2.m().r();
                    }
                    break;
                case 86:
                    this.c.w();
                    ug1.j("lock_screen");
                    break;
                case 87:
                    AudioPlayerService.a aVar2 = AudioPlayerService.G;
                    if (AudioPlayerService.H) {
                        this.c.m().m();
                        ug1.f("lock_screen");
                    }
                    break;
                case 88:
                    AudioPlayerService.a aVar3 = AudioPlayerService.G;
                    if (AudioPlayerService.H) {
                        this.c.m().n();
                        ug1.e("lock_screen");
                    }
                    break;
            }
        }
    }
}
