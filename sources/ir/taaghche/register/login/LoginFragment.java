package ir.taaghche.register.login;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import defpackage.ar1;
import defpackage.at2;
import defpackage.aw1;
import defpackage.bq1;
import defpackage.br1;
import defpackage.bu0;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.dw1;
import defpackage.fp1;
import defpackage.je0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.mc;
import defpackage.p12;
import defpackage.pk2;
import defpackage.qa3;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.rw1;
import defpackage.t81;
import defpackage.w31;
import defpackage.xv1;
import defpackage.yb1;
import defpackage.yv1;
import defpackage.zv1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;
import ir.taaghche.register.databinding.FragmentLoginBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class LoginFragment extends yb1 {
    public static final /* synthetic */ int r = 0;
    public FragmentLoginBinding k;
    public final bq1 l;
    public final NavArgsLazy m;
    public boolean n;
    public boolean o;
    public ActivityResultLauncher<Intent> p;
    public Map<Integer, View> q = new LinkedHashMap();

    public static final class a extends fp1 implements w31<Bundle> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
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

    public static final class b extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.a;
        }
    }

    public static final class c extends fp1 implements w31<ViewModelStoreOwner> {
        public final /* synthetic */ w31 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(w31 w31Var) {
            super(0);
            this.a = w31Var;
        }

        @Override // defpackage.w31
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    public static final class d extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(bq1 bq1Var) {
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

    public static final class e extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(bq1 bq1Var) {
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

    public static final class f extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ bq1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment, bq1 bq1Var) {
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

    public LoginFragment() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(LoginViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
        this.m = new NavArgsLazy(at2.a(dw1.class), new a(this));
    }

    @Override // defpackage.jj
    public final qa3 A2() {
        return I2();
    }

    @Override // defpackage.jj
    public final void D2() {
        super.D2();
        I2().o.observe(this, new bu0(new cw1(this)));
        I2().p.observe(this, new bu0(new aw1(this)));
        I2().q.observe(this, new bu0(new bw1(this)));
        I2().r.observe(this, new bu0(new zv1(this)));
        I2().s.observe(this, new bu0(new xv1(this)));
        I2().d.observe(this, new bu0(new yv1(this)));
    }

    @Override // defpackage.jj
    public final void E2(mc mcVar) {
        FragmentLoginBinding fragmentLoginBindingH2 = H2();
        fragmentLoginBindingH2.getRoot().setBackgroundColor(mcVar.S1(y2()));
        fragmentLoginBindingH2.title.setTextColor(mcVar.Q1(y2()));
        fragmentLoginBindingH2.subtitle.setTextColor(mcVar.S(y2()));
        fragmentLoginBindingH2.txtGoogle.setTextColor(mcVar.Q1(y2()));
        fragmentLoginBindingH2.or.setTextColor(mcVar.S(y2()));
        fragmentLoginBindingH2.edtLoginInputLayout.setTextColor(mcVar.Q1(y2()));
        fragmentLoginBindingH2.edtLoginInputLayout.setHighlightColor(ContextCompat.getColor(y2(), R.color.green_light));
        TextInputLayout textInputLayout = H2().txtLoginInputLayout;
        textInputLayout.setBoxStrokeColorStateList(mcVar.M1(y2()));
        textInputLayout.setDefaultHintTextColor(mcVar.e1(y2()));
        textInputLayout.setStartIconTintList(mcVar.e1(y2()));
        if (this.n) {
            J2();
        }
    }

    public final void G2(boolean z) {
        String string = getString(z ? R.string.login_member : R.string.sign_up_member);
        kb.e(string, "if (isLogin) getString(R…(R.string.sign_up_member)");
        String string2 = getString(z ? R.string.login_enter : R.string.sign_up_enter);
        kb.e(string2, "if (isLogin) getString(R…g(R.string.sign_up_enter)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string + ' ' + string2);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(qk3.b().Q1(y2())), 0, string.length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(y2(), R.color.green)), string.length() + 1, string2.length() + string.length() + 1, 17);
        H2().txtLogin.setSpannableStringBuilder(spannableStringBuilder);
    }

    public final FragmentLoginBinding H2() {
        FragmentLoginBinding fragmentLoginBinding = this.k;
        if (fragmentLoginBinding != null) {
            return fragmentLoginBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final LoginViewModel I2() {
        return (LoginViewModel) this.l.getValue();
    }

    public final void J2() {
        String string = y2().getResources().getString(R.string.sign_up_rules_main);
        kb.e(string, "baseActivity.resources.g…tring.sign_up_rules_main)");
        String string2 = y2().getResources().getString(R.string.sign_up_rules_first);
        kb.e(string2, "baseActivity.resources.g…ring.sign_up_rules_first)");
        String string3 = y2().getResources().getString(R.string.sign_up_rules_second);
        kb.e(string3, "baseActivity.resources.g…ing.sign_up_rules_second)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(qk3.b().S(y2())), 0, string2.length(), 34);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(y2(), R.color.green)), string2.length() + 1, string3.length(), 34);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(qk3.b().S(y2())), string3.length() + 1, string.length(), 34);
        H2().rules.setTextSize(1, qk2.d(y2().getResources().getDimension(R.dimen.text_size_mini), y2()));
        H2().rules.setSpannableStringBuilder(spannableStringBuilder);
    }

    public final void K2(String str) {
        H2().txtLoginInputLayout.setErrorIconDrawable((Drawable) null);
        H2().txtLoginInputLayout.setError(str);
    }

    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ar1(this));
        kb.e(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…signUp, result)\n        }");
        this.p = activityResultLauncherRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentLoginBinding fragmentLoginBindingInflate = FragmentLoginBinding.inflate(getLayoutInflater());
        kb.e(fragmentLoginBindingInflate, "inflate(layoutInflater)");
        this.k = fragmentLoginBindingInflate;
        H2().setSplash(Boolean.valueOf(this.o));
        H2().setSignUp(Boolean.valueOf(this.n));
        H2().setLoginViewModel(I2());
        H2().btnLogin.setEnabled(false);
        H2().btnLogin.setText(y2().getResources().getString(R.string.login_button));
        FragmentLoginBinding fragmentLoginBindingH2 = H2();
        EditText editText = fragmentLoginBindingH2.edtLoginInputLayout;
        TextInputLayout textInputLayout = fragmentLoginBindingH2.txtLoginInputLayout;
        kb.e(textInputLayout, "txtLoginInputLayout");
        EditText editText2 = fragmentLoginBindingH2.edtLoginInputLayout;
        kb.e(editText2, "edtLoginInputLayout");
        ButtonWithLoading buttonWithLoading = fragmentLoginBindingH2.btnLogin;
        kb.e(buttonWithLoading, "btnLogin");
        editText.addTextChangedListener(new rw1(textInputLayout, editText2, buttonWithLoading, R.drawable.ic_phone_email));
        LinearLayout linearLayout = H2().linearGoogle;
        kb.e(linearLayout, "binding.linearGoogle");
        je0.D(linearLayout, new br1(this, 11));
        if (this.n) {
            Resources resources = y2().getResources();
            FragmentLoginBinding fragmentLoginBindingH22 = H2();
            fragmentLoginBindingH22.title.setText(resources.getString(R.string.sign_up_welcome_title));
            fragmentLoginBindingH22.subtitle.setText(resources.getString(R.string.sign_up_welcome_subtitle));
            fragmentLoginBindingH22.txtGoogle.setText(resources.getString(R.string.sign_up_google));
            fragmentLoginBindingH22.imgGoogle.setImageDrawable(ContextCompat.getDrawable(y2(), R.drawable.googleg_standard_color_18));
            J2();
            G2(false);
        } else {
            Resources resources2 = y2().getResources();
            FragmentLoginBinding fragmentLoginBindingH23 = H2();
            fragmentLoginBindingH23.title.setText(resources2.getString(R.string.login_welcome_title));
            fragmentLoginBindingH23.subtitle.setText(resources2.getString(R.string.login_welcome_subtitle));
            fragmentLoginBindingH23.txtGoogle.setText(resources2.getString(R.string.login_google));
            fragmentLoginBindingH23.imgGoogle.setImageDrawable(ContextCompat.getDrawable(y2(), R.drawable.googleg_standard_color_18));
            fragmentLoginBindingH23.rules.setText(resources2.getString(R.string.login_rules));
            fragmentLoginBindingH23.rules.setTextColor(ContextCompat.getColor(y2(), R.color.green));
            fragmentLoginBindingH23.rules.setTextSize(1, qk2.d(resources2.getDimension(R.dimen.text_size_small), y2()));
            G2(true);
        }
        ScrollView scrollView = H2().scrollView;
        TextView textView = H2().title;
        kb.e(textView, "binding.title");
        B2(scrollView, textView);
        y2().Q();
        pk2 pk2Var = this.a;
        jq3 jq3Var = null;
        if (pk2Var == null) {
            kb.m("prefs");
            throw null;
        }
        String string = pk2Var.a.getString("PREFS_LAST_ACCOUNT_MAIL", null);
        if (string != null) {
            I2().g.set(string);
            jq3Var = jq3.a;
        }
        if (jq3Var == null) {
            I2().g.set("");
        }
        View root = H2().getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.q.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj
    public final void u2() {
        this.q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jj
    public final void w2() {
        this.n = ((dw1) this.m.getValue()).a();
        this.o = ((dw1) this.m.getValue()).b();
    }

    @Override // defpackage.jj
    public final String x2() {
        String string = y2().getResources().getString(R.string.login_enter);
        kb.e(string, "baseActivity.resources.g…ing(R.string.login_enter)");
        return string;
    }
}
