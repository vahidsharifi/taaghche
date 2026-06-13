package ir.mservices.mybook.databinding;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import defpackage.a1;
import defpackage.b1;
import defpackage.bl2;
import defpackage.c1;
import defpackage.c60;
import defpackage.cw3;
import defpackage.dl2;
import defpackage.g1;
import defpackage.hk1;
import defpackage.hw0;
import defpackage.kb;
import defpackage.ln3;
import defpackage.m21;
import defpackage.m62;
import defpackage.ma0;
import defpackage.mm2;
import defpackage.n20;
import defpackage.nm2;
import defpackage.ow0;
import defpackage.v0;
import defpackage.v62;
import defpackage.wv2;
import defpackage.xr3;
import defpackage.y80;
import defpackage.ze;
import defpackage.zy;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;
import ir.mservices.mybook.fragments.AboutUsFragment;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.ThemeLayout;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.ProfileImageView;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.register.RegisterActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentAccountBindingImpl extends FragmentAccountBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private OnClickListenerImpl26 mHandlerAllMyCommentsBtnListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl2 mHandlerAllMyLikedBtnListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl mHandlerAllMyQuoteBtnListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl8 mHandlerAllRooyeshBtnListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl6 mHandlerBtnCheckForUpdateListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl25 mHandlerChangeProfileImageAndroidViewViewOnClickListener;
    private OnClickListenerImpl5 mHandlerCheckInClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl10 mHandlerGiftCodeClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl3 mHandlerIncreaseWalletBtnAndroidViewViewOnClickListener;
    private OnClickListenerImpl17 mHandlerLogOutBtnListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl9 mHandlerNotificationClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl20 mHandlerOnAboutUsClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl15 mHandlerOnAccountEmailClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl11 mHandlerOnAccountPhoneClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl21 mHandlerOnChangePasswordClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl13 mHandlerOnContactUsClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl19 mHandlerOnCurrencyUnitClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl24 mHandlerOnDeviceManagementClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl23 mHandlerOnGenreSelectionAndroidViewViewOnClickListener;
    private OnClickListenerImpl14 mHandlerOnInstagramClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl18 mHandlerOnKetabgardiClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl16 mHandlerOnSocialBlogClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl22 mHandlerOnStartInvitationFragmentAndroidViewViewOnClickListener;
    private OnClickListenerImpl27 mHandlerOnTelegramClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl4 mHandlerOnTwitterClickedAndroidViewViewOnClickListener;
    private OnClickListenerImpl12 mHandlerOnUserNameClickAndroidViewViewOnClickListener;
    private OnClickListenerImpl7 mHandlerReportCardBtnListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl1 mHandlerTransactionClickedAndroidViewViewOnClickListener;

    public static class OnClickListenerImpl implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.g("quotes");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            g1 g1VarD = v0.this.c.d();
            if (!g1VarD.hasValidAccountId()) {
                m21.e(v0.this, R.string.login_again, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            ((MainActivity) v0Var.h).V0(1, g1VarD.id, 0, v0Var.getResources().getString(R.string.my_quotes));
        }

        public OnClickListenerImpl setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            MainActivity mainActivity = (MainActivity) v0Var.h;
            mainActivity.getClass();
            mainActivity.V(new ln3());
        }

        public OnClickListenerImpl1 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl10 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.d("code");
            m62<xr3> m62Var = v0.this.C;
            if (m62Var != null && !m62Var.b) {
                m62Var.d();
                return;
            }
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            if (wv2.l()) {
                v0 v0Var = v0.this;
                v0Var.s.accountGiftCode.setVisibility(8);
                v0Var.s.giftProgressBar.setVisibility(0);
                v0 v0Var2 = v0.this;
                v0Var2.C = new a1(bVar);
                mm2 mm2Var = v0Var2.q;
                nm2 nm2Var = new nm2("", 0, -1, null, !((MainActivity) v0Var2.h).j0, v0Var2.d.e());
                m62<xr3> m62Var2 = v0.this.C;
                mm2Var.getClass();
                kb.f(m62Var2, "callback");
                mm2Var.a(nm2Var, true, m62Var2);
            }
        }

        public OnClickListenerImpl10 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl11 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.f("phone");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            g1 g1VarD = v0.this.c.d();
            AddPhoneDialogFragment addPhoneDialogFragment = new AddPhoneDialogFragment();
            if (ma0.m(g1VarD.phone)) {
                Bundle bundleC = ze.c("INITIAL_STATE", -1, "PHONE", g1VarD.phone);
                bundleC.putSerializable("CALLBACK", null);
                addPhoneDialogFragment.setArguments(bundleC);
            } else {
                String str = g1VarD.phone;
                boolean z = !ma0.m(g1VarD.email);
                Bundle bundleC2 = ze.c("INITIAL_STATE", -2, "PHONE", str);
                bundleC2.putBoolean("CAN_DELETE", z);
                addPhoneDialogFragment.setArguments(bundleC2);
            }
            addPhoneDialogFragment.show(v0.this.getActivity().getSupportFragmentManager(), "");
        }

        public OnClickListenerImpl11 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl12 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.f("nickname");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            ((MainActivity) v0Var.h).B0(null);
        }

        public OnClickListenerImpl12 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl13 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.e(1);
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            v0Var.h.V(new y80());
        }

        public OnClickListenerImpl13 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl14 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.a("instagram");
            v0.this.g.d(new ow0(v0.this.c.g().instagram));
        }

        public OnClickListenerImpl14 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl15 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.f("email");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            g1 g1VarD = v0.this.c.d();
            AddEmailDialogFragment addEmailDialogFragment = new AddEmailDialogFragment();
            if (ma0.m(g1VarD.email)) {
                String str = g1VarD.email;
                Bundle bundle = new Bundle();
                bundle.putInt("INITIAL_STATE", -1);
                bundle.putString("EMAIL", str);
                addEmailDialogFragment.setArguments(bundle);
            } else {
                String str2 = g1VarD.email;
                boolean z = !ma0.m(g1VarD.phone);
                Bundle bundleC = ze.c("INITIAL_STATE", -2, "EMAIL", str2);
                bundleC.putBoolean("CAN_DELETE", z);
                addEmailDialogFragment.setArguments(bundleC);
            }
            addEmailDialogFragment.show(v0.this.getActivity().getSupportFragmentManager(), "");
        }

        public OnClickListenerImpl15 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl16 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.c(1);
            v0.this.g.d(new ow0(v0.this.c.g().helpUrl));
        }

        public OnClickListenerImpl16 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl17 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            v0Var.h.Q(v0Var.getString(R.string.logout_confirm), v0.this.getString(R.string.confirm), v0.this.getString(R.string.cancel), new hw0(bVar, 1));
        }

        public OnClickListenerImpl17 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl18 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            ((MainActivity) v0Var.h).V0(3, -1, -1, v0Var.getResources().getString(R.string.explore_page));
        }

        public OnClickListenerImpl18 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl19 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            MainActivity mainActivity = (MainActivity) v0Var.h;
            mainActivity.getClass();
            new zy().show(mainActivity.getSupportFragmentManager(), "");
        }

        public OnClickListenerImpl19 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl2 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.g("favorites");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            g1 g1VarD = v0.this.c.d();
            if (!g1VarD.hasValidAccountId()) {
                m21.e(v0.this, R.string.login_again, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            ((MainActivity) v0Var.h).V0(2, g1VarD.id, 0, v0Var.getResources().getString(R.string.liked_quotes));
        }

        public OnClickListenerImpl2 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl20 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.b(1);
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            v0Var.h.V(new AboutUsFragment());
        }

        public OnClickListenerImpl20 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl21 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.f("changepass");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            RegisterActivity.z.a(v0Var.h, false, false, true, null);
        }

        public OnClickListenerImpl21 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl22 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            MainActivity mainActivity = (MainActivity) v0Var.h;
            mainActivity.getClass();
            mainActivity.V(new hk1());
        }

        public OnClickListenerImpl22 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl23 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            ((MainActivity) v0Var.h).F0(false);
        }

        public OnClickListenerImpl23 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl24 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.f("devicemanagement");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            MainActivity mainActivity = (MainActivity) v0Var.h;
            CoreUrlResponse coreUrlResponseG = mainActivity.e.g();
            String strB = wv2.b(coreUrlResponseG.deviceManagementWebview.booleanValue(), coreUrlResponseG.deviceManagementUrl, mainActivity.e.i());
            if (!coreUrlResponseG.deviceManagementWebview.booleanValue()) {
                mainActivity.i.d(new ow0(strB));
                return;
            }
            cw3 cw3Var = new cw3();
            kb.f(strB, "url");
            Bundle bundle = new Bundle();
            bundle.putInt("BUNDLE_KEY_TYPE", 3);
            bundle.putString("URL", strB);
            cw3Var.setArguments(bundle);
            mainActivity.V(cw3Var);
        }

        public OnClickListenerImpl24 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl25 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_picture", null);
            }
            if (wv2.m()) {
                new n20().show(v0.this.getChildFragmentManager(), (String) null);
            } else {
                m21.e(v0.this, R.string.network_error, null);
            }
        }

        public OnClickListenerImpl25 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl26 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.g("reviews");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            g1 g1VarD = v0.this.c.d();
            if (!g1VarD.hasValidAccountId()) {
                m21.e(v0.this, R.string.login_again, null);
                return;
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            MainActivity mainActivity = (MainActivity) v0Var.h;
            int i = g1VarD.id;
            String string = v0Var.getString(R.string.my_attitude);
            mainActivity.getClass();
            c60 c60Var = new c60();
            c60Var.y = false;
            c60Var.setUserVisibleHint(true);
            Bundle bundle = new Bundle();
            bundle.putInt("ACCOUNT_ID", i);
            bundle.putString("TITLE", string);
            c60Var.setArguments(bundle);
            mainActivity.V(c60Var);
        }

        public OnClickListenerImpl26 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl27 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.a("telegram");
            v0.this.g.d(new ow0(v0.this.c.g().telegram));
        }

        public OnClickListenerImpl27 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl3 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.d("cash");
            m62<xr3> m62Var = v0.this.B;
            if (m62Var != null && !m62Var.b) {
                m62Var.d();
                v0.P2(v0.this);
                return;
            }
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0.this.s.accountIncreaseWalletBtn.c();
            v0 v0Var = v0.this;
            v0Var.B = new b1(bVar);
            mm2 mm2Var = v0Var.q;
            nm2 nm2Var = new nm2("", 0, 0, null, !((MainActivity) v0Var.h).j0, v0Var.d.e());
            m62<xr3> m62Var2 = v0.this.B;
            mm2Var.getClass();
            kb.f(m62Var2, "callback");
            mm2Var.a(nm2Var, true, m62Var2);
        }

        public OnClickListenerImpl3 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl4 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.a("twitter");
            v0.this.g.d(new ow0(v0.this.c.g().twitter));
        }

        public OnClickListenerImpl4 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl5 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            ((MainActivity) v0Var.h).M0();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_konjkav", null);
            }
        }

        public OnClickListenerImpl5 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl6 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z;
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.i(1);
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            v0.this.M2();
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(v0.this.getResources().getString(R.string.google_play)));
            List<String> listH = ma0.h(v0.this.h, intent);
            intent.setData(Uri.parse(v0.this.getResources().getString(R.string.myket)));
            List<String> listH2 = ma0.h(v0.this.h, intent);
            int i = 0;
            while (true) {
                try {
                    ArrayList arrayList = (ArrayList) listH2;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList2 = (ArrayList) listH;
                        if (i2 >= arrayList2.size()) {
                            z = false;
                            break;
                        } else {
                            if (((String) arrayList2.get(i2)).equalsIgnoreCase((String) arrayList.get(i))) {
                                z = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (z) {
                        int i3 = i - 1;
                        arrayList.remove(i);
                        i = i3;
                    }
                    i++;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            ((ArrayList) listH).addAll(listH2);
            v0.this.a.b.e(listH, new c1(bVar));
        }

        public OnClickListenerImpl6 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl7 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.g("report");
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            if (!ma0.l(v0Var.h)) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            CoreUrlResponse coreUrlResponseG = v0.this.c.g();
            String strB = wv2.b(coreUrlResponseG.reportCardWebview.booleanValue(), coreUrlResponseG.reportCardUrl, v0.this.c.i());
            if (!coreUrlResponseG.reportCardWebview.booleanValue()) {
                v0.this.g.d(new ow0(strB));
                return;
            }
            cw3 cw3Var = new cw3();
            cw3Var.setArguments(cw3.E.a(strB));
            v0.this.h.V(cw3Var);
        }

        public OnClickListenerImpl7 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl8 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            bl2.g("rooyesh");
            if (!wv2.m()) {
                m21.e(v0.this, R.string.network_error, null);
                return;
            }
            CoreUrlResponse coreUrlResponseG = v0.this.c.g();
            String strB = wv2.b(coreUrlResponseG.rooyeshWebview.booleanValue(), coreUrlResponseG.rooyeshUrl, v0.this.c.i());
            if (!coreUrlResponseG.rooyeshWebview.booleanValue()) {
                v0.this.g.d(new ow0(strB));
                return;
            }
            cw3 cw3Var = new cw3();
            cw3Var.setArguments(cw3.Q2(strB));
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            v0Var.h.V(cw3Var);
        }

        public OnClickListenerImpl8 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl9 implements View.OnClickListener {
        private v0.b value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v0.b bVar = this.value;
            bVar.getClass();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_notifications", null);
            }
            v0 v0Var = v0.this;
            v0.c cVar = v0.H;
            MainActivity mainActivity = (MainActivity) v0Var.h;
            mainActivity.getClass();
            mainActivity.V(new v62());
        }

        public OnClickListenerImpl9 setValue(v0.b bVar) {
            this.value = bVar;
            if (bVar == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.appbar, 29);
        sparseIntArray.put(R.id.indexCollapsingLayout, 30);
        sparseIntArray.put(R.id.view_1, 31);
        sparseIntArray.put(R.id.profileBorder, 32);
        sparseIntArray.put(R.id.accountProfileImage, 33);
        sparseIntArray.put(R.id.testImage, 34);
        sparseIntArray.put(R.id.accountNickname, 35);
        sparseIntArray.put(R.id.accountWalletTextView, 36);
        sparseIntArray.put(R.id.giftProgressBar, 37);
        sparseIntArray.put(R.id.notificationBadge, 38);
        sparseIntArray.put(R.id.nested, 39);
        sparseIntArray.put(R.id.linearContents, 40);
        sparseIntArray.put(R.id.view_3, 41);
        sparseIntArray.put(R.id.accountRooyeshArrow, 42);
        sparseIntArray.put(R.id.accountRooyeshImageCnt, 43);
        sparseIntArray.put(R.id.accountRooyesh, 44);
        sparseIntArray.put(R.id.accountRooyeshLabel, 45);
        sparseIntArray.put(R.id.accountRooyeshImage, 46);
        sparseIntArray.put(R.id.divide_5, 47);
        sparseIntArray.put(R.id.reportCardArrow, 48);
        sparseIntArray.put(R.id.reportCard, 49);
        sparseIntArray.put(R.id.reportCardLabel, 50);
        sparseIntArray.put(R.id.reportCardImage, 51);
        sparseIntArray.put(R.id.divide_4, 52);
        sparseIntArray.put(R.id.invitationArrow, 53);
        sparseIntArray.put(R.id.invitationLabel, 54);
        sparseIntArray.put(R.id.invitationImage, 55);
        sparseIntArray.put(R.id.divide_15, 56);
        sparseIntArray.put(R.id.transactionArrow, 57);
        sparseIntArray.put(R.id.transactionLabel, 58);
        sparseIntArray.put(R.id.transactionImage, 59);
        sparseIntArray.put(R.id.divide_11, 60);
        sparseIntArray.put(R.id.accountAllMyCommentsArrow, 61);
        sparseIntArray.put(R.id.accountAllMyCommentsLabel, 62);
        sparseIntArray.put(R.id.accountAllMyCommentsImage, 63);
        sparseIntArray.put(R.id.divide_6, 64);
        sparseIntArray.put(R.id.accountAllMyQuoteArrow, 65);
        sparseIntArray.put(R.id.accountAllMyQuoteLabel, 66);
        sparseIntArray.put(R.id.accountAllMyQuoteImage, 67);
        sparseIntArray.put(R.id.divide_7, 68);
        sparseIntArray.put(R.id.accountAllMyFavouriteArrow, 69);
        sparseIntArray.put(R.id.accountAllMyFavouriteLabel, 70);
        sparseIntArray.put(R.id.accountAllMyFavouriteImage, 71);
        sparseIntArray.put(R.id.divide_10, 72);
        sparseIntArray.put(R.id.selectGenreArrow, 73);
        sparseIntArray.put(R.id.selectGenreLabel, 74);
        sparseIntArray.put(R.id.selectGenreImage, 75);
        sparseIntArray.put(R.id.view_2, 76);
        sparseIntArray.put(R.id.accountPhoneArrow, 77);
        sparseIntArray.put(R.id.accountPhone, 78);
        sparseIntArray.put(R.id.accountPhoneLabel, 79);
        sparseIntArray.put(R.id.accountPhoneImage, 80);
        sparseIntArray.put(R.id.divide_1, 81);
        sparseIntArray.put(R.id.accountEmailArrow, 82);
        sparseIntArray.put(R.id.accountEmail, 83);
        sparseIntArray.put(R.id.accountEmailLabel, 84);
        sparseIntArray.put(R.id.accountEmailImage, 85);
        sparseIntArray.put(R.id.divide_2, 86);
        sparseIntArray.put(R.id.accountUserNameArrow, 87);
        sparseIntArray.put(R.id.accountUserName, 88);
        sparseIntArray.put(R.id.accountUserNameLabel, 89);
        sparseIntArray.put(R.id.accountUserNameImage, 90);
        sparseIntArray.put(R.id.divide_3, 91);
        sparseIntArray.put(R.id.accountChangePassArrow, 92);
        sparseIntArray.put(R.id.accountChangePassLabel, 93);
        sparseIntArray.put(R.id.accountChangePassImage, 94);
        sparseIntArray.put(R.id.divide_14, 95);
        sparseIntArray.put(R.id.deviceManagementArrow, 96);
        sparseIntArray.put(R.id.deviceManagementLabel, 97);
        sparseIntArray.put(R.id.deviceManagementImage, 98);
        sparseIntArray.put(R.id.view_4, 99);
        sparseIntArray.put(R.id.currencyUnitArrow, 100);
        sparseIntArray.put(R.id.currencyUnit, 101);
        sparseIntArray.put(R.id.currencyUnitLabel, 102);
        sparseIntArray.put(R.id.currencyUnitImage, 103);
        sparseIntArray.put(R.id.currencyUnitPanelBottomDivider, 104);
        sparseIntArray.put(R.id.updateVersionArrow, 105);
        sparseIntArray.put(R.id.updateVersionText, 106);
        sparseIntArray.put(R.id.updateVersionLabel, 107);
        sparseIntArray.put(R.id.updateVersionImage, 108);
        sparseIntArray.put(R.id.divide_8, 109);
        sparseIntArray.put(R.id.themeLayout, 110);
        sparseIntArray.put(R.id.view_5, 111);
        sparseIntArray.put(R.id.ketabgardiArrow, 112);
        sparseIntArray.put(R.id.ketabgardiLabel, 113);
        sparseIntArray.put(R.id.ketabgardiImage, 114);
        sparseIntArray.put(R.id.divide_9, 115);
        sparseIntArray.put(R.id.callSupportArrow, 116);
        sparseIntArray.put(R.id.callSupportLabel, 117);
        sparseIntArray.put(R.id.callSupportImage, 118);
        sparseIntArray.put(R.id.divide_12, 119);
        sparseIntArray.put(R.id.weblogArrow, 120);
        sparseIntArray.put(R.id.weblogLabel, 121);
        sparseIntArray.put(R.id.weblogImage, 122);
        sparseIntArray.put(R.id.divide_13, 123);
        sparseIntArray.put(R.id.aboutUsArrow, 124);
        sparseIntArray.put(R.id.aboutUsLabel, 125);
        sparseIntArray.put(R.id.aboutUsImage, 126);
        sparseIntArray.put(R.id.accountSocialLayout, 127);
        sparseIntArray.put(R.id.linearLogoutAccount, 128);
    }

    public FragmentAccountBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, TsExtractor.TS_STREAM_TYPE_AC3, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        OnClickListenerImpl26 onClickListenerImpl26;
        OnClickListenerImpl onClickListenerImpl;
        OnClickListenerImpl21 onClickListenerImpl21;
        OnClickListenerImpl15 onClickListenerImpl15;
        OnClickListenerImpl2 value;
        OnClickListenerImpl10 onClickListenerImpl10;
        OnClickListenerImpl3 onClickListenerImpl3;
        OnClickListenerImpl11 onClickListenerImpl11;
        OnClickListenerImpl12 onClickListenerImpl12;
        OnClickListenerImpl13 onClickListenerImpl13;
        OnClickListenerImpl8 value2;
        OnClickListenerImpl5 onClickListenerImpl5;
        OnClickListenerImpl19 onClickListenerImpl19;
        OnClickListenerImpl24 onClickListenerImpl24;
        OnClickListenerImpl25 onClickListenerImpl25;
        OnClickListenerImpl22 onClickListenerImpl22;
        OnClickListenerImpl18 onClickListenerImpl18;
        OnClickListenerImpl17 onClickListenerImpl17;
        OnClickListenerImpl9 onClickListenerImpl9;
        OnClickListenerImpl7 onClickListenerImpl7;
        OnClickListenerImpl23 onClickListenerImpl23;
        OnClickListenerImpl14 onClickListenerImpl14;
        OnClickListenerImpl27 value3;
        OnClickListenerImpl4 onClickListenerImpl4;
        OnClickListenerImpl1 onClickListenerImpl1;
        OnClickListenerImpl6 onClickListenerImpl6;
        OnClickListenerImpl16 onClickListenerImpl16;
        long j2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        v0.b bVar = this.mHandler;
        long j3 = j & 3;
        OnClickListenerImpl20 onClickListenerImpl20 = null;
        if (j3 == 0 || bVar == null) {
            onClickListenerImpl26 = null;
            onClickListenerImpl = null;
            onClickListenerImpl21 = null;
            onClickListenerImpl15 = null;
            value = null;
            onClickListenerImpl10 = null;
            onClickListenerImpl3 = null;
            onClickListenerImpl11 = null;
            onClickListenerImpl12 = null;
            onClickListenerImpl13 = null;
            value2 = null;
            onClickListenerImpl5 = null;
            onClickListenerImpl19 = null;
            onClickListenerImpl24 = null;
            onClickListenerImpl25 = null;
            onClickListenerImpl22 = null;
            onClickListenerImpl18 = null;
            onClickListenerImpl17 = null;
            onClickListenerImpl9 = null;
            onClickListenerImpl7 = null;
            onClickListenerImpl23 = null;
            onClickListenerImpl14 = null;
            value3 = null;
            onClickListenerImpl4 = null;
            onClickListenerImpl1 = null;
            onClickListenerImpl6 = null;
            onClickListenerImpl16 = null;
            j2 = 0;
        } else {
            OnClickListenerImpl onClickListenerImpl2 = this.mHandlerAllMyQuoteBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl2 == null) {
                onClickListenerImpl2 = new OnClickListenerImpl();
                this.mHandlerAllMyQuoteBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl2;
            }
            OnClickListenerImpl value4 = onClickListenerImpl2.setValue(bVar);
            OnClickListenerImpl1 onClickListenerImpl110 = this.mHandlerTransactionClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl110 == null) {
                onClickListenerImpl110 = new OnClickListenerImpl1();
                this.mHandlerTransactionClickedAndroidViewViewOnClickListener = onClickListenerImpl110;
            }
            OnClickListenerImpl1 value5 = onClickListenerImpl110.setValue(bVar);
            OnClickListenerImpl2 onClickListenerImpl27 = this.mHandlerAllMyLikedBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl27 == null) {
                onClickListenerImpl27 = new OnClickListenerImpl2();
                this.mHandlerAllMyLikedBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl27;
            }
            value = onClickListenerImpl27.setValue(bVar);
            OnClickListenerImpl3 onClickListenerImpl32 = this.mHandlerIncreaseWalletBtnAndroidViewViewOnClickListener;
            if (onClickListenerImpl32 == null) {
                onClickListenerImpl32 = new OnClickListenerImpl3();
                this.mHandlerIncreaseWalletBtnAndroidViewViewOnClickListener = onClickListenerImpl32;
            }
            OnClickListenerImpl3 value6 = onClickListenerImpl32.setValue(bVar);
            OnClickListenerImpl4 onClickListenerImpl42 = this.mHandlerOnTwitterClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl42 == null) {
                onClickListenerImpl42 = new OnClickListenerImpl4();
                this.mHandlerOnTwitterClickedAndroidViewViewOnClickListener = onClickListenerImpl42;
            }
            OnClickListenerImpl4 value7 = onClickListenerImpl42.setValue(bVar);
            OnClickListenerImpl5 onClickListenerImpl52 = this.mHandlerCheckInClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl52 == null) {
                onClickListenerImpl52 = new OnClickListenerImpl5();
                this.mHandlerCheckInClickedAndroidViewViewOnClickListener = onClickListenerImpl52;
            }
            OnClickListenerImpl5 value8 = onClickListenerImpl52.setValue(bVar);
            OnClickListenerImpl6 onClickListenerImpl62 = this.mHandlerBtnCheckForUpdateListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl62 == null) {
                onClickListenerImpl62 = new OnClickListenerImpl6();
                this.mHandlerBtnCheckForUpdateListenerAndroidViewViewOnClickListener = onClickListenerImpl62;
            }
            OnClickListenerImpl6 value9 = onClickListenerImpl62.setValue(bVar);
            OnClickListenerImpl7 onClickListenerImpl72 = this.mHandlerReportCardBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl72 == null) {
                onClickListenerImpl72 = new OnClickListenerImpl7();
                this.mHandlerReportCardBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl72;
            }
            OnClickListenerImpl7 value10 = onClickListenerImpl72.setValue(bVar);
            OnClickListenerImpl8 onClickListenerImpl8 = this.mHandlerAllRooyeshBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl8 == null) {
                onClickListenerImpl8 = new OnClickListenerImpl8();
                this.mHandlerAllRooyeshBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl8;
            }
            value2 = onClickListenerImpl8.setValue(bVar);
            OnClickListenerImpl9 onClickListenerImpl92 = this.mHandlerNotificationClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl92 == null) {
                onClickListenerImpl92 = new OnClickListenerImpl9();
                this.mHandlerNotificationClickedAndroidViewViewOnClickListener = onClickListenerImpl92;
            }
            OnClickListenerImpl9 value11 = onClickListenerImpl92.setValue(bVar);
            OnClickListenerImpl10 onClickListenerImpl102 = this.mHandlerGiftCodeClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl102 == null) {
                onClickListenerImpl102 = new OnClickListenerImpl10();
                this.mHandlerGiftCodeClickedAndroidViewViewOnClickListener = onClickListenerImpl102;
            }
            OnClickListenerImpl10 value12 = onClickListenerImpl102.setValue(bVar);
            OnClickListenerImpl11 onClickListenerImpl112 = this.mHandlerOnAccountPhoneClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl112 == null) {
                onClickListenerImpl112 = new OnClickListenerImpl11();
                this.mHandlerOnAccountPhoneClickAndroidViewViewOnClickListener = onClickListenerImpl112;
            }
            OnClickListenerImpl11 value13 = onClickListenerImpl112.setValue(bVar);
            OnClickListenerImpl12 onClickListenerImpl122 = this.mHandlerOnUserNameClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl122 == null) {
                onClickListenerImpl122 = new OnClickListenerImpl12();
                this.mHandlerOnUserNameClickAndroidViewViewOnClickListener = onClickListenerImpl122;
            }
            OnClickListenerImpl12 value14 = onClickListenerImpl122.setValue(bVar);
            OnClickListenerImpl13 onClickListenerImpl132 = this.mHandlerOnContactUsClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl132 == null) {
                onClickListenerImpl132 = new OnClickListenerImpl13();
                this.mHandlerOnContactUsClickAndroidViewViewOnClickListener = onClickListenerImpl132;
            }
            OnClickListenerImpl13 value15 = onClickListenerImpl132.setValue(bVar);
            OnClickListenerImpl14 onClickListenerImpl142 = this.mHandlerOnInstagramClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl142 == null) {
                onClickListenerImpl142 = new OnClickListenerImpl14();
                this.mHandlerOnInstagramClickedAndroidViewViewOnClickListener = onClickListenerImpl142;
            }
            OnClickListenerImpl14 value16 = onClickListenerImpl142.setValue(bVar);
            OnClickListenerImpl15 onClickListenerImpl152 = this.mHandlerOnAccountEmailClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl152 == null) {
                onClickListenerImpl152 = new OnClickListenerImpl15();
                this.mHandlerOnAccountEmailClickAndroidViewViewOnClickListener = onClickListenerImpl152;
            }
            OnClickListenerImpl15 value17 = onClickListenerImpl152.setValue(bVar);
            OnClickListenerImpl16 onClickListenerImpl162 = this.mHandlerOnSocialBlogClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl162 == null) {
                onClickListenerImpl162 = new OnClickListenerImpl16();
                this.mHandlerOnSocialBlogClickAndroidViewViewOnClickListener = onClickListenerImpl162;
            }
            OnClickListenerImpl16 value18 = onClickListenerImpl162.setValue(bVar);
            OnClickListenerImpl17 onClickListenerImpl172 = this.mHandlerLogOutBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl172 == null) {
                onClickListenerImpl172 = new OnClickListenerImpl17();
                this.mHandlerLogOutBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl172;
            }
            OnClickListenerImpl17 value19 = onClickListenerImpl172.setValue(bVar);
            OnClickListenerImpl18 onClickListenerImpl182 = this.mHandlerOnKetabgardiClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl182 == null) {
                onClickListenerImpl182 = new OnClickListenerImpl18();
                this.mHandlerOnKetabgardiClickAndroidViewViewOnClickListener = onClickListenerImpl182;
            }
            OnClickListenerImpl18 value20 = onClickListenerImpl182.setValue(bVar);
            OnClickListenerImpl19 onClickListenerImpl192 = this.mHandlerOnCurrencyUnitClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl192 == null) {
                onClickListenerImpl192 = new OnClickListenerImpl19();
                this.mHandlerOnCurrencyUnitClickAndroidViewViewOnClickListener = onClickListenerImpl192;
            }
            OnClickListenerImpl19 value21 = onClickListenerImpl192.setValue(bVar);
            OnClickListenerImpl20 onClickListenerImpl202 = this.mHandlerOnAboutUsClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl202 == null) {
                onClickListenerImpl202 = new OnClickListenerImpl20();
                this.mHandlerOnAboutUsClickAndroidViewViewOnClickListener = onClickListenerImpl202;
            }
            OnClickListenerImpl20 value22 = onClickListenerImpl202.setValue(bVar);
            OnClickListenerImpl21 onClickListenerImpl212 = this.mHandlerOnChangePasswordClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl212 == null) {
                onClickListenerImpl212 = new OnClickListenerImpl21();
                this.mHandlerOnChangePasswordClickAndroidViewViewOnClickListener = onClickListenerImpl212;
            }
            OnClickListenerImpl21 value23 = onClickListenerImpl212.setValue(bVar);
            OnClickListenerImpl22 onClickListenerImpl222 = this.mHandlerOnStartInvitationFragmentAndroidViewViewOnClickListener;
            if (onClickListenerImpl222 == null) {
                onClickListenerImpl222 = new OnClickListenerImpl22();
                this.mHandlerOnStartInvitationFragmentAndroidViewViewOnClickListener = onClickListenerImpl222;
            }
            OnClickListenerImpl22 value24 = onClickListenerImpl222.setValue(bVar);
            OnClickListenerImpl23 onClickListenerImpl232 = this.mHandlerOnGenreSelectionAndroidViewViewOnClickListener;
            if (onClickListenerImpl232 == null) {
                onClickListenerImpl232 = new OnClickListenerImpl23();
                this.mHandlerOnGenreSelectionAndroidViewViewOnClickListener = onClickListenerImpl232;
            }
            OnClickListenerImpl23 value25 = onClickListenerImpl232.setValue(bVar);
            OnClickListenerImpl24 onClickListenerImpl242 = this.mHandlerOnDeviceManagementClickAndroidViewViewOnClickListener;
            if (onClickListenerImpl242 == null) {
                onClickListenerImpl242 = new OnClickListenerImpl24();
                this.mHandlerOnDeviceManagementClickAndroidViewViewOnClickListener = onClickListenerImpl242;
            }
            OnClickListenerImpl24 value26 = onClickListenerImpl242.setValue(bVar);
            OnClickListenerImpl25 onClickListenerImpl252 = this.mHandlerChangeProfileImageAndroidViewViewOnClickListener;
            if (onClickListenerImpl252 == null) {
                onClickListenerImpl252 = new OnClickListenerImpl25();
                this.mHandlerChangeProfileImageAndroidViewViewOnClickListener = onClickListenerImpl252;
            }
            OnClickListenerImpl25 value27 = onClickListenerImpl252.setValue(bVar);
            OnClickListenerImpl26 onClickListenerImpl262 = this.mHandlerAllMyCommentsBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl262 == null) {
                onClickListenerImpl262 = new OnClickListenerImpl26();
                this.mHandlerAllMyCommentsBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl262;
            }
            OnClickListenerImpl26 value28 = onClickListenerImpl262.setValue(bVar);
            OnClickListenerImpl27 onClickListenerImpl272 = this.mHandlerOnTelegramClickedAndroidViewViewOnClickListener;
            if (onClickListenerImpl272 == null) {
                onClickListenerImpl272 = new OnClickListenerImpl27();
                this.mHandlerOnTelegramClickedAndroidViewViewOnClickListener = onClickListenerImpl272;
            }
            value3 = onClickListenerImpl272.setValue(bVar);
            onClickListenerImpl = value4;
            onClickListenerImpl1 = value5;
            onClickListenerImpl4 = value7;
            onClickListenerImpl6 = value9;
            onClickListenerImpl7 = value10;
            onClickListenerImpl9 = value11;
            onClickListenerImpl12 = value14;
            onClickListenerImpl13 = value15;
            onClickListenerImpl14 = value16;
            onClickListenerImpl15 = value17;
            onClickListenerImpl16 = value18;
            onClickListenerImpl17 = value19;
            onClickListenerImpl18 = value20;
            onClickListenerImpl19 = value21;
            onClickListenerImpl20 = value22;
            onClickListenerImpl22 = value24;
            onClickListenerImpl23 = value25;
            onClickListenerImpl24 = value26;
            onClickListenerImpl25 = value27;
            onClickListenerImpl26 = value28;
            j2 = 0;
            onClickListenerImpl3 = value6;
            onClickListenerImpl5 = value8;
            onClickListenerImpl10 = value12;
            onClickListenerImpl11 = value13;
            onClickListenerImpl21 = value23;
        }
        if (j3 != j2) {
            this.aboutUsPanel.setOnClickListener(onClickListenerImpl20);
            this.accountAllMyCommentsBtn.setOnClickListener(onClickListenerImpl26);
            this.accountAllMyFavouritePanel.setOnClickListener(value);
            this.accountAllMyQuotePanel.setOnClickListener(onClickListenerImpl);
            this.accountChangePassPanel.setOnClickListener(onClickListenerImpl21);
            this.accountEmailPanel.setOnClickListener(onClickListenerImpl15);
            this.accountGiftCode.setOnClickListener(onClickListenerImpl10);
            this.accountIncreaseWalletBtn.setOnClickListener(onClickListenerImpl3);
            this.accountPhonePanel.setOnClickListener(onClickListenerImpl11);
            this.accountRooyeshPanel.setOnClickListener(value2);
            this.accountUserNamePanel.setOnClickListener(onClickListenerImpl12);
            this.callSupportPanel.setOnClickListener(onClickListenerImpl13);
            this.checkIn.setOnClickListener(onClickListenerImpl5);
            this.currencyUnitPanel.setOnClickListener(onClickListenerImpl19);
            this.deviceManagementPanel.setOnClickListener(onClickListenerImpl24);
            this.imageCapture.setOnClickListener(onClickListenerImpl25);
            this.invitationPanel.setOnClickListener(onClickListenerImpl22);
            this.ketabgardiPanel.setOnClickListener(onClickListenerImpl18);
            this.logOut.setOnClickListener(onClickListenerImpl17);
            this.notification.setOnClickListener(onClickListenerImpl9);
            this.reportCardBtn.setOnClickListener(onClickListenerImpl7);
            this.selectGenrePanel.setOnClickListener(onClickListenerImpl23);
            this.socialInstagram.setOnClickListener(onClickListenerImpl14);
            this.socialTelegram.setOnClickListener(value3);
            this.socialTwitter.setOnClickListener(onClickListenerImpl4);
            this.transactionPanel.setOnClickListener(onClickListenerImpl1);
            this.updateVersionPanel.setOnClickListener(onClickListenerImpl6);
            this.weblogPanel.setOnClickListener(onClickListenerImpl16);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // ir.mservices.mybook.databinding.FragmentAccountBinding
    public void setHandler(@Nullable v0.b bVar) {
        this.mHandler = bVar;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(5);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (5 != i) {
            return false;
        }
        setHandler((v0.b) obj);
        return true;
    }

    private FragmentAccountBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[124], (ImageView) objArr[126], (TextView) objArr[125], (LinearLayout) objArr[24], (ImageView) objArr[61], (LinearLayout) objArr[10], (ImageView) objArr[63], (TextView) objArr[62], (ImageView) objArr[69], (ImageView) objArr[71], (TextView) objArr[70], (LinearLayout) objArr[12], (ImageView) objArr[65], (ImageView) objArr[67], (TextView) objArr[66], (LinearLayout) objArr[11], (ImageView) objArr[92], (ImageView) objArr[94], (TextView) objArr[93], (LinearLayout) objArr[17], (TextView) objArr[83], (ImageView) objArr[82], (ImageView) objArr[85], (TextView) objArr[84], (LinearLayout) objArr[15], (android.widget.TextView) objArr[2], (ButtonWithLoading) objArr[1], (TextView) objArr[35], (TextView) objArr[78], (ImageView) objArr[77], (ImageView) objArr[80], (TextView) objArr[79], (LinearLayout) objArr[14], (ProfileImageView) objArr[33], (TextView) objArr[44], (ImageView) objArr[42], (ImageView) objArr[46], (ImageView) objArr[43], (TextView) objArr[45], (LinearLayout) objArr[6], (carbon.widget.LinearLayout) objArr[127], (TextView) objArr[88], (ImageView) objArr[87], (ImageView) objArr[90], (TextView) objArr[89], (LinearLayout) objArr[16], (TextView) objArr[36], (AppBarLayout) objArr[29], (ImageView) objArr[116], (ImageView) objArr[118], (TextView) objArr[117], (LinearLayout) objArr[22], (FrameLayout) objArr[4], (CoordinatorLayout) objArr[0], (TextView) objArr[101], (ImageView) objArr[100], (ImageView) objArr[103], (TextView) objArr[102], (LinearLayout) objArr[19], (View) objArr[104], (ImageView) objArr[96], (ImageView) objArr[98], (TextView) objArr[97], (LinearLayout) objArr[18], (View) objArr[81], (View) objArr[72], (View) objArr[60], (View) objArr[119], (View) objArr[123], (View) objArr[95], (View) objArr[56], (View) objArr[86], (View) objArr[91], (View) objArr[52], (View) objArr[47], (View) objArr[64], (View) objArr[68], (View) objArr[109], (View) objArr[115], (LProgressWheel) objArr[37], (ImageView) objArr[5], (CollapsingToolbarLayout) objArr[30], (ImageView) objArr[53], (ImageView) objArr[55], (TextView) objArr[54], (LinearLayout) objArr[8], (ImageView) objArr[112], (ImageView) objArr[114], (TextView) objArr[113], (LinearLayout) objArr[21], (LinearLayout) objArr[40], (FrameLayout) objArr[128], (TextView) objArr[25], (NestedScrollView) objArr[39], (FrameLayout) objArr[3], (carbon.widget.ImageView) objArr[38], (ImageView) objArr[32], (android.widget.TextView) objArr[49], (ImageView) objArr[48], (LinearLayout) objArr[7], (ImageView) objArr[51], (TextView) objArr[50], (ImageView) objArr[73], (ImageView) objArr[75], (TextView) objArr[74], (LinearLayout) objArr[13], (ImageView) objArr[27], (ImageView) objArr[28], (ImageView) objArr[26], (ImageView) objArr[34], (ThemeLayout) objArr[110], (ImageView) objArr[57], (ImageView) objArr[59], (TextView) objArr[58], (LinearLayout) objArr[9], (ImageView) objArr[105], (ImageView) objArr[108], (TextView) objArr[107], (LinearLayout) objArr[20], (TextView) objArr[106], (LinearLayout) objArr[31], (carbon.widget.LinearLayout) objArr[76], (carbon.widget.LinearLayout) objArr[41], (carbon.widget.LinearLayout) objArr[99], (carbon.widget.LinearLayout) objArr[111], (ImageView) objArr[120], (ImageView) objArr[122], (TextView) objArr[121], (LinearLayout) objArr[23]);
        this.mDirtyFlags = -1L;
        this.aboutUsPanel.setTag(null);
        this.accountAllMyCommentsBtn.setTag(null);
        this.accountAllMyFavouritePanel.setTag(null);
        this.accountAllMyQuotePanel.setTag(null);
        this.accountChangePassPanel.setTag(null);
        this.accountEmailPanel.setTag(null);
        this.accountGiftCode.setTag(null);
        this.accountIncreaseWalletBtn.setTag(null);
        this.accountPhonePanel.setTag(null);
        this.accountRooyeshPanel.setTag(null);
        this.accountUserNamePanel.setTag(null);
        this.callSupportPanel.setTag(null);
        this.checkIn.setTag(null);
        this.coordinatorLayout.setTag(null);
        this.currencyUnitPanel.setTag(null);
        this.deviceManagementPanel.setTag(null);
        this.imageCapture.setTag(null);
        this.invitationPanel.setTag(null);
        this.ketabgardiPanel.setTag(null);
        this.logOut.setTag(null);
        this.notification.setTag(null);
        this.reportCardBtn.setTag(null);
        this.selectGenrePanel.setTag(null);
        this.socialInstagram.setTag(null);
        this.socialTelegram.setTag(null);
        this.socialTwitter.setTag(null);
        this.transactionPanel.setTag(null);
        this.updateVersionPanel.setTag(null);
        this.weblogPanel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
