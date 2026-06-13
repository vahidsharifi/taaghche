package defpackage;

import android.widget.FrameLayout;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class yh2 extends fc2 {
    public final /* synthetic */ xh2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh2(xh2 xh2Var, AudioPlayerActivity audioPlayerActivity) {
        super(audioPlayerActivity);
        this.i = xh2Var;
    }

    @Override // defpackage.fc2
    public final FrameLayout b() {
        lp1 lp1Var = this.i.A;
        kb.c(lp1Var);
        FrameLayout frameLayout = (FrameLayout) lp1Var.a.findViewById(R.id.vDrivingControlTouchZone);
        kb.e(frameLayout, "controlBinding.root.vDrivingControlTouchZone");
        return frameLayout;
    }
}
