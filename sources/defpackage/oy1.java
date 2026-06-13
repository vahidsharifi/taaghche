package defpackage;

import androidx.fragment.app.FragmentActivity;
import defpackage.kf;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oy1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                if (mainActivity.z.e().E2()) {
                    mainActivity.f0(true);
                    gf gfVar = mainActivity.O;
                    if (gfVar != null) {
                        AudioPlayerActivity audioPlayerActivity = gfVar.i;
                        kb.c(audioPlayerActivity);
                        AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                        kb.c(audioPlayerService);
                        gfVar.d = audioPlayerService.d().hasAudioFileOnLocal();
                        AudioPlayerService.a aVar = AudioPlayerService.G;
                        if (!AudioPlayerService.H) {
                            kf.a aVar2 = kf.a;
                            if (kf.b == 2) {
                                gfVar.A2(false);
                                return;
                            }
                            return;
                        }
                        gfVar.B2().d(false);
                        gfVar.A2(false);
                        gfVar.E2().a().n().setTranslationY(0.0f);
                        AudioPlayerActivity audioPlayerActivity2 = gfVar.i;
                        kb.c(audioPlayerActivity2);
                        ((MainActivity) audioPlayerActivity2).w0().setPadding(0, 0, 0, 0);
                        AudioPlayerActivity audioPlayerActivity3 = gfVar.i;
                        kb.c(audioPlayerActivity3);
                        AudioPlayerService audioPlayerService2 = audioPlayerActivity3.M;
                        kb.c(audioPlayerService2);
                        audioPlayerService2.m().k();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((dk3) this.b).p.c();
                return;
            case 2:
                IntroSliderActivity introSliderActivity = (IntroSliderActivity) this.b;
                int i2 = IntroSliderActivity.l;
                kb.f(introSliderActivity, "this$0");
                qc3 qc3Var = introSliderActivity.e;
                if (qc3Var == null) {
                    kb.m("slideView");
                    throw null;
                }
                FragmentActivity fragmentActivity = qc3Var.a;
                kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
                IntroSliderActivity introSliderActivity2 = (IntroSliderActivity) fragmentActivity;
                if (qc3Var.n == 222) {
                    introSliderActivity2.R();
                    return;
                }
                return;
            case 3:
                CircularProgressBar.a((CircularProgressBar) this.b);
                return;
            default:
                ((MservicesActivity) this.b).M();
                return;
        }
    }
}
