package defpackage;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jp0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jp0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                lp0 lp0Var = (lp0) this.b;
                int i = lp0.s;
                MservicesActivity mservicesActivity = lp0Var.h;
                if (mservicesActivity instanceof MainActivity) {
                    ((MainActivity) mservicesActivity).D0(null, lp0Var.p);
                }
                break;
            case 1:
                fs2 fs2Var = (fs2) this.b;
                int i2 = fs2.T;
                kb.f(fs2Var, "this$0");
                if (fs2Var.O.isAudioBook()) {
                    fs2Var.K2().a().s(fs2Var.O);
                    fs2Var.K2().a().j();
                } else {
                    fs2Var.K2().b().h(fs2Var.O, false, false, false, false, true, null);
                    fs2Var.K2().b().e();
                }
                fs2Var.J.getClass();
                AudioPlayerService.a aVar = AudioPlayerService.G;
                if (AudioPlayerService.H) {
                    fs2Var.J.j0();
                    fs2Var.J.i0();
                }
                break;
            case 2:
                w00 w00Var = (w00) this.b;
                int i3 = w00.a0;
                ActivityCompat.requestPermissions(w00Var.h, w00Var.P, 1115);
                break;
            case 3:
                vj0 vj0Var = (vj0) this.b;
                int i4 = vj0.e;
                kb.f(vj0Var, "this$0");
                vj0Var.d.i1(vj0Var.getAdapterPosition(), view);
                break;
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar2 = oh2.H;
                kb.f(oh2Var, "this$0");
                Integer numValueOf = Integer.valueOf(R.drawable.ic_player_pause);
                Integer numValueOf2 = Integer.valueOf(R.drawable.ic_player_play);
                c31 c31Var = oh2Var.B;
                kb.c(c31Var);
                oh2Var.Q2(numValueOf, numValueOf2, "control", (AppCompatImageView) c31Var.a.findViewById(R.id.imgPlayPause));
                break;
        }
    }
}
