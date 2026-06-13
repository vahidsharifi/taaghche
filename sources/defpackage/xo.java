package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.xh2;
import defpackage.zx2;
import ir.taaghche.register.otp.OtpFragment;
import ir.taaghche.register.otp.OtpViewModel;
import ir.taaghche.register.otp.OtpViewModel.a;
import ir.taaghche.register.otp.OtpViewModel.c;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xo implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xo(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String str;
        String strD = "";
        int i = 1;
        switch (this.a) {
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i2 = xq1.K;
                xq1Var.F2();
                break;
            case 2:
                je jeVar = (je) this.b;
                jeVar.o.k = true;
                jeVar.m.k = true;
                jeVar.n.k = true;
                jeVar.p.k = true;
                jeVar.l.w();
                break;
            case 3:
                ((dk3) this.b).q.c();
                break;
            case 4:
                g10 g10Var = (g10) this.b;
                int i3 = g10.y;
                g10Var.getClass();
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", g10Var.h.getPackageName(), null));
                g10Var.h.startActivity(intent);
                break;
            case 5:
                gk0 gk0Var = (gk0) this.b;
                int i4 = gk0.U;
                kb.f(gk0Var, "this$0");
                new qj0(gk0Var.O, gk0Var.P).show(gk0Var.getParentFragmentManager(), "DeskBookConfirmDialogTag");
                break;
            case 6:
                mq2 mq2Var = (mq2) this.b;
                int i5 = mq2.l;
                kb.f(mq2Var, "this$0");
                mq2Var.e();
                break;
            case 7:
                i53 i53Var = (i53) this.b;
                if (i53Var.m.dialogSearchEditText.getText() == null || i53Var.m.dialogSearchEditText.getText().toString().equalsIgnoreCase("")) {
                    i53Var.closeEveryThings();
                } else {
                    i53Var.m.dialogSearchEditText.setText("");
                }
                break;
            case 8:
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
                break;
            default:
                OtpFragment otpFragment = (OtpFragment) this.b;
                int i6 = OtpFragment.A;
                kb.f(otpFragment, "this$0");
                if (!otpFragment.s) {
                    OtpViewModel otpViewModelK2 = otpFragment.K2();
                    otpViewModelK2.getClass();
                    if (!wv2.m()) {
                        otpViewModelK2.a();
                    } else {
                        String str2 = otpViewModelK2.n.get();
                        if (str2 != null && (string = eg3.M(str2).toString()) != null) {
                            strD = string;
                        }
                        otpViewModelK2.r.setValue(new ht0<>(new zx2.a(true)));
                        if (!tf3.g(strD)) {
                            strD = tf3.d(strD);
                        }
                        xa2<ox2<cp3>> xa2VarB = otpViewModelK2.g.f().b(new bp3(strD, true));
                        kb.f(xa2VarB, "<this>");
                        xa2<ox2<cp3>> xa2VarH = xa2VarB.d(v5.a()).h(c23.c);
                        gp1 gp1Var = new gp1(otpViewModelK2.new c(), new t20(otpViewModelK2, i));
                        xa2VarH.f(gp1Var);
                        m70 m70Var = otpViewModelK2.a;
                        if (m70Var != null) {
                            m70Var.a(gp1Var);
                        }
                    }
                } else {
                    OtpViewModel otpViewModelK22 = otpFragment.K2();
                    String strValueOf = String.valueOf(otpFragment.I2().edtOtp.getText());
                    otpViewModelK22.getClass();
                    if (!wv2.m()) {
                        otpViewModelK22.a();
                    } else {
                        otpViewModelK22.s.setValue(new ht0<>(new zx2.a(true)));
                        g1 g1VarD = otpViewModelK22.h.d();
                        String str3 = g1VarD.phone;
                        if (str3 != null && (str = g1VarD.email) != null) {
                            str3 = str;
                        }
                        if (str3 != null) {
                            xa2<ox2<s51>> xa2VarJ = otpViewModelK22.g.f().j(new x80(str3));
                            kb.f(xa2VarJ, "<this>");
                            xa2<ox2<s51>> xa2VarH2 = xa2VarJ.d(v5.a()).h(c23.c);
                            gp1 gp1Var2 = new gp1(otpViewModelK22.new a(strValueOf), new od2(otpViewModelK22, 0));
                            xa2VarH2.f(gp1Var2);
                            m70 m70Var2 = otpViewModelK22.a;
                            if (m70Var2 != null) {
                                m70Var2.a(gp1Var2);
                            }
                        }
                    }
                }
                break;
        }
    }
}
