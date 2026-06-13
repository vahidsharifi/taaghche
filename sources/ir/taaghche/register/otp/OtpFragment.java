package ir.taaghche.register.otp;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import defpackage.at2;
import defpackage.bq1;
import defpackage.bu0;
import defpackage.cd2;
import defpackage.dd2;
import defpackage.ed2;
import defpackage.fd2;
import defpackage.fp1;
import defpackage.gd2;
import defpackage.hd2;
import defpackage.jc1;
import defpackage.je0;
import defpackage.kb;
import defpackage.ld2;
import defpackage.mc;
import defpackage.p12;
import defpackage.qa3;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.t81;
import defpackage.tf3;
import defpackage.uq1;
import defpackage.w31;
import defpackage.wc3;
import defpackage.xo;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.register.databinding.FragmentOtpBinding;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class OtpFragment extends jc1 implements wc3.b {
    public static final /* synthetic */ int A = 0;
    public FragmentOtpBinding k;
    public final bq1 l;
    public final NavArgsLazy m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public String y;
    public Map<Integer, View> z = new LinkedHashMap();

    public static final class a extends ld2 {
        public a() {
        }

        @Override // defpackage.ld2
        public final void a(boolean z) {
            OtpFragment.this.I2().btnOtp.b(z);
            if (z) {
                return;
            }
            TextView textView = OtpFragment.this.I2().txtOtpError;
            kb.e(textView, "binding.txtOtpError");
            if (textView.getVisibility() == 0) {
                TextView textView2 = OtpFragment.this.I2().txtOtpError;
                kb.e(textView2, "binding.txtOtpError");
                textView2.setVisibility(8);
            }
        }
    }

    public static final class b extends fp1 implements w31<Bundle> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Bundle invoke() {
            Bundle arguments = this.a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            StringBuilder sbA = p12.a("Fragment ");
            sbA.append(this.a);
            sbA.append(" has null arguments");
            throw new IllegalStateException(sbA.toString());
        }
    }

    public static final class c extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.a;
        }
    }

    public static final class d extends fp1 implements w31<ViewModelStoreOwner> {
        public final /* synthetic */ w31 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(w31 w31Var) {
            super(0);
            this.a = w31Var;
        }

        @Override // defpackage.w31
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    public static final class e extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(bq1 bq1Var) {
            super(0);
            this.a = bq1Var;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m14viewModels$lambda1(this.a).getViewModelStore();
            kb.e(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    public static final class f extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(bq1 bq1Var) {
            super(0);
            this.a = bq1Var;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    public static final class g extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ bq1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, bq1 bq1Var) {
            super(0);
            this.a = fragment;
            this.b = bq1Var;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.b);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
            }
            kb.e(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public OtpFragment() {
        bq1 bq1VarP = t81.p(new d(new c(this)));
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(OtpViewModel.class), new e(bq1VarP), new f(bq1VarP), new g(this, bq1VarP));
        this.m = new NavArgsLazy(at2.a(hd2.class), new b(this));
        this.y = "";
    }

    public static final void G2(OtpFragment otpFragment, String str) {
        TextView textView = otpFragment.I2().txtOtpError;
        textView.setTextSize(0, textView.getResources().getDimension(R.dimen.text_size_mini));
        textView.setVisibility(0);
        textView.setText(str);
    }

    @Override // defpackage.jj
    public final qa3 A2() {
        return K2();
    }

    @Override // defpackage.jj
    public final void D2() {
        super.D2();
        K2().q.observe(this, new bu0(new dd2(this)));
        K2().r.observe(this, new bu0(new ed2(this)));
        K2().t.observe(this, new bu0(new fd2(this)));
        K2().s.observe(this, new bu0(new gd2(this)));
        K2().d.observe(this, new bu0(new cd2(this)));
    }

    @Override // defpackage.jj
    public final void E2(mc mcVar) {
        FragmentOtpBinding fragmentOtpBindingI2 = I2();
        fragmentOtpBindingI2.getRoot().setBackgroundColor(mcVar.S1(y2()));
        fragmentOtpBindingI2.title.setTextColor(mcVar.Q1(y2()));
        fragmentOtpBindingI2.subtitle.setTextColor(mcVar.S(y2()));
        fragmentOtpBindingI2.txtEmailOrPhone.setTextColor(mcVar.Q1(y2()));
        fragmentOtpBindingI2.txtRetryTitle.setTextColor(mcVar.Q1(y2()));
        fragmentOtpBindingI2.edtOtp.setTextColor(mcVar.Q1(y2()));
        fragmentOtpBindingI2.txtOtpRemainder.setTextColor(mcVar.S(y2()));
        fragmentOtpBindingI2.or.setTextColor(mcVar.S(y2()));
        H2();
    }

    public final void H2() {
        String string = getString(R.string.change_pass_remember);
        kb.e(string, "getString(R.string.change_pass_remember)");
        String string2 = getString(R.string.pass_login);
        kb.e(string2, "getString(R.string.pass_login)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + ' ' + string2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(qk3.b().Q1(y2())), 0, string.length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(y2(), R.color.green)), string.length() + 1, string2.length() + string.length() + 1, 17);
        I2().loginWithPass.setSpannableStringBuilder(spannableStringBuilder);
    }

    public final FragmentOtpBinding I2() {
        FragmentOtpBinding fragmentOtpBinding = this.k;
        if (fragmentOtpBinding != null) {
            return fragmentOtpBinding;
        }
        kb.m("binding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hd2 J2() {
        return (hd2) this.m.getValue();
    }

    public final OtpViewModel K2() {
        return (OtpViewModel) this.l.getValue();
    }

    @Override // wc3.b
    public final void b(long j) {
        FragmentOtpBinding fragmentOtpBindingI2 = I2();
        TextView textView = fragmentOtpBindingI2.txtRetry;
        kb.e(textView, "txtRetry");
        textView.setVisibility(8);
        TextView textView2 = fragmentOtpBindingI2.txtRetryTitle;
        kb.e(textView2, "txtRetryTitle");
        textView2.setVisibility(8);
        TextView textView3 = fragmentOtpBindingI2.txtOtpRemainder;
        kb.e(textView3, "txtOtpRemainder");
        textView3.setVisibility(0);
        K2().p = j;
        Object[] objArr = new Object[2];
        objArr[0] = y2().getResources().getString(R.string.otp_send);
        String strValueOf = String.valueOf(j / 60000);
        if (strValueOf.length() == 1) {
            strValueOf = "0".concat(strValueOf);
        }
        String strValueOf2 = String.valueOf((j % 60000) / 1000);
        if (strValueOf2.length() == 1) {
            strValueOf2 = "0".concat(strValueOf2);
        }
        objArr[1] = tf3.b(String.format("%s:%s", strValueOf, strValueOf2));
        String str = String.format("%s (%s)", Arrays.copyOf(objArr, 2));
        kb.e(str, "format(format, *args)");
        TextView textView4 = I2().txtOtpRemainder;
        textView4.setText(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView4.getText());
        spannableStringBuilder.setSpan(new ForegroundColorSpan(qk3.b().S(y2())), 0, y2().getResources().getString(R.string.otp_send).length(), 34);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(qk3.b().Q1(y2())), y2().getResources().getString(R.string.otp_send).length() + 1, str.length() + 1, 18);
        I2().txtOtpRemainder.setSpannableStringBuilder(spannableStringBuilder);
    }

    @Override // wc3.b
    public final void d() {
        FragmentOtpBinding fragmentOtpBindingI2 = I2();
        TextView textView = fragmentOtpBindingI2.txtRetry;
        kb.e(textView, "txtRetry");
        textView.setVisibility(0);
        TextView textView2 = fragmentOtpBindingI2.txtRetryTitle;
        kb.e(textView2, "txtRetryTitle");
        textView2.setVisibility(0);
        TextView textView3 = fragmentOtpBindingI2.txtOtpRemainder;
        kb.e(textView3, "txtOtpRemainder");
        textView3.setVisibility(8);
        fragmentOtpBindingI2.txtOtpRemainder.setText("");
        fragmentOtpBindingI2.txtRetry.setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentOtpBinding fragmentOtpBindingInflate = FragmentOtpBinding.inflate(getLayoutInflater());
        kb.e(fragmentOtpBindingInflate, "inflate(layoutInflater)");
        this.k = fragmentOtpBindingInflate;
        I2().setOtpViewModel(K2());
        I2().btnOtp.setEnabled(false);
        I2().btnOtp.setText(y2().getResources().getString(R.string.login_button));
        ObservableField<String> observableField = K2().n;
        String str = this.n;
        if (str == null) {
            kb.m("emailOrPhone");
            throw null;
        }
        observableField.set(str);
        I2().edtOtp.addTextChangedListener(new a());
        int i = 8;
        if (this.s) {
            Resources resources = y2().getResources();
            FragmentOtpBinding fragmentOtpBindingI2 = I2();
            fragmentOtpBindingI2.title.setText(resources.getString(R.string.change_pass_title));
            fragmentOtpBindingI2.subtitle.setText(resources.getString(R.string.change_pass_subtitle));
            if (qk2.v(getActivity())) {
                fragmentOtpBindingI2.editMobile.setVisibility(4);
            } else {
                fragmentOtpBindingI2.editMobile.setVisibility(8);
            }
            fragmentOtpBindingI2.txtRetry.setText(resources.getString(R.string.otp_retry));
            fragmentOtpBindingI2.txtRetry.setTextColor(ContextCompat.getColor(y2(), R.color.green));
            fragmentOtpBindingI2.txtRetryTitle.setText(resources.getString(R.string.otp_retry_title));
            TextView textView = fragmentOtpBindingI2.or;
            kb.e(textView, "or");
            textView.setVisibility(8);
            TextView textView2 = fragmentOtpBindingI2.loginWithPass;
            kb.e(textView2, "loginWithPass");
            textView2.setVisibility(8);
            ButtonWithLoading buttonWithLoading = fragmentOtpBindingI2.btnPass;
            kb.e(buttonWithLoading, "btnPass");
            buttonWithLoading.setVisibility(8);
            fragmentOtpBindingI2.btnOtp.setText(resources.getString(R.string.pass_change_new));
        } else if (this.o) {
            Resources resources2 = y2().getResources();
            FragmentOtpBinding fragmentOtpBindingI22 = I2();
            fragmentOtpBindingI22.title.setText(resources2.getString(R.string.sign_up_welcome_title));
            fragmentOtpBindingI22.subtitle.setText(resources2.getString(R.string.otp_subTitle));
            fragmentOtpBindingI22.txtRetry.setText(resources2.getString(R.string.otp_retry));
            fragmentOtpBindingI22.txtRetry.setTextColor(ContextCompat.getColor(y2(), R.color.green));
            fragmentOtpBindingI22.txtRetryTitle.setText(resources2.getString(R.string.otp_retry_title));
            TextView textView3 = fragmentOtpBindingI22.or;
            kb.e(textView3, "or");
            textView3.setVisibility(8);
            ButtonWithLoading buttonWithLoading2 = fragmentOtpBindingI22.btnPass;
            kb.e(buttonWithLoading2, "btnPass");
            buttonWithLoading2.setVisibility(8);
            TextView textView4 = fragmentOtpBindingI22.loginWithPass;
            kb.e(textView4, "loginWithPass");
            textView4.setVisibility(8);
            fragmentOtpBindingI22.btnOtp.setText(resources2.getString(R.string.otp_sign_up));
        } else if (this.q) {
            Resources resources3 = y2().getResources();
            FragmentOtpBinding fragmentOtpBindingI23 = I2();
            fragmentOtpBindingI23.title.setText(resources3.getString(R.string.change_pass_title));
            fragmentOtpBindingI23.subtitle.setText(resources3.getString(R.string.change_pass_subtitle));
            fragmentOtpBindingI23.txtRetry.setText(resources3.getString(R.string.otp_retry));
            fragmentOtpBindingI23.txtRetry.setTextColor(ContextCompat.getColor(y2(), R.color.green));
            fragmentOtpBindingI23.txtRetryTitle.setText(resources3.getString(R.string.otp_retry_title));
            TextView textView5 = fragmentOtpBindingI23.or;
            kb.e(textView5, "or");
            textView5.setVisibility(8);
            TextView textView6 = fragmentOtpBindingI23.loginWithPass;
            kb.e(textView6, "loginWithPass");
            textView6.setVisibility(0);
            ButtonWithLoading buttonWithLoading3 = fragmentOtpBindingI23.btnPass;
            kb.e(buttonWithLoading3, "btnPass");
            buttonWithLoading3.setVisibility(8);
            fragmentOtpBindingI23.btnOtp.setText(resources3.getString(R.string.otp_continue));
            H2();
        } else if (this.r) {
            Resources resources4 = y2().getResources();
            FragmentOtpBinding fragmentOtpBindingI24 = I2();
            fragmentOtpBindingI24.title.setText(resources4.getString(R.string.login_welcome_title));
            fragmentOtpBindingI24.subtitle.setText(resources4.getString(R.string.otp_subTitle));
            fragmentOtpBindingI24.txtRetry.setText(resources4.getString(R.string.otp_retry));
            fragmentOtpBindingI24.txtRetry.setTextColor(ContextCompat.getColor(y2(), R.color.green));
            fragmentOtpBindingI24.txtRetryTitle.setText(resources4.getString(R.string.otp_retry_title));
            TextView textView7 = fragmentOtpBindingI24.or;
            kb.e(textView7, "or");
            textView7.setVisibility(0);
            ButtonWithLoading buttonWithLoading4 = fragmentOtpBindingI24.btnPass;
            kb.e(buttonWithLoading4, "btnPass");
            buttonWithLoading4.setVisibility(0);
            TextView textView8 = fragmentOtpBindingI24.loginWithPass;
            kb.e(textView8, "loginWithPass");
            textView8.setVisibility(8);
            fragmentOtpBindingI24.btnOtp.setText(resources4.getString(R.string.otp_login));
            fragmentOtpBindingI24.btnPass.setText(resources4.getString(R.string.otp_login_with_pass));
        } else {
            Resources resources5 = y2().getResources();
            FragmentOtpBinding fragmentOtpBindingI25 = I2();
            fragmentOtpBindingI25.title.setText(resources5.getString(R.string.login_welcome_title));
            fragmentOtpBindingI25.subtitle.setText(resources5.getString(R.string.otp_subTitle));
            fragmentOtpBindingI25.txtRetry.setText(resources5.getString(R.string.otp_retry));
            fragmentOtpBindingI25.txtRetry.setTextColor(ContextCompat.getColor(y2(), R.color.green));
            fragmentOtpBindingI25.txtRetryTitle.setText(resources5.getString(R.string.otp_retry_title));
            fragmentOtpBindingI25.btnOtp.setText(resources5.getString(R.string.otp_login));
            TextView textView9 = fragmentOtpBindingI25.or;
            kb.e(textView9, "or");
            textView9.setVisibility(8);
            TextView textView10 = fragmentOtpBindingI25.loginWithPass;
            kb.e(textView10, "loginWithPass");
            textView10.setVisibility(8);
            ButtonWithLoading buttonWithLoading5 = fragmentOtpBindingI25.btnPass;
            kb.e(buttonWithLoading5, "btnPass");
            buttonWithLoading5.setVisibility(8);
        }
        if (wc3.a().b) {
            I2().txtRetry.setEnabled(false);
        }
        wc3.a().b(K2().p);
        ScrollView scrollView = I2().scrollView;
        TextView textView11 = I2().title;
        kb.e(textView11, "binding.title");
        B2(scrollView, textView11);
        y2().Q();
        ButtonWithLoading buttonWithLoading6 = I2().btnOtp;
        kb.e(buttonWithLoading6, "binding.btnOtp");
        je0.D(buttonWithLoading6, new uq1(this, i));
        TextView textView12 = I2().txtRetry;
        kb.e(textView12, "binding.txtRetry");
        je0.D(textView12, new xo(this, 9));
        View root = I2().getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.z.clear();
    }

    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        wc3.a().a.add(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        wc3.a().a.remove(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj
    public final void u2() {
        this.z.clear();
    }

    @Override // defpackage.jj
    public final void w2() {
        String strA = J2().a();
        kb.e(strA, "otpArgs.emailOrPhone");
        this.n = strA;
        this.o = J2().f();
        this.p = J2().g();
        this.q = J2().b();
        this.r = J2().c();
        this.s = J2().d();
        String strE = J2().e();
        kb.e(strE, "otpArgs.password");
        this.y = strE;
    }

    @Override // defpackage.jj
    public final String x2() {
        String string = y2().getResources().getString(R.string.otp_title);
        kb.e(string, "baseActivity.resources.g…tring(R.string.otp_title)");
        return string;
    }
}
