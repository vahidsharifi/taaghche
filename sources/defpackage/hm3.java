package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import defpackage.ii2;
import defpackage.jh2;
import ir.taaghche.generics.base.BaseActivity;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.register.RegisterActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hm3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hm3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((km3) this.b).d();
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i = xq1.K;
                xq1Var.dismiss();
                if (xq1Var.H != null) {
                    ic.l("purchase");
                    xq1Var.H.onClick(view);
                    return;
                }
                return;
            case 2:
                lb0 lb0Var = (lb0) this.b;
                kb.f(lb0Var, "this$0");
                Runnable runnable = lb0Var.c;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                tj3 tj3Var = (tj3) this.b;
                int i2 = tj3.G;
                tj3Var.getClass();
                if (wv2.m()) {
                    tj3Var.S2();
                    tj3Var.T2();
                    return;
                }
                return;
            case 4:
                BaseActivity baseActivity = (BaseActivity) this.b;
                int i3 = BaseActivity.i;
                kb.f(baseActivity, "this$0");
                Dialog dialog = baseActivity.c;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                } else {
                    kb.m("messageDialog");
                    throw null;
                }
            case 5:
                ((MservicesActivity) this.b).y.dismiss();
                return;
            case 6:
                jh2 jh2Var = (jh2) this.b;
                int i4 = jh2.k;
                kb.f(jh2Var, "this$0");
                jh2.a aVar = jh2Var.i;
                if (aVar == null) {
                    kb.m("mCallback");
                    throw null;
                }
                kb.e(view, "it");
                aVar.k(view, jh2Var);
                return;
            case 7:
                ii2 ii2Var = (ii2) this.b;
                ii2.a aVar2 = ii2.K;
                kb.f(ii2Var, "this$0");
                FragmentManager parentFragmentManager = ii2Var.getParentFragmentManager();
                jp jpVarB3 = ii2Var.b3();
                hh2 hh2Var = new hh2();
                Bundle bundle = new Bundle();
                bundle.putSerializable("ArgsActiveBookKey", jpVarB3);
                hh2Var.setArguments(bundle);
                hh2Var.show(parentFragmentManager, hh2Var.getTag());
                return;
            default:
                lt2 lt2Var = (lt2) this.b;
                int i5 = lt2.n;
                kb.f(lt2Var, "this$0");
                lt2Var.k = true;
                RegisterActivity.a aVar3 = RegisterActivity.z;
                FragmentActivity fragmentActivityRequireActivity = lt2Var.requireActivity();
                kb.e(fragmentActivityRequireActivity, "requireActivity()");
                RegisterActivity.z.a(fragmentActivityRequireActivity, false, false, false, null);
                lt2Var.dismissAllowingStateLoss();
                return;
        }
    }
}
