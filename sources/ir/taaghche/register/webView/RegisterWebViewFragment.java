package ir.taaghche.register.webView;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebViewClient;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.at2;
import defpackage.bq1;
import defpackage.bu0;
import defpackage.c23;
import defpackage.c92;
import defpackage.fi3;
import defpackage.fp1;
import defpackage.ht2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.kx3;
import defpackage.m70;
import defpackage.mc;
import defpackage.ox2;
import defpackage.p12;
import defpackage.pk0;
import defpackage.qa3;
import defpackage.qk2;
import defpackage.qt2;
import defpackage.rt0;
import defpackage.rt2;
import defpackage.sl0;
import defpackage.st2;
import defpackage.t81;
import defpackage.tt2;
import defpackage.uc3;
import defpackage.v5;
import defpackage.vt2;
import defpackage.w31;
import defpackage.wt2;
import defpackage.xa2;
import defpackage.y31;
import defpackage.zc1;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.taaghche.register.base.BaseRegisterActivity;
import ir.taaghche.register.databinding.ActivityRegisterBinding;
import ir.taaghche.register.databinding.FragmentRegisterWebviewBinding;
import ir.taaghche.register.webView.RegisterWebViewViewModel.a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class RegisterWebViewFragment extends zc1 implements vt2 {
    public static final /* synthetic */ int B = 0;
    public Map<Integer, View> A = new LinkedHashMap();
    public kx3 k;
    public rt0 l;
    public final bq1 m;
    public final NavArgsLazy n;
    public String o;
    public int p;
    public boolean q;
    public FragmentRegisterWebviewBinding r;
    public final fi3 s;
    public final fi3 y;

    @SuppressLint({"ClickableViewAccessibility"})
    public final qt2 z;

    public static final class a extends fp1 implements y31<zx2<? extends c92>, jq3> {
        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(zx2<? extends c92> zx2Var) {
            zx2<? extends c92> zx2Var2 = zx2Var;
            kb.f(zx2Var2, "result");
            if (zx2Var2 instanceof zx2.c) {
                RegisterWebViewFragment registerWebViewFragment = RegisterWebViewFragment.this;
                if (registerWebViewFragment.q) {
                    registerWebViewFragment.y2().P();
                } else {
                    rt0 rt0Var = registerWebViewFragment.l;
                    if (rt0Var == null) {
                        kb.m("eventFlowBus");
                        throw null;
                    }
                    rt0Var.e(new ht2(5));
                    RegisterWebViewFragment.this.y2().finish();
                }
            }
            return jq3.a;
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

    public static final class h extends fp1 implements w31<WebChromeClient> {
        public h() {
            super(0);
        }

        @Override // defpackage.w31
        public final WebChromeClient invoke() {
            RegisterWebViewFragment registerWebViewFragment = RegisterWebViewFragment.this;
            registerWebViewFragment.getClass();
            return new rt2(registerWebViewFragment);
        }
    }

    public static final class i extends fp1 implements w31<WebViewClient> {
        public i() {
            super(0);
        }

        @Override // defpackage.w31
        public final WebViewClient invoke() {
            RegisterWebViewFragment registerWebViewFragment = RegisterWebViewFragment.this;
            return new st2(registerWebViewFragment, registerWebViewFragment.y2());
        }
    }

    public RegisterWebViewFragment() {
        bq1 bq1VarP = t81.p(new d(new c(this)));
        this.m = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(RegisterWebViewViewModel.class), new e(bq1VarP), new f(bq1VarP), new g(this, bq1VarP));
        this.n = new NavArgsLazy(at2.a(tt2.class), new b(this));
        this.p = -1;
        this.s = (fi3) t81.o(new h());
        this.y = (fi3) t81.o(new i());
        this.z = qt2.a;
    }

    @Override // defpackage.jj
    public final qa3 A2() {
        return J2();
    }

    @Override // defpackage.jj
    public final void E2(mc mcVar) {
    }

    public final void G2() {
        BaseRegisterActivity baseRegisterActivityY2 = y2();
        String strI2 = I2();
        ActivityRegisterBinding activityRegisterBindingN = baseRegisterActivityY2.N();
        activityRegisterBindingN.txtTitle.setAlpha(0.0f);
        activityRegisterBindingN.txtTitle.setTranslationY(baseRegisterActivityY2.getResources().getDimensionPixelSize(R.dimen.action_bar_height) / 2.0f);
        activityRegisterBindingN.txtTitle.setText(strI2);
        activityRegisterBindingN.txtTitle.animate().alpha(1.0f).translationY(0.0f).setDuration(359L).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tt2 H2() {
        return (tt2) this.n.getValue();
    }

    public final String I2() {
        int i2 = this.p;
        if (i2 == 1) {
            String string = y2().getResources().getString(R.string.login_terms_condition);
            kb.e(string, "baseActivity.resources.g…ng.login_terms_condition)");
            return string;
        }
        if (i2 != 2) {
            return "";
        }
        String string2 = y2().getResources().getString(R.string.device_management);
        kb.e(string2, "baseActivity.resources.g…string.device_management)");
        return string2;
    }

    public final RegisterWebViewViewModel J2() {
        return (RegisterWebViewViewModel) this.m.getValue();
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    public final void K2() {
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding = this.r;
        if (fragmentRegisterWebviewBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentRegisterWebviewBinding.webView.getSettings().setJavaScriptEnabled(true);
        fragmentRegisterWebviewBinding.webView.getSettings().setDomStorageEnabled(true);
        fragmentRegisterWebviewBinding.webView.getSettings().setLoadWithOverviewMode(false);
        fragmentRegisterWebviewBinding.webView.getSettings().setUseWideViewPort(false);
        fragmentRegisterWebviewBinding.webView.stopLoading();
        fragmentRegisterWebviewBinding.webView.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        fragmentRegisterWebviewBinding.webView.setOnTouchListener(this.z);
        fragmentRegisterWebviewBinding.webView.setWebChromeClient((WebChromeClient) this.s.getValue());
        fragmentRegisterWebviewBinding.webView.setWebViewClient((WebViewClient) this.y.getValue());
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(fragmentRegisterWebviewBinding.webView, true);
        } else {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        WebStorage.getInstance().deleteAllData();
    }

    @Override // defpackage.vt2
    public final void a() {
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding = this.r;
        if (fragmentRegisterWebviewBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentRegisterWebviewBinding.webView.destroy();
        y2().onBackPressed();
    }

    @Override // defpackage.vt2
    public final void c(String str) {
    }

    @Override // defpackage.vt2
    public final void h1(pk0 pk0Var) {
        if (this.q) {
            y2().P();
        } else {
            y2().finish();
        }
    }

    @Override // defpackage.vt2
    public final void login(String str) {
        RegisterWebViewViewModel registerWebViewViewModelJ2 = J2();
        registerWebViewViewModelJ2.getClass();
        xa2<ox2<c92>> xa2VarF = registerWebViewViewModelJ2.g.f().f(new uc3(str));
        kb.f(xa2VarF, "<this>");
        sl0 sl0VarE = xa2VarF.d(v5.a()).h(c23.c).e(registerWebViewViewModelJ2.new a());
        m70 m70Var = registerWebViewViewModelJ2.a;
        if (m70Var != null) {
            m70Var.a(sl0VarE);
        }
    }

    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w2();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_register_webview, null, false);
        kb.e(viewDataBindingInflate, "inflate(\n            lay…          false\n        )");
        this.r = (FragmentRegisterWebviewBinding) viewDataBindingInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"AddJavascriptInterface"})
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        if (J2().k != null) {
            int i2 = this.p;
            if (i2 == 2 || i2 == 1) {
                G2();
            }
            ObservableField<View> observableField = J2().k;
            if (observableField != null) {
                return observableField.get();
            }
            return null;
        }
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding = this.r;
        if (fragmentRegisterWebviewBinding == null) {
            kb.m("binding");
            throw null;
        }
        qk2.y(fragmentRegisterWebviewBinding.webView);
        y2().R();
        int i3 = this.p;
        if (i3 == 2 || i3 == 1) {
            G2();
        }
        if (Build.VERSION.SDK_INT >= 17) {
            FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding2 = this.r;
            if (fragmentRegisterWebviewBinding2 == null) {
                kb.m("binding");
                throw null;
            }
            fragmentRegisterWebviewBinding2.webView.addJavascriptInterface(new wt2(y2(), this), "AnalyticsWebInterface");
        }
        int i4 = this.p;
        if (i4 == 1) {
            K2();
            String str = this.o;
            if (str != null) {
                FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding3 = this.r;
                if (fragmentRegisterWebviewBinding3 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentRegisterWebviewBinding3.webView.loadUrl(str);
            }
        } else if (i4 == 2) {
            K2();
            String str2 = this.o;
            if (str2 != null) {
                FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding4 = this.r;
                if (fragmentRegisterWebviewBinding4 == null) {
                    kb.m("binding");
                    throw null;
                }
                fragmentRegisterWebviewBinding4.webView.loadUrl(str2);
            }
        }
        RegisterWebViewViewModel registerWebViewViewModelJ2 = J2();
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding5 = this.r;
        if (fragmentRegisterWebviewBinding5 == null) {
            kb.m("binding");
            throw null;
        }
        registerWebViewViewModelJ2.k = new ObservableField<>(fragmentRegisterWebviewBinding5.getRoot());
        J2().l.observe(getViewLifecycleOwner(), new bu0(new a()));
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding6 = this.r;
        if (fragmentRegisterWebviewBinding6 != null) {
            return fragmentRegisterWebviewBinding6.getRoot();
        }
        kb.m("binding");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.A.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ActivityRegisterBinding activityRegisterBindingN = y2().N();
        activityRegisterBindingN.txtTitle.setAlpha(1.0f);
        activityRegisterBindingN.txtTitle.animate().alpha(0.0f).translationY(r0.getResources().getDimensionPixelSize(R.dimen.action_bar_height) / 2.0f).setDuration(359L).start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj
    public final void u2() {
        this.A.clear();
    }

    @Override // defpackage.jj
    public final boolean v2() {
        int i2 = this.p;
        if (i2 != 1 && i2 != 2) {
            return false;
        }
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding = this.r;
        if (fragmentRegisterWebviewBinding == null) {
            kb.m("binding");
            throw null;
        }
        if (!fragmentRegisterWebviewBinding.webView.canGoBack()) {
            return false;
        }
        FragmentRegisterWebviewBinding fragmentRegisterWebviewBinding2 = this.r;
        if (fragmentRegisterWebviewBinding2 != null) {
            fragmentRegisterWebviewBinding2.webView.goBack();
            return true;
        }
        kb.m("binding");
        throw null;
    }

    @Override // defpackage.jj
    public final void w2() {
        this.p = H2().b();
        this.o = H2().c();
        this.q = H2().a();
    }

    @Override // defpackage.jj
    public final String x2() {
        return I2();
    }
}
