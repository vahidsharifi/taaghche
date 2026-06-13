package ir.taaghche.register.changePass;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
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
import defpackage.fp1;
import defpackage.fz;
import defpackage.ja1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.mc;
import defpackage.p12;
import defpackage.qa3;
import defpackage.rw1;
import defpackage.s51;
import defpackage.t81;
import defpackage.w31;
import defpackage.y31;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;
import ir.taaghche.register.databinding.FragmentChangePasswordBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ChangePasswordFragment extends ja1 {
    public static final /* synthetic */ int q = 0;
    public FragmentChangePasswordBinding k;
    public final bq1 l;
    public final NavArgsLazy m;
    public boolean n;
    public String o;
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

    public static final class g extends fp1 implements y31<zx2<? extends s51>, jq3> {
        public g() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(zx2<? extends s51> zx2Var) {
            zx2<? extends s51> zx2Var2 = zx2Var;
            kb.f(zx2Var2, "result");
            if (zx2Var2 instanceof zx2.c) {
                ChangePasswordFragment.this.y2().finish();
            } else if (zx2Var2 instanceof zx2.b) {
                ChangePasswordFragment changePasswordFragment = ChangePasswordFragment.this;
                String str = ((zx2.b) zx2Var2).a;
                int i = ChangePasswordFragment.q;
                changePasswordFragment.G2().txtPasswordInputLayout.setErrorIconDrawable((Drawable) null);
                changePasswordFragment.G2().txtPasswordInputLayout.setError(str);
            } else if (zx2Var2 instanceof zx2.a) {
                if (((zx2.a) zx2Var2).a) {
                    ChangePasswordFragment.this.G2().btnChangePass.c();
                } else {
                    ChangePasswordFragment.this.G2().btnChangePass.a();
                }
            }
            return jq3.a;
        }
    }

    public static final class h extends fp1 implements y31<zx2<? extends s51>, jq3> {
        public h() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(zx2<? extends s51> zx2Var) {
            zx2<? extends s51> zx2Var2 = zx2Var;
            kb.f(zx2Var2, "result");
            if (!(zx2Var2 instanceof zx2.c)) {
                if (zx2Var2 instanceof zx2.b) {
                    ChangePasswordFragment changePasswordFragment = ChangePasswordFragment.this;
                    String str = ((zx2.b) zx2Var2).a;
                    int i = ChangePasswordFragment.q;
                    changePasswordFragment.G2().txtPasswordInputLayout.setErrorIconDrawable((Drawable) null);
                    changePasswordFragment.G2().txtPasswordInputLayout.setError(str);
                } else if (zx2Var2 instanceof zx2.a) {
                    if (((zx2.a) zx2Var2).a) {
                        ChangePasswordFragment.this.G2().btnChangePass.c();
                    } else {
                        ChangePasswordFragment.this.G2().btnChangePass.a();
                    }
                }
            }
            return jq3.a;
        }
    }

    public ChangePasswordFragment() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(ChangePasswordViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
        this.m = new NavArgsLazy(at2.a(fz.class), new a(this));
        this.o = "";
    }

    @Override // defpackage.jj
    public final qa3 A2() {
        return H2();
    }

    @Override // defpackage.jj
    public final void D2() {
        super.D2();
        H2().k.observe(this, new bu0(new g()));
        H2().j.observe(this, new bu0(new h()));
    }

    @Override // defpackage.jj
    public final void E2(mc mcVar) {
        FragmentChangePasswordBinding fragmentChangePasswordBindingG2 = G2();
        fragmentChangePasswordBindingG2.getRoot().setBackgroundColor(mcVar.S1(y2()));
        fragmentChangePasswordBindingG2.title.setTextColor(mcVar.Q1(y2()));
        fragmentChangePasswordBindingG2.subtitle.setTextColor(mcVar.Q1(y2()));
        fragmentChangePasswordBindingG2.edtPasswordInputLayout.setTextColor(mcVar.Q1(y2()));
        fragmentChangePasswordBindingG2.edtPasswordInputLayout.setHighlightColor(ContextCompat.getColor(y2(), R.color.green_light));
        TextInputLayout textInputLayout = fragmentChangePasswordBindingG2.txtPasswordInputLayout;
        textInputLayout.setBoxStrokeColorStateList(mcVar.M1(y2()));
        textInputLayout.setDefaultHintTextColor(mcVar.e1(y2()));
        textInputLayout.setStartIconTintList(mcVar.e1(y2()));
        textInputLayout.setEndIconTintList(mcVar.i0(y2()));
    }

    public final FragmentChangePasswordBinding G2() {
        FragmentChangePasswordBinding fragmentChangePasswordBinding = this.k;
        if (fragmentChangePasswordBinding != null) {
            return fragmentChangePasswordBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final ChangePasswordViewModel H2() {
        return (ChangePasswordViewModel) this.l.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentChangePasswordBinding fragmentChangePasswordBindingInflate = FragmentChangePasswordBinding.inflate(getLayoutInflater());
        kb.e(fragmentChangePasswordBindingInflate, "inflate(layoutInflater)");
        this.k = fragmentChangePasswordBindingInflate;
        G2().setViewModel(H2());
        G2().setCode(this.o);
        G2().setIsProfile(Boolean.valueOf(this.n));
        G2().btnChangePass.setEnabled(false);
        FragmentChangePasswordBinding fragmentChangePasswordBindingG2 = G2();
        EditText editText = fragmentChangePasswordBindingG2.edtPasswordInputLayout;
        TextInputLayout textInputLayout = fragmentChangePasswordBindingG2.txtPasswordInputLayout;
        kb.e(textInputLayout, "txtPasswordInputLayout");
        EditText editText2 = fragmentChangePasswordBindingG2.edtPasswordInputLayout;
        kb.e(editText2, "edtPasswordInputLayout");
        ButtonWithLoading buttonWithLoading = fragmentChangePasswordBindingG2.btnChangePass;
        kb.e(buttonWithLoading, "btnChangePass");
        editText.addTextChangedListener(new rw1(textInputLayout, editText2, buttonWithLoading, R.drawable.ic_change_pass));
        if (this.n) {
            G2().title.setText(requireActivity().getString(R.string.pass_change));
            G2().subtitle.setText(requireActivity().getString(R.string.enter_your_new_password));
            G2().txtPasswordInputLayout.setHint(getResources().getString(R.string.pass_new_text));
            G2().btnChangePass.setText(getResources().getString(R.string.otp_continue));
        } else {
            G2().title.setText(requireActivity().getString(R.string.recovery_password));
            G2().subtitle.setText(requireActivity().getString(R.string.enter_your_new_password));
            G2().txtPasswordInputLayout.setHint(getResources().getString(R.string.pass_text));
            G2().btnChangePass.setText(getResources().getString(R.string.pass_change));
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jj
    public final void w2() {
        this.n = ((fz) this.m.getValue()).b();
        String strA = ((fz) this.m.getValue()).a();
        kb.e(strA, "args.code");
        this.o = strA;
    }

    @Override // defpackage.jj
    public final String x2() {
        String string = y2().getResources().getString(R.string.change_pass_title);
        kb.e(string, "baseActivity.resources.g…string.change_pass_title)");
        return string;
    }
}
