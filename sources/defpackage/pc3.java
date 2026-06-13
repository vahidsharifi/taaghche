package defpackage;

import androidx.fragment.app.FragmentActivity;
import ir.mservices.mybook.slider.IntroSliderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class pc3 extends fp1 implements y31<i83, jq3> {
    public final /* synthetic */ qc3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc3(qc3 qc3Var) {
        super(1);
        this.a = qc3Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(i83 i83Var) {
        kb.f(i83Var, "it");
        qc3 qc3Var = this.a;
        qc3Var.getClass();
        if (wv2.m()) {
            FragmentActivity fragmentActivity = qc3Var.a;
            kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
            IntroSliderActivity introSliderActivity = (IntroSliderActivity) fragmentActivity;
            if (introSliderActivity.i != null) {
                introSliderActivity.unregisterReceiver(introSliderActivity.M());
            }
            int i = qc3Var.n;
            if (i == 111) {
                introSliderActivity.Q();
            } else if (i == 222) {
                introSliderActivity.R();
            } else if (i == 333 && !wv2.l()) {
                introSliderActivity.P(false, true);
            }
        }
        return jq3.a;
    }
}
