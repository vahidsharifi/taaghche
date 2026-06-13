package defpackage;

import android.os.Bundle;
import android.os.CountDownTimer;
import defpackage.oh2;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class sh2 extends fp1 implements m41<String, Bundle, jq3> {
    public final /* synthetic */ oh2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh2(oh2 oh2Var) {
        super(2);
        this.a = oh2Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(String str, Bundle bundle) {
        String str2 = str;
        Bundle bundle2 = bundle;
        kb.f(str2, "key");
        kb.f(bundle2, "bundle");
        if (kb.a(str2, "TurnOffDialogListenerKey")) {
            int i = bundle2.getInt("ResultBundleKey");
            AudioPlayerActivity audioPlayerActivity = this.a.i;
            kb.c(audioPlayerActivity);
            audioPlayerActivity.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putInt("TurnOffAlarmResultKey", i).apply();
            if (i == -2) {
                oh2 oh2Var = this.a;
                oh2.a aVar = oh2.H;
                oh2Var.a3(true);
                oh2Var.s3();
                AudioPlayerActivity audioPlayerActivity2 = oh2Var.i;
                kb.c(audioPlayerActivity2);
                if (audioPlayerActivity2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("CdTimerActiveKey", false)) {
                    AudioPlayerActivity audioPlayerActivity3 = oh2Var.i;
                    kb.c(audioPlayerActivity3);
                    AudioPlayerService audioPlayerService = audioPlayerActivity3.M;
                    kb.c(audioPlayerService);
                    audioPlayerService.b();
                }
                AudioPlayerActivity audioPlayerActivity4 = oh2Var.i;
                kb.c(audioPlayerActivity4);
                audioPlayerActivity4.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("CdTimerActiveKey", true).apply();
            } else if (i != -1) {
                oh2 oh2Var2 = this.a;
                oh2.a aVar2 = oh2.H;
                AudioPlayerActivity audioPlayerActivity5 = oh2Var2.i;
                kb.c(audioPlayerActivity5);
                if (audioPlayerActivity5.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getBoolean("CdTimerActiveKey", false)) {
                    AudioPlayerActivity audioPlayerActivity6 = oh2Var2.i;
                    kb.c(audioPlayerActivity6);
                    AudioPlayerService audioPlayerService2 = audioPlayerActivity6.M;
                    kb.c(audioPlayerService2);
                    audioPlayerService2.c();
                    AudioPlayerActivity audioPlayerActivity7 = oh2Var2.i;
                    kb.c(audioPlayerActivity7);
                    AudioPlayerService audioPlayerService3 = audioPlayerActivity7.M;
                    kb.c(audioPlayerService3);
                    audioPlayerService3.a();
                }
                long j = i;
                AudioPlayerActivity audioPlayerActivity8 = oh2Var2.i;
                kb.c(audioPlayerActivity8);
                AudioPlayerService audioPlayerService4 = audioPlayerActivity8.M;
                kb.c(audioPlayerService4);
                u4 u4Var = (u4) audioPlayerService4.o.getValue();
                u4Var.getClass();
                CountDownTimer countDownTimerStart = new t4(j, u4Var).start();
                kb.e(countDownTimerStart, "fun setCDAlarm(timeMilli…}\n        }.start()\n    }");
                u4Var.b = countDownTimerStart;
                oh2Var2.a3(true);
                AudioPlayerActivity audioPlayerActivity9 = oh2Var2.i;
                kb.c(audioPlayerActivity9);
                audioPlayerActivity9.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("CdTimerActiveKey", true).apply();
                AudioPlayerActivity audioPlayerActivity10 = oh2Var2.i;
                kb.c(audioPlayerActivity10);
                AudioPlayerService audioPlayerService5 = audioPlayerActivity10.M;
                kb.c(audioPlayerService5);
                audioPlayerService5.f().b(j, oh2Var2);
            } else {
                oh2 oh2Var3 = this.a;
                oh2.a aVar3 = oh2.H;
                AudioPlayerActivity audioPlayerActivity11 = oh2Var3.i;
                kb.c(audioPlayerActivity11);
                AudioPlayerService audioPlayerService6 = audioPlayerActivity11.M;
                kb.c(audioPlayerService6);
                audioPlayerService6.c();
                oh2Var3.a3(false);
            }
        }
        return jq3.a;
    }
}
