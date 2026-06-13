package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import ir.mservices.mybook.slider.IntroSliderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class oc3 extends fp1 implements y31<mw1, jq3> {
    public final /* synthetic */ qc3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(qc3 qc3Var) {
        super(1);
        this.a = qc3Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(mw1 mw1Var) {
        kb.f(mw1Var, "it");
        qc3 qc3Var = this.a;
        int i = qc3Var.o;
        qc3Var.o = i + 1;
        if (i == 0) {
            FragmentActivity activity = qc3Var.getActivity();
            kb.d(activity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
            ((IntroSliderActivity) activity).P(false, true);
            new Handler(Looper.getMainLooper()).postDelayed(new my1(this.a, 3), 1000L);
        }
        return jq3.a;
    }
}
