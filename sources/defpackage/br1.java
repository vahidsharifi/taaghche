package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.common.GoogleApiAvailability;
import defpackage.bh2;
import defpackage.n50;
import defpackage.oh2;
import defpackage.uk0;
import defpackage.xq1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.databinding.DialogCancelableBinding;
import ir.taaghche.generics.base.BaseActivity;
import ir.taaghche.register.base.BaseRegisterActivity;
import ir.taaghche.register.login.LoginFragment;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class br1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ br1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 3;
        int i2 = 0;
        i2 = 0;
        i2 = 0;
        switch (this.a) {
            case 0:
                xq1.h hVar = (xq1.h) this.b;
                int i3 = xq1.h.D;
                hVar.dismiss();
                qk2.x(-hVar.s.getId(), hVar.y);
                ((he0) hVar.p.c).K(hVar.s, new ar1(hVar));
                return;
            case 1:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i4 = SendCommentNewFragment.P;
                sendCommentNewFragment.R2();
                return;
            case 2:
                w00 w00Var = (w00) this.b;
                int i5 = w00.a0;
                w00Var.h.onBackPressed();
                return;
            case 3:
                n50.a aVar = (n50.a) this.b;
                int i6 = n50.a.c;
                kb.f(aVar, "this$0");
                aVar.b.invoke(Integer.valueOf(aVar.getLayoutPosition()));
                return;
            case 4:
                jk0 jk0Var = (jk0) this.b;
                int i7 = jk0.p;
                kb.f(jk0Var, "this$0");
                jk0Var.z2(true);
                jk0Var.dismissAllowingStateLoss();
                jk0Var.A2();
                jk0Var.y2().h(jk0Var.h);
                int i8 = jk0Var.y2().i.d().id;
                int id = jk0Var.g.getId();
                b60 b60Var = jk0Var.h;
                String str = b60Var.comment;
                int i9 = (int) b60Var.rate;
                Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i10 = calendar.get(11);
                int i11 = calendar.get(12);
                StringBuilder sb = new StringBuilder();
                sb.append(i10);
                sb.append(':');
                sb.append(i11);
                kx0.a(i8, id, str, i9, sb.toString());
                return;
            case 5:
                ck0 ck0Var = (ck0) this.b;
                int i12 = ck0.z;
                kb.f(ck0Var, "this$0");
                int i13 = ck0Var.c.i.d().id;
                jp jpVar = ck0Var.j;
                if (jpVar == null) {
                    kb.m("item");
                    throw null;
                }
                kx0.e(i13, jpVar.getId());
                ReadingDeskViewModel readingDeskViewModel = ck0Var.c;
                jp jpVar2 = ck0Var.j;
                if (jpVar2 == null) {
                    kb.m("item");
                    throw null;
                }
                readingDeskViewModel.getClass();
                if (!(jpVar2.matchWithFilter(1)) && ma0.l(ck0Var.b.getRoot().getContext())) {
                    zj0 zj0Var = ck0Var.l;
                    if (zj0Var == null) {
                        kb.m("bookCover");
                        throw null;
                    }
                    zj0Var.W.h0.setVisibility(8);
                }
                ak0 ak0Var = new ak0(ck0Var, null);
                fi0 fi0Var = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new gj0(30L, ak0Var, null), 3);
                return;
            case 6:
                qc3 qc3Var = (qc3) this.b;
                int i14 = qc3.y;
                kb.f(qc3Var, "this$0");
                qc3Var.n = 111;
                FragmentActivity fragmentActivity = qc3Var.a;
                kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
                IntroSliderActivity introSliderActivity = (IntroSliderActivity) fragmentActivity;
                if (wv2.m()) {
                    introSliderActivity.Q();
                    return;
                } else {
                    introSliderActivity.O();
                    return;
                }
            case 7:
                o33 o33Var = (o33) this.b;
                int i15 = o33.B;
                kb.f(o33Var, "this$0");
                o33Var.T2(false, true);
                return;
            case 8:
                hl hlVar = (hl) this.b;
                int i16 = hl.B;
                hlVar.x2();
                return;
            case 9:
                qg2 qg2Var = (qg2) this.b;
                int i17 = qg2.o;
                kb.f(qg2Var, "this$0");
                kb.e(view, "it");
                Context contextRequireContext = qg2Var.requireContext();
                kb.e(contextRequireContext, "requireContext()");
                qg2Var.z2(contextRequireContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f));
                bh2.a aVar2 = qg2Var.j;
                if (aVar2 == null) {
                    kb.m("buttonsListener");
                    throw null;
                }
                aVar2.a(qg2Var, view);
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_speed_change_cancel", new Bundle());
                    return;
                }
                return;
            case 10:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar3 = oh2.H;
                kb.f(oh2Var, "this$0");
                c31 c31Var = oh2Var.B;
                kb.c(c31Var);
                ((BookCoverImageView) c31Var.a.findViewById(R.id.imgControllerCover)).A();
                oh2Var.m3(Build.VERSION.SDK_INT >= 21);
                gh2 gh2Var2 = ug1.a;
                if (gh2Var2 != null) {
                    gh2Var2.c("ply_content_select", new Bundle());
                    return;
                }
                return;
            default:
                LoginFragment loginFragment = (LoginFragment) this.b;
                int i18 = LoginFragment.r;
                kb.f(loginFragment, "this$0");
                loginFragment.y2().K(false, "", uk0.a.C0193a.a);
                final BaseRegisterActivity baseRegisterActivityY2 = loginFragment.y2();
                loginFragment.I2().getClass();
                if (!wv2.m()) {
                    loginFragment.I2().a();
                    return;
                }
                loginFragment.I2().c();
                int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(baseRegisterActivityY2);
                baseRegisterActivityY2.g = iIsGooglePlayServicesAvailable;
                if (iIsGooglePlayServicesAvailable == 0) {
                    i2 = 1;
                } else {
                    String string = baseRegisterActivityY2.getString(R.string.gcm_title);
                    String string2 = baseRegisterActivityY2.getString(R.string.get_play_services_message);
                    String string3 = baseRegisterActivityY2.getString(R.string.get_play_services_title);
                    lr0 lr0Var = new lr0(baseRegisterActivityY2, i);
                    if (!baseRegisterActivityY2.I()) {
                        pi piVarG = baseRegisterActivityY2.G();
                        piVarG.getClass();
                        piVarG.a.a.getInt("GCM_MESSAGE_STATUS", 0);
                        baseRegisterActivityY2.G().a("GCM_MESSAGE_STATUS", 1);
                        DialogCancelableBinding dialogCancelableBindingInflate = DialogCancelableBinding.inflate(baseRegisterActivityY2.getLayoutInflater());
                        kb.e(dialogCancelableBindingInflate, "inflate(layoutInflater)");
                        mc mcVarB = qk3.b();
                        dialogCancelableBindingInflate.dialogFrame.setBackground(mcVarB.F(baseRegisterActivityY2));
                        dialogCancelableBindingInflate.txtDialogTitle.setTextColor(mcVarB.Q1(baseRegisterActivityY2));
                        dialogCancelableBindingInflate.txtDialogDescription.setTextColor(mcVarB.S(baseRegisterActivityY2));
                        dialogCancelableBindingInflate.chboxDontShowMessage.setTextColor(mcVarB.Q1(baseRegisterActivityY2));
                        dialogCancelableBindingInflate.txtDialogDescription.setText(string2);
                        dialogCancelableBindingInflate.txtDialogTitle.setText(string);
                        dialogCancelableBindingInflate.btnDialogOk.setText(string3);
                        dialogCancelableBindingInflate.chboxDontShowMessage.setVisibility(4);
                        Dialog dialog = new Dialog(baseRegisterActivityY2, android.R.style.Theme.Translucent.NoTitleBar);
                        dialog.requestWindowFeature(1);
                        dialog.setCancelable(true);
                        dialog.setContentView(dialogCancelableBindingInflate.getRoot(), new ViewGroup.LayoutParams(-1, -1));
                        dialogCancelableBindingInflate.chboxDontShowMessage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ni
                            public final /* synthetic */ String b = "GCM_MESSAGE_STATUS";

                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                BaseActivity baseActivity = baseRegisterActivityY2;
                                String str2 = this.b;
                                int i19 = BaseActivity.i;
                                kb.f(baseActivity, "this$0");
                                if (z) {
                                    baseActivity.G().a(str2, 2);
                                } else {
                                    baseActivity.G().a(str2, 1);
                                }
                            }
                        });
                        dialogCancelableBindingInflate.btnDialogOk.setOnClickListener(new li(dialog, lr0Var, i2));
                        dialogCancelableBindingInflate.mainLayout.setOnClickListener(new ki(dialog, i2));
                        if (!baseRegisterActivityY2.isFinishing()) {
                            dialog.show();
                        }
                    }
                }
                if (i2 == 0) {
                    loginFragment.y2().F();
                    loginFragment.I2().n.d(new wv1(""));
                    return;
                }
                ActivityResultLauncher<Intent> activityResultLauncher = loginFragment.p;
                if (activityResultLauncher == null) {
                    kb.m("resultLauncher");
                    throw null;
                }
                GoogleSignInClient googleSignInClient = baseRegisterActivityY2.f;
                if (googleSignInClient != null) {
                    activityResultLauncher.launch(googleSignInClient.getSignInIntent());
                    return;
                } else {
                    kb.m("mGoogleSignInClient");
                    throw null;
                }
        }
    }
}
