package defpackage;

import android.view.View;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.xh2;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.selectgenre.SelectGenreViewModel;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.taaghche.register.bottomSheet.ContactNotFoundBottomSheet;
import ir.taaghche.register.otp.OtpFragment;
import ir.taaghche.register.otp.OtpViewModel;
import ir.taaghche.register.otp.OtpViewModel.b;
import ir.taaghche.register.otp.OtpViewModel.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uq1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uq1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                xq1 xq1Var = (xq1) this.b;
                xq1Var.J.D0(new rq1(xq1Var), null);
                return;
            case 1:
                ((dk3) this.b).n.c();
                return;
            case 2:
                g10 g10Var = (g10) this.b;
                int i3 = g10.y;
                ActivityCompat.requestPermissions(g10Var.h, g10Var.r, 1115);
                return;
            case 3:
                gk0 gk0Var = (gk0) this.b;
                int i4 = gk0.U;
                kb.f(gk0Var, "this$0");
                gk0Var.K2().k(gk0Var.O, gk0Var.P, false, true);
                return;
            case 4:
                g63 g63Var = (g63) this.b;
                int i5 = g63.y;
                kb.f(g63Var, "this$0");
                kb.e(view, Promotion.ACTION_VIEW);
                if (!wv2.m()) {
                    Toast.makeText(g63Var.a, R.string.network_error, 0).show();
                    return;
                }
                SelectGenreViewModel selectGenreViewModelY2 = g63Var.y2();
                y51 y51Var = g63Var.j;
                if (y51Var == null) {
                    kb.m("response");
                    throw null;
                }
                if (((ArrayList) selectGenreViewModelY2.b(y51Var)).isEmpty()) {
                    return;
                }
                g63Var.y2().getClass();
                if (wv2.l()) {
                    SelectGenreViewModel selectGenreViewModelY22 = g63Var.y2();
                    y51 y51Var2 = g63Var.j;
                    if (y51Var2 != null) {
                        selectGenreViewModelY22.a(y51Var2);
                        return;
                    } else {
                        kb.m("response");
                        throw null;
                    }
                }
                FragmentActivity fragmentActivity = g63Var.a;
                if (fragmentActivity instanceof IntroSliderActivity) {
                    kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
                    ((IntroSliderActivity) fragmentActivity).P(false, false);
                    return;
                } else {
                    if (fragmentActivity instanceof MainActivity) {
                        kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
                        ((MainActivity) fragmentActivity).W0(false);
                        return;
                    }
                    return;
                }
            case 5:
                i53 i53Var = (i53) this.b;
                int i6 = i53.p;
                i53Var.closeEveryThings();
                return;
            case 6:
                xh2 xh2Var = (xh2) this.b;
                xh2.a aVar = xh2.D;
                kb.f(xh2Var, "this$0");
                mp1 mp1Var = xh2Var.B;
                kb.c(mp1Var);
                ConstraintLayout constraintLayout = mp1Var.a;
                kb.e(constraintLayout, "guideBinding.root");
                xh2Var.c3(constraintLayout);
                lp1 lp1Var = xh2Var.A;
                kb.c(lp1Var);
                ConstraintLayout constraintLayout2 = lp1Var.a;
                kb.e(constraintLayout2, "controlBinding.root");
                xh2Var.b3(constraintLayout2);
                return;
            case 7:
                ContactNotFoundBottomSheet contactNotFoundBottomSheet = (ContactNotFoundBottomSheet) this.b;
                int i7 = ContactNotFoundBottomSheet.r;
                kb.f(contactNotFoundBottomSheet, "this$0");
                contactNotFoundBottomSheet.B2().e();
                if (contactNotFoundBottomSheet.o) {
                    contactNotFoundBottomSheet.B2().f(contactNotFoundBottomSheet.p, false);
                } else {
                    contactNotFoundBottomSheet.B2().f(contactNotFoundBottomSheet.p, true);
                }
                contactNotFoundBottomSheet.dismissAllowingStateLoss();
                return;
            default:
                OtpFragment otpFragment = (OtpFragment) this.b;
                int i8 = OtpFragment.A;
                kb.f(otpFragment, "this$0");
                if (otpFragment.s) {
                    OtpViewModel otpViewModelK2 = otpFragment.K2();
                    String strValueOf = String.valueOf(otpFragment.I2().edtOtp.getText());
                    String str = otpFragment.y;
                    otpViewModelK2.getClass();
                    kb.f(str, "password");
                    if (!wv2.m()) {
                        otpViewModelK2.a();
                        return;
                    }
                    otpViewModelK2.t.setValue(new ht0<>(new zx2.a(true)));
                    String strA = wv2.a(str);
                    kb.e(strA, "SHA1(password)");
                    xa2<ox2<s51>> xa2VarC = otpViewModelK2.g.f().c(new s82(strValueOf, strA));
                    kb.f(xa2VarC, "<this>");
                    xa2<ox2<s51>> xa2VarH = xa2VarC.d(v5.a()).h(c23.c);
                    gp1 gp1Var = new gp1(otpViewModelK2.new d(), new n9(otpViewModelK2, 2));
                    xa2VarH.f(gp1Var);
                    m70 m70Var = otpViewModelK2.a;
                    if (m70Var != null) {
                        m70Var.a(gp1Var);
                        return;
                    }
                    return;
                }
                if (otpFragment.o) {
                    OtpViewModel otpViewModelK22 = otpFragment.K2();
                    otpViewModelK22.getClass();
                    if (!wv2.m()) {
                        otpViewModelK22.a();
                        return;
                    }
                    otpViewModelK22.c();
                    otpViewModelK22.q.setValue(new ht0<>(new zx2.a(true)));
                    xa2<ox2<c92>> xa2VarD = otpViewModelK22.g.f().d(new kd2(String.valueOf(otpViewModelK22.n.get()), String.valueOf(otpViewModelK22.o.get())));
                    kb.f(xa2VarD, "<this>");
                    xa2<ox2<c92>> xa2VarH2 = xa2VarD.d(v5.a()).h(c23.c);
                    gp1 gp1Var2 = new gp1(otpViewModelK22.new b(otpViewModelK22.h(true)), new nd2(otpViewModelK22, i2));
                    xa2VarH2.f(gp1Var2);
                    m70 m70Var2 = otpViewModelK22.a;
                    if (m70Var2 != null) {
                        m70Var2.a(gp1Var2);
                        return;
                    }
                    return;
                }
                OtpViewModel otpViewModelK23 = otpFragment.K2();
                otpViewModelK23.getClass();
                if (!wv2.m()) {
                    otpViewModelK23.a();
                    return;
                }
                otpViewModelK23.c();
                otpViewModelK23.q.setValue(new ht0<>(new zx2.a(true)));
                xa2<ox2<c92>> xa2VarG = otpViewModelK23.g.f().g(new kd2(String.valueOf(otpViewModelK23.n.get()), String.valueOf(otpViewModelK23.o.get())));
                kb.f(xa2VarG, "<this>");
                xa2<ox2<c92>> xa2VarH3 = xa2VarG.d(v5.a()).h(c23.c);
                gp1 gp1Var3 = new gp1(otpViewModelK23.new b(otpViewModelK23.h(false)), new s20(otpViewModelK23, i));
                xa2VarH3.f(gp1Var3);
                m70 m70Var3 = otpViewModelK23.a;
                if (m70Var3 != null) {
                    m70Var3.a(gp1Var3);
                    return;
                }
                return;
        }
    }
}
