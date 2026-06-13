package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import defpackage.dg1;
import ir.mservices.mybook.BuildConfig;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentAccountBinding;
import ir.mservices.mybook.viewholder.ProfileViewHolder;
import ir.mservices.presentation.components.ThemeLayout;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public class v0 extends x91 implements f8, dg1.c {
    public static final c H = new c();
    public static final c I = new c();
    public m62<xr3> B;
    public m62<xr3> C;
    public mm2 q;
    public FragmentAccountBinding s;
    public View y;
    public ProfileViewHolder z;
    public final n70 p = new n70();
    public final b r = new b();
    public int A = 0;
    public boolean D = true;
    public boolean E = false;
    public boolean F = false;
    public final a G = new a();

    public class a implements el2 {
        @Override // defpackage.el2
        public final void a() {
        }
    }

    public class b {
        public b() {
        }
    }

    public static class c extends pc0<Bitmap> {
        @Override // defpackage.mj3
        public final /* bridge */ /* synthetic */ void e(@NonNull Object obj) {
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public static void P2(v0 v0Var) {
        v0Var.s.accountIncreaseWalletBtn.a();
    }

    @Override // defpackage.t42
    public final int B2(mc mcVar) {
        return !this.E ? mcVar.j0(this.h) : mcVar.Q0(this.h);
    }

    @Override // defpackage.f8
    public final void J0() {
        this.s.accountProfileImage.setVisibility(0);
    }

    @Override // defpackage.t42
    public final void J2(boolean z) {
        this.A = 0;
        this.s.appbar.i(true, false, true);
        this.s.nested.scrollTo(0, 0);
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.y.setBackgroundColor(mcVar.N1(this.h));
        this.s.view1.setBackground(mcVar.t(this.h));
        this.s.profileBorder.setAlpha(mcVar.a2());
        this.s.accountIncreaseWalletBtn.setBackground(mcVar.h2(this.h));
        this.s.accountIncreaseWalletBtn.setProgressBarColor(mcVar.C1(this.h));
        this.s.accountIncreaseWalletBtn.setTextColor(mcVar.D1(this.h));
        this.s.view2.setBackgroundColor(mcVar.B(this.h));
        this.s.view3.setBackgroundColor(mcVar.B(this.h));
        this.s.view4.setBackgroundColor(mcVar.B(this.h));
        this.s.view5.setBackgroundColor(mcVar.B(this.h));
        this.s.accountPhonePanel.setBackground(mcVar.v0(this.h));
        this.s.accountPhoneImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountPhoneLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountPhone.setTextColor(mcVar.S(this.h));
        this.s.accountPhoneArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountEmailPanel.setBackground(mcVar.v0(this.h));
        this.s.accountEmailImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountEmailLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountEmail.setTextColor(mcVar.S(this.h));
        this.s.accountEmailArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountUserNamePanel.setBackground(mcVar.v0(this.h));
        this.s.accountUserNameImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountUserNameLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountUserName.setTextColor(mcVar.S(this.h));
        this.s.accountUserNameArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountChangePassPanel.setBackground(mcVar.v0(this.h));
        this.s.accountChangePassImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountChangePassLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountChangePassArrow.setColorFilter(mcVar.f2(this.h));
        this.s.deviceManagementPanel.setBackground(mcVar.v0(this.h));
        this.s.deviceManagementImage.setColorFilter(mcVar.F1(this.h));
        this.s.deviceManagementLabel.setTextColor(mcVar.Q1(this.h));
        this.s.deviceManagementArrow.setColorFilter(mcVar.f2(this.h));
        this.s.reportCardBtn.setBackground(mcVar.v0(this.h));
        this.s.reportCardImage.setColorFilter(mcVar.F1(this.h));
        this.s.reportCardLabel.setTextColor(mcVar.Q1(this.h));
        this.s.reportCard.setTextColor(mcVar.Q1(this.h));
        this.s.reportCardArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountRooyeshPanel.setBackground(mcVar.v0(this.h));
        this.s.accountRooyeshImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountRooyeshLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountRooyesh.setTextColor(mcVar.Q1(this.h));
        this.s.accountRooyeshArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountAllMyCommentsBtn.setBackground(mcVar.v0(this.h));
        this.s.accountAllMyCommentsImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountAllMyCommentsLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountAllMyCommentsArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountAllMyQuotePanel.setBackground(mcVar.v0(this.h));
        this.s.accountAllMyQuoteImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountAllMyQuoteLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountAllMyQuoteArrow.setColorFilter(mcVar.f2(this.h));
        this.s.accountAllMyFavouritePanel.setBackground(mcVar.v0(this.h));
        this.s.accountAllMyFavouriteImage.setColorFilter(mcVar.F1(this.h));
        this.s.accountAllMyFavouriteLabel.setTextColor(mcVar.Q1(this.h));
        this.s.accountAllMyFavouriteArrow.setColorFilter(mcVar.f2(this.h));
        this.s.currencyUnitPanel.setBackground(mcVar.v0(this.h));
        this.s.currencyUnitImage.setColorFilter(mcVar.F1(this.h));
        this.s.currencyUnitLabel.setTextColor(mcVar.Q1(this.h));
        this.s.currencyUnit.setTextColor(mcVar.S(this.h));
        this.s.currencyUnitArrow.setColorFilter(mcVar.f2(this.h));
        this.s.updateVersionPanel.setBackground(mcVar.v0(this.h));
        this.s.updateVersionImage.setColorFilter(mcVar.F1(this.h));
        this.s.updateVersionLabel.setTextColor(mcVar.Q1(this.h));
        this.s.updateVersionText.setTextColor(mcVar.S(this.h));
        this.s.updateVersionArrow.setColorFilter(mcVar.f2(this.h));
        this.s.ketabgardiPanel.setBackground(mcVar.v0(this.h));
        this.s.ketabgardiImage.setColorFilter(mcVar.F1(this.h));
        this.s.ketabgardiLabel.setTextColor(mcVar.Q1(this.h));
        this.s.ketabgardiArrow.setColorFilter(mcVar.f2(this.h));
        this.s.selectGenrePanel.setBackground(mcVar.v0(this.h));
        this.s.selectGenreImage.setColorFilter(mcVar.F1(this.h));
        this.s.selectGenreLabel.setTextColor(mcVar.Q1(this.h));
        this.s.selectGenreArrow.setColorFilter(mcVar.f2(this.h));
        this.s.invitationPanel.setBackground(mcVar.v0(this.h));
        this.s.invitationImage.setColorFilter(mcVar.F1(this.h));
        this.s.invitationLabel.setTextColor(mcVar.Q1(this.h));
        this.s.invitationArrow.setColorFilter(mcVar.f2(this.h));
        this.s.transactionPanel.setBackground(mcVar.v0(this.h));
        this.s.transactionImage.setColorFilter(mcVar.F1(this.h));
        this.s.transactionLabel.setTextColor(mcVar.Q1(this.h));
        this.s.transactionArrow.setColorFilter(mcVar.f2(this.h));
        this.s.callSupportPanel.setBackground(mcVar.v0(this.h));
        this.s.callSupportImage.setColorFilter(mcVar.F1(this.h));
        this.s.callSupportLabel.setTextColor(mcVar.Q1(this.h));
        this.s.callSupportArrow.setColorFilter(mcVar.f2(this.h));
        this.s.weblogPanel.setBackground(mcVar.v0(this.h));
        this.s.weblogImage.setColorFilter(mcVar.F1(this.h));
        this.s.weblogLabel.setTextColor(mcVar.Q1(this.h));
        this.s.weblogArrow.setColorFilter(mcVar.f2(this.h));
        this.s.aboutUsPanel.setBackground(mcVar.v0(this.h));
        this.s.aboutUsImage.setColorFilter(mcVar.F1(this.h));
        this.s.aboutUsLabel.setTextColor(mcVar.Q1(this.h));
        this.s.aboutUsArrow.setColorFilter(mcVar.f2(this.h));
        this.s.logOut.setBackground(mcVar.v0(this.h));
        this.s.socialTwitter.setColorFilter(mcVar.F1(this.h));
        this.s.socialInstagram.setColorFilter(mcVar.F1(this.h));
        this.s.socialTelegram.setColorFilter(mcVar.F1(this.h));
        this.s.divide1.setBackground(mcVar.o2(this.h));
        this.s.divide2.setBackground(mcVar.o2(this.h));
        this.s.divide3.setBackground(mcVar.o2(this.h));
        this.s.divide4.setBackground(mcVar.o2(this.h));
        this.s.divide5.setBackground(mcVar.o2(this.h));
        this.s.divide6.setBackground(mcVar.o2(this.h));
        this.s.divide7.setBackground(mcVar.o2(this.h));
        this.s.divide8.setBackground(mcVar.o2(this.h));
        this.s.divide9.setBackground(mcVar.o2(this.h));
        this.s.divide10.setBackground(mcVar.o2(this.h));
        this.s.divide11.setBackground(mcVar.o2(this.h));
        this.s.divide12.setBackground(mcVar.o2(this.h));
        this.s.divide13.setBackground(mcVar.o2(this.h));
        this.s.divide14.setBackground(mcVar.o2(this.h));
        this.s.divide15.setBackground(mcVar.o2(this.h));
        this.s.currencyUnitPanelBottomDivider.setBackground(mcVar.o2(this.h));
        this.s.themeLayout.c(this.h);
        ProfileViewHolder profileViewHolder = this.z;
        profileViewHolder.b.setBackgroundColor(mcVar.N1(profileViewHolder.c));
        profileViewHolder.view_1.setBackground(mcVar.t(profileViewHolder.c));
        profileViewHolder.profileBorder.setAlpha(mcVar.a2());
        profileViewHolder.login.setBackground(mcVar.h2(profileViewHolder.c));
        profileViewHolder.login.setProgressBarColor(mcVar.C1(profileViewHolder.c));
        profileViewHolder.login.setTextColor(mcVar.D1(profileViewHolder.c));
        profileViewHolder.linearLoginAccount.setBackgroundColor(mcVar.B(profileViewHolder.c));
        profileViewHolder.arrow_0.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.arrow_1.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.arrow_2.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.arrow_3.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.arrow_4.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.arrow_5.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.arrow_6.setColorFilter(mcVar.f2(profileViewHolder.c));
        profileViewHolder.text_0.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.text_1.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.text_2.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.text_3.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.text_4.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.text_5.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.text_6.setTextColor(mcVar.Q1(profileViewHolder.c));
        profileViewHolder.currencyUnitTv.setTextColor(mcVar.S(profileViewHolder.c));
        profileViewHolder.versionText.setTextColor(mcVar.S(profileViewHolder.c));
        profileViewHolder.icon_0.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.icon_1.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.icon_2.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.icon_3.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.icon_4.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.icon_5.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.icon_6.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.divide_0.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.divide_1.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.divide_2.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.divide_3.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.divide_4.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.divide_5.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.divide_6.setBackground(mcVar.o2(profileViewHolder.c));
        profileViewHolder.themeLayout.c(profileViewHolder.c);
        profileViewHolder.linear_0.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.linear_1.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.linear_2.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.linear_3.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.linear_4.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.linear_5.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.linear_6.setBackground(mcVar.v0(profileViewHolder.c));
        profileViewHolder.socialTwitter.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.socialInstagram.setColorFilter(mcVar.F1(profileViewHolder.c));
        profileViewHolder.socialTelegram.setColorFilter(mcVar.F1(profileViewHolder.c));
        qk3.j(this.h, B2(qk3.b()));
    }

    public final void Q2(boolean z) {
        g1 g1VarD = this.c.d();
        if (ma0.m(g1VarD.phone)) {
            this.s.accountPhone.setText("");
            this.s.accountPhoneLabel.setText(getString(R.string.register_phone));
            this.s.accountPhoneArrow.setImageResource(R.drawable.ic_edit);
        } else {
            this.s.accountPhone.setText(tf3.b(g1VarD.phone));
            this.s.accountPhoneLabel.setText(getString(R.string.phone));
            this.s.accountPhoneArrow.setImageResource(R.drawable.ic_arrow_left_black);
        }
        if (ma0.m(g1VarD.email)) {
            this.s.accountEmail.setText("");
            this.s.accountEmailLabel.setText(getString(R.string.register_email));
            this.s.accountEmailArrow.setImageResource(R.drawable.ic_edit);
        } else {
            this.s.accountEmail.setText(g1VarD.email);
            this.s.accountEmailLabel.setText(getString(R.string.mail));
            this.s.accountEmailArrow.setImageResource(R.drawable.ic_arrow_left_black);
        }
        if (ma0.m(g1VarD.nickname)) {
            this.s.accountUserNameLabel.setText(getString(R.string.user_name_create));
            this.s.accountUserName.setText(getString(R.string.user_name));
            this.s.accountNickname.setText(getString(R.string.user_name));
            this.s.accountUserNameArrow.setImageResource(R.drawable.ic_edit);
        } else {
            this.s.accountUserNameLabel.setText(getString(R.string.user_name));
            this.s.accountUserName.setText(g1VarD.nickname);
            this.s.accountNickname.setText(g1VarD.nickname);
            this.s.accountUserNameArrow.setImageResource(R.drawable.ic_arrow_left_black);
        }
        if (g1VarD.hasPassword) {
            this.s.accountChangePassLabel.setText(getString(R.string.user_password));
            this.s.accountChangePassArrow.setImageResource(R.drawable.ic_edit);
        } else {
            this.s.accountChangePassLabel.setText(getString(R.string.user_password_create));
            this.s.accountChangePassArrow.setImageResource(R.drawable.ic_add_black_24dp);
        }
        this.s.accountPhoneArrow.setColorFilter(qk3.b().f2(this.h));
        this.s.accountEmailArrow.setColorFilter(qk3.b().f2(this.h));
        this.s.accountUserNameArrow.setColorFilter(qk3.b().f2(this.h));
        this.s.accountChangePassArrow.setColorFilter(qk3.b().f2(this.h));
        this.s.updateVersionText.setText(String.format("نسخه %s", BuildConfig.VERSION_NAME));
        this.s.accountWalletTextView.setText(tf3.f(g1VarD.credit / 10, false, "تومان", (int) this.h.getResources().getDimension(R.dimen.text_size_small)));
        this.s.accountProfileImage.r(ma0.m(g1VarD.profileImageUri) ? "" : ap.k(g1VarD.profileImageUri), g1VarD.id, g1VarD.nickname, z, z);
        this.s.accountProfileImage.setOnClickListener(new w51(this, g1VarD, 2));
        this.s.accountProfileImage.setOnLongClickListener(new View.OnLongClickListener() { // from class: r0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                this.a.s.accountProfileImage.callOnClick();
                return false;
            }
        });
        if (this.d.g()) {
            this.s.currencyUnitPanel.setVisibility(0);
            this.s.currencyUnitPanelBottomDivider.setVisibility(0);
            if (this.d.e()) {
                this.s.currencyUnit.setText(this.d.d());
            } else {
                this.s.currencyUnit.setText(this.d.a());
            }
        } else {
            this.s.currencyUnitPanel.setVisibility(8);
            this.s.currencyUnitPanelBottomDivider.setVisibility(8);
        }
        Drawable drawable = ContextCompat.getDrawable(this.h, R.drawable.ic_arrow_left_white);
        MservicesActivity mservicesActivity = this.h;
        this.s.accountGiftCode.setText(qk2.l(mservicesActivity, mservicesActivity.getResources().getString(R.string.gift_code), drawable));
        this.s.accountRooyesh.setText(tf3.b(g1VarD.points + ""));
    }

    public final void R2() {
        if (!wv2.l()) {
            this.F = false;
            S2();
            return;
        }
        this.s.themeLayout.d(this.h);
        this.s.themeLayout.c(this.h);
        this.s.appbar.setVisibility(0);
        this.s.imageCapture.setVisibility(0);
        this.s.nested.setVisibility(0);
        this.s.linearLogoutAccount.setVisibility(8);
        if (this.F) {
            new Handler().post(new o90(this, 2));
            this.F = false;
        }
        Q2(false);
    }

    @Override // dg1.c
    public final void S0(d92 d92Var, int i) {
        if (isAdded()) {
            if (i == 1 || i == 2 || i == 3) {
                T2();
            }
        }
    }

    public final void S2() {
        ProfileViewHolder profileViewHolder = this.z;
        ThemeLayout themeLayout = profileViewHolder.themeLayout;
        if (themeLayout != null) {
            themeLayout.d(profileViewHolder.c);
            profileViewHolder.themeLayout.c(profileViewHolder.c);
        }
        this.s.appbar.setVisibility(8);
        this.s.imageCapture.setVisibility(8);
        this.s.nested.setVisibility(8);
        this.s.linearLogoutAccount.setVisibility(0);
    }

    public final void T2() {
        if (((he0) this.a.c).z(this.c.d().id) != 0) {
            this.s.notificationBadge.setVisibility(0);
            this.z.notificationBadge.setVisibility(0);
        } else {
            this.s.notificationBadge.setVisibility(8);
            this.z.notificationBadge.setVisibility(8);
        }
    }

    @Override // defpackage.f8
    public final void a0() {
        this.s.accountProfileImage.setVisibility(4);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        qk3.a().observe(this, new t0(this, 0));
        this.q = new mm2(this.h, this.a);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentAccountBinding fragmentAccountBindingInflate = FragmentAccountBinding.inflate(layoutInflater);
        this.s = fragmentAccountBindingInflate;
        this.y = fragmentAccountBindingInflate.getRoot();
        this.s.setHandler(this.r);
        if (this.c.a()) {
            this.s.checkIn.setVisibility(0);
        } else {
            this.s.checkIn.setVisibility(8);
        }
        if (ma0.m(this.c.g().invitationBase)) {
            this.s.invitationPanel.setVisibility(8);
            this.s.divide11.setVisibility(8);
        } else {
            this.s.invitationPanel.setVisibility(0);
            this.s.divide11.setVisibility(0);
        }
        if (ma0.m(this.c.g().rooyeshUrl)) {
            this.s.accountRooyeshPanel.setVisibility(8);
            this.s.divide5.setVisibility(8);
        } else {
            this.s.accountRooyeshPanel.setVisibility(0);
            this.s.divide5.setVisibility(0);
        }
        if (ma0.m(this.c.g().deviceManagementUrl)) {
            this.s.deviceManagementPanel.setVisibility(8);
            this.s.divide14.setVisibility(8);
        } else {
            this.s.deviceManagementPanel.setVisibility(0);
            this.s.divide14.setVisibility(0);
        }
        if (ma0.m(this.c.g().transactionUrl)) {
            this.s.transactionPanel.setVisibility(8);
            this.s.divide15.setVisibility(8);
        } else {
            this.s.transactionPanel.setVisibility(0);
            this.s.divide15.setVisibility(0);
        }
        this.p.b(this.g.b(qv1.class).a(new po(this, 2)));
        int i = 1;
        this.p.b(this.g.b(rv1.class).a(new by1(this, i)));
        this.p.b(this.g.b(z61.class).a(new hy1(this, i)));
        this.p.b(this.g.b(wy.class).a(new iy1(this, i)));
        this.p.b(this.g.b(cz.class).a(new jy1(this, i)));
        this.p.b(this.g.b(iz.class).a(new bz1(this, i)));
        this.s.nested.setOnScrollChangeListener(new s0(this));
        this.s.appbar.a(new w0(this));
        this.z = new ProfileViewHolder(this.h, this.a);
        S2();
        this.s.linearLogoutAccount.removeAllViews();
        this.s.linearLogoutAccount.addView(this.z.b);
        R2();
        if (wv2.l()) {
            this.a.b.M(new z0(this));
        }
        T2();
        this.s.notification.setContentDescription(getString(R.string.notif));
        this.s.checkIn.setContentDescription(getString(R.string.corner));
        this.s.imageCapture.setContentDescription(getString(R.string.choose_your_avatar));
        this.s.socialTwitter.setContentDescription(getString(R.string.social_twitter));
        this.s.socialInstagram.setContentDescription(getString(R.string.social_instagram));
        this.s.socialTelegram.setContentDescription(getString(R.string.social_telegram));
        return this.y;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.p.a();
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<el2>] */
    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MainActivity mainActivity = (MainActivity) this.h;
        mainActivity.a0.remove(this.G);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.D = true;
        MainActivity mainActivity = (MainActivity) this.h;
        mainActivity.a0.add(this.G);
        new Handler().post(new ry1(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ((he0) this.a.c).I(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((he0) this.a.c).a0(this);
    }

    @Override // defpackage.t42
    public final CharSequence y2() {
        return this.h.getResources().getString(R.string.account);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return wv2.l() ? this.c.d().nickname : this.h.getResources().getString(R.string.account);
    }
}
