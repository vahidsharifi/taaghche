package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentInvitationLinkBinding;
import ir.mservices.mybook.invitation.link.InvitationLinkViewModel;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bl1 extends rb1 {
    public static final /* synthetic */ int A = 0;
    public LayoutInflater p;
    public FragmentInvitationLinkBinding q;
    public final bq1 r;
    public FrameLayout s;
    public NoConnectionLayoutBinding y;
    public Map<Integer, View> z = new LinkedHashMap();

    public static final class a extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.a;
        }
    }

    public static final class b extends fp1 implements w31<ViewModelStoreOwner> {
        public final /* synthetic */ w31 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(w31 w31Var) {
            super(0);
            this.a = w31Var;
        }

        @Override // defpackage.w31
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    public static final class c extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(bq1 bq1Var) {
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

    public static final class d extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(bq1 bq1Var) {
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

    public static final class e extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ bq1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment, bq1 bq1Var) {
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

    public bl1() {
        bq1 bq1VarP = t81.p(new b(new a(this)));
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(InvitationLinkViewModel.class), new c(bq1VarP), new d(bq1VarP), new e(this, bq1VarP));
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        FragmentInvitationLinkBinding fragmentInvitationLinkBinding = this.q;
        if (fragmentInvitationLinkBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentInvitationLinkBinding.txtTitle.setTextColor(mcVar.Q1(this.h));
        fragmentInvitationLinkBinding.txtDescription.setTextColor(mcVar.S(this.h));
        fragmentInvitationLinkBinding.txtLink.setTextColor(mcVar.Q1(this.h));
        fragmentInvitationLinkBinding.txtLink.setBackground(mcVar.b2(this.h));
        fragmentInvitationLinkBinding.progress.setBarColor(mcVar.l2(this.h));
    }

    public final InvitationLinkViewModel P2() {
        return (InvitationLinkViewModel) this.r.getValue();
    }

    public final void Q2() {
        LayoutInflater layoutInflater = this.p;
        if (layoutInflater == null) {
            kb.m("inflater");
            throw null;
        }
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(layoutInflater, R.layout.fragment_invitation_link, null, false);
        kb.e(viewDataBindingInflate, "inflate(inflater, R.layo…tation_link, null, false)");
        FragmentInvitationLinkBinding fragmentInvitationLinkBinding = (FragmentInvitationLinkBinding) viewDataBindingInflate;
        this.q = fragmentInvitationLinkBinding;
        fragmentInvitationLinkBinding.setViewModel(P2());
        FragmentInvitationLinkBinding fragmentInvitationLinkBinding2 = this.q;
        if (fragmentInvitationLinkBinding2 != null) {
            fragmentInvitationLinkBinding2.setLifecycleOwner(this);
        } else {
            kb.m("binding");
            throw null;
        }
    }

    public final void R2() {
        LayoutInflater layoutInflater = this.p;
        if (layoutInflater == null) {
            kb.m("inflater");
            throw null;
        }
        NoConnectionLayoutBinding noConnectionLayoutBindingInflate = NoConnectionLayoutBinding.inflate(layoutInflater);
        kb.e(noConnectionLayoutBindingInflate, "inflate(inflater)");
        this.y = noConnectionLayoutBindingInflate;
        noConnectionLayoutBindingInflate.getRoot().setBackgroundColor(qk3.b().S1(this.h));
        noConnectionLayoutBindingInflate.title.setTextColor(qk3.b().Q1(this.h));
        noConnectionLayoutBindingInflate.icon.setImageDrawable(qk3.b().G1(this.h));
        noConnectionLayoutBindingInflate.retry.setOnClickListener(new wk1(noConnectionLayoutBindingInflate, this, 0));
    }

    @Override // defpackage.rb1, defpackage.t42, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        kb.f(context, "mactivity");
        super.onAttach(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kb.e(layoutInflaterFrom, "from(context)");
        this.p = layoutInflaterFrom;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        InvitationLinkViewModel invitationLinkViewModelP2 = P2();
        invitationLinkViewModelP2.getClass();
        invitationLinkViewModelP2.a.setValue(configuration);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Q2();
        P2().h.observe(this, new Observer() { // from class: al1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                bl1 bl1Var = this.a;
                int i = bl1.A;
                kb.f(bl1Var, "this$0");
                ma0.c(bl1Var.h, "Taaghche Invitation Link", (String) obj);
                Toast.makeText(bl1Var.h, bl1Var.getString(R.string.copy_invitation_link), 1).show();
            }
        });
        int i = 0;
        P2().i.observe(this, new zk1(this, i));
        P2().e.observe(this, new xk1(this, i));
        P2().a.observe(this, new yk1(this, i));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FrameLayout frameLayout = new FrameLayout(this.h);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = this.s;
        if (frameLayout2 != null) {
            FragmentInvitationLinkBinding fragmentInvitationLinkBinding = this.q;
            if (fragmentInvitationLinkBinding == null) {
                kb.m("binding");
                throw null;
            }
            frameLayout2.addView(fragmentInvitationLinkBinding.getRoot());
        }
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.z.clear();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return "";
    }
}
