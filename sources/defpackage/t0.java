package defpackage;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import defpackage.oh2;
import ir.mservices.mybook.databinding.DialogFragmentSelectInterestBinding;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t0 implements Observer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ t0(Fragment fragment, int i) {
        this.a = i;
        this.b = fragment;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                ((v0) this.b).N2((mc) obj);
                return;
            case 1:
                g63 g63Var = (g63) this.b;
                Boolean bool = (Boolean) obj;
                int i = g63.y;
                kb.f(g63Var, "this$0");
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = g63Var.k;
                if (dialogFragmentSelectInterestBinding == null) {
                    kb.m("binding");
                    throw null;
                }
                ButtonWithLoading buttonWithLoading = dialogFragmentSelectInterestBinding.registerInterest;
                kb.e(bool, "enable");
                buttonWithLoading.setEnabled(bool.booleanValue());
                return;
            default:
                oh2 oh2Var = (oh2) this.b;
                mc mcVar = (mc) obj;
                oh2.a aVar = oh2.H;
                kb.f(oh2Var, "this$0");
                kb.f(mcVar, "appTheme");
                oh2Var.k = mcVar;
                oh2Var.r3();
                return;
        }
    }
}
