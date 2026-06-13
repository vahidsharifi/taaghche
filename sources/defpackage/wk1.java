package defpackage;

import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentInvitationLinkBinding;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wk1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wk1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                NoConnectionLayoutBinding noConnectionLayoutBinding = (NoConnectionLayoutBinding) this.b;
                bl1 bl1Var = (bl1) this.c;
                int i = bl1.A;
                kb.f(noConnectionLayoutBinding, "$this_with");
                kb.f(bl1Var, "this$0");
                noConnectionLayoutBinding.retry.c();
                bl1Var.P2().getClass();
                if (wv2.m()) {
                    if (bl1Var.P2().g.getValue() != null) {
                        FrameLayout frameLayout = bl1Var.s;
                        if (frameLayout != null) {
                            frameLayout.removeAllViews();
                        }
                        bl1Var.Q2();
                        FrameLayout frameLayout2 = bl1Var.s;
                        if (frameLayout2 != null) {
                            FragmentInvitationLinkBinding fragmentInvitationLinkBinding = bl1Var.q;
                            if (fragmentInvitationLinkBinding == null) {
                                kb.m("binding");
                                throw null;
                            }
                            frameLayout2.addView(fragmentInvitationLinkBinding.getRoot());
                        }
                        mc mcVarB = qk3.b();
                        kb.e(mcVarB, "getCurrentTheme()");
                        bl1Var.N2(mcVarB);
                    } else {
                        bl1Var.P2().c();
                    }
                }
                new Handler().postDelayed(new lu1(noConnectionLayoutBinding, 4), 300L);
                return;
            default:
                st1 st1Var = (st1) this.b;
                qs1 qs1Var = (qs1) this.c;
                kb.f(st1Var, "this$0");
                MainActivity mainActivity = st1Var.b;
                es1 es1VarO0 = mainActivity.o0(-1);
                es1VarO0.z3(-1, qs1Var.getTitle(), qs1Var.getId());
                mainActivity.V(es1VarO0);
                return;
        }
    }
}
