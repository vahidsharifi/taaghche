package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lg3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lg3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((StyledPlayerControlView) this.b).onFullScreenButtonClicked(view);
                return;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.x0(false, true);
                return;
            case 2:
                xq1 xq1Var = (xq1) this.b;
                int i2 = xq1.K;
                xq1Var.G2();
                return;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i3 = SendCommentNewFragment.P;
                sendCommentNewFragment.R2();
                return;
            case 4:
                w00 w00Var = ((z00) this.b).a.b;
                ad adVar = w00Var.z;
                if (adVar != null) {
                    ((MainActivity) w00Var.h).P0(adVar);
                    return;
                }
                return;
            case 5:
                es1 es1Var = (es1) this.b;
                int i4 = es1.x0;
                ((MainActivity) es1Var.h).U0(4, es1Var.getResources().getString(R.string.sample));
                return;
            case 6:
                qc3 qc3Var = (qc3) this.b;
                int i5 = qc3.y;
                kb.f(qc3Var, "this$0");
                qc3Var.n = 333;
                FragmentActivity fragmentActivity = qc3Var.a;
                kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
                IntroSliderActivity introSliderActivity = (IntroSliderActivity) fragmentActivity;
                if (!wv2.m()) {
                    introSliderActivity.O();
                    return;
                } else {
                    if (wv2.l()) {
                        return;
                    }
                    introSliderActivity.P(false, true);
                    return;
                }
            case 7:
                jr1 jr1Var = (jr1) this.b;
                if (jr1Var.n.isAudioBook()) {
                    jr1Var.e.s(jr1Var.n);
                    jr1Var.e.j();
                } else {
                    jr1Var.d.h(jr1Var.n, false, false, false, false, true, null);
                    jr1Var.d.e();
                }
                jr1Var.f.getClass();
                AudioPlayerService.a aVar = AudioPlayerService.G;
                if (AudioPlayerService.H) {
                    jr1Var.f.j0();
                    jr1Var.f.i0();
                    return;
                }
                return;
            case 8:
                qg2 qg2Var = (qg2) this.b;
                int i6 = qg2.o;
                kb.f(qg2Var, "this$0");
                float f = (((int) (10 * qg2Var.m)) + 1) / 10.0f;
                if (f <= 3.0f) {
                    qg2Var.m = f;
                    qg2Var.z2(f);
                    qg2Var.C2(qg2Var.m);
                }
                ug1.i("plus", qg2Var.m);
                return;
            case 9:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar2 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.l3(Build.VERSION.SDK_INT >= 21);
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_driving_select", new Bundle());
                    return;
                }
                return;
            default:
                wh1 wh1Var = (wh1) this.b;
                int i7 = wh1.e;
                kb.f(wh1Var, "this$0");
                ii2 ii2Var = wh1Var.c;
                if (ii2Var == null) {
                    kb.m("parentFragment");
                    throw null;
                }
                xl1 xl1Var = wh1Var.a;
                if (xl1Var == null) {
                    kb.m("binding");
                    throw null;
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) xl1Var.a.findViewById(R.id.imgIndexRowPlayPause);
                kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
                ii2Var.V0(appCompatImageView);
                return;
        }
    }
}
