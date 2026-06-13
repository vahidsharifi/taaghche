package ir.taaghche.register.pass;

import android.content.res.Resources;
import android.os.Bundle;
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
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.at2;
import defpackage.bq1;
import defpackage.bu0;
import defpackage.ef2;
import defpackage.ff2;
import defpackage.fp1;
import defpackage.gf2;
import defpackage.kb;
import defpackage.kc1;
import defpackage.mc;
import defpackage.p12;
import defpackage.qa3;
import defpackage.rw1;
import defpackage.t81;
import defpackage.w31;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;
import ir.taaghche.register.databinding.FragmentPasswordBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class PasswordFragment extends kc1 {
    public FragmentPasswordBinding k;
    public final bq1 l;
    public final NavArgsLazy m;
    public String n;
    public boolean o;
    public Map<Integer, View> p = new LinkedHashMap();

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

    public PasswordFragment() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(PasswordViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
        this.m = new NavArgsLazy(at2.a(gf2.class), new a(this));
    }

    @Override // defpackage.jj
    public final qa3 A2() {
        return I2();
    }

    @Override // defpackage.jj
    public final void D2() {
        super.D2();
        I2().p.observe(this, new bu0(new ff2(this)));
        I2().d.observe(this, new bu0(new ef2(this)));
    }

    @Override // defpackage.jj
    public final void E2(mc mcVar) {
        FragmentPasswordBinding fragmentPasswordBindingG2 = G2();
        fragmentPasswordBindingG2.getRoot().setBackgroundColor(mcVar.S1(y2()));
        fragmentPasswordBindingG2.title.setTextColor(mcVar.Q1(y2()));
        fragmentPasswordBindingG2.subtitle.setTextColor(mcVar.Q1(y2()));
        fragmentPasswordBindingG2.txtEmailOrPhone.setTextColor(mcVar.Q1(y2()));
        fragmentPasswordBindingG2.or.setTextColor(mcVar.S(y2()));
        fragmentPasswordBindingG2.edtPasswordInputLayout.setTextColor(mcVar.Q1(y2()));
        fragmentPasswordBindingG2.edtPasswordInputLayout.setHighlightColor(ContextCompat.getColor(y2(), R.color.green_light));
        fragmentPasswordBindingG2.edtPasswordInputLayout.setInputType(TsExtractor.TS_STREAM_TYPE_AC3);
        TextInputLayout textInputLayout = fragmentPasswordBindingG2.txtPasswordInputLayout;
        textInputLayout.setBoxStrokeColorStateList(mcVar.M1(y2()));
        textInputLayout.setDefaultHintTextColor(mcVar.e1(y2()));
        textInputLayout.setStartIconTintList(mcVar.e1(y2()));
        textInputLayout.setEndIconTintList(mcVar.i0(y2()));
    }

    public final FragmentPasswordBinding G2() {
        FragmentPasswordBinding fragmentPasswordBinding = this.k;
        if (fragmentPasswordBinding != null) {
            return fragmentPasswordBinding;
        }
        kb.m("binding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gf2 H2() {
        return (gf2) this.m.getValue();
    }

    public final PasswordViewModel I2() {
        return (PasswordViewModel) this.l.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentPasswordBinding fragmentPasswordBindingInflate = FragmentPasswordBinding.inflate(getLayoutInflater());
        kb.e(fragmentPasswordBindingInflate, "inflate(layoutInflater)");
        this.k = fragmentPasswordBindingInflate;
        G2().setPassViewModel(I2());
        G2().setSplash(Boolean.valueOf(this.o));
        G2().btnPass.setEnabled(false);
        G2().btnPass.setText(y2().getResources().getString(R.string.pass_login));
        ObservableField<String> observableField = I2().n;
        String str = this.n;
        if (str == null) {
            kb.m("emailOrPhone");
            throw null;
        }
        observableField.set(str);
        FragmentPasswordBinding fragmentPasswordBindingG2 = G2();
        EditText editText = fragmentPasswordBindingG2.edtPasswordInputLayout;
        TextInputLayout textInputLayout = fragmentPasswordBindingG2.txtPasswordInputLayout;
        kb.e(textInputLayout, "txtPasswordInputLayout");
        EditText editText2 = fragmentPasswordBindingG2.edtPasswordInputLayout;
        kb.e(editText2, "edtPasswordInputLayout");
        ButtonWithLoading buttonWithLoading = fragmentPasswordBindingG2.btnPass;
        kb.e(buttonWithLoading, "btnPass");
        editText.addTextChangedListener(new rw1(textInputLayout, editText2, buttonWithLoading, R.drawable.ic_change_pass));
        TextView textView = G2().txtEmailOrPhone;
        String str2 = this.n;
        if (str2 == null) {
            kb.m("emailOrPhone");
            throw null;
        }
        textView.setText(str2);
        Resources resources = y2().getResources();
        FragmentPasswordBinding fragmentPasswordBindingG22 = G2();
        fragmentPasswordBindingG22.title.setText(resources.getString(R.string.login_welcome_title));
        fragmentPasswordBindingG22.subtitle.setText(resources.getString(R.string.pass_welcome_subtitle));
        TextView textView2 = fragmentPasswordBindingG22.or;
        kb.e(textView2, "or");
        textView2.setVisibility(0);
        ButtonWithLoading buttonWithLoading2 = fragmentPasswordBindingG22.btnOtp;
        kb.e(buttonWithLoading2, "btnOtp");
        buttonWithLoading2.setVisibility(0);
        fragmentPasswordBindingG22.btnOtp.setText(resources.getString(R.string.pass_login_otp));
        ScrollView scrollView = G2().scrollView;
        TextView textView3 = G2().title;
        kb.e(textView3, "binding.title");
        B2(scrollView, textView3);
        y2().Q();
        View root = G2().getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.jj
    public final void u2() {
        this.p.clear();
    }

    @Override // defpackage.jj
    public final void w2() {
        String strA = H2().a();
        kb.e(strA, "passwordArgs.emailOrPhone");
        this.n = strA;
        H2().b();
        this.o = H2().c();
    }

    @Override // defpackage.jj
    public final String x2() {
        String string = y2().getResources().getString(R.string.pass_title);
        kb.e(string, "baseActivity.resources.g…ring(R.string.pass_title)");
        return string;
    }
}
