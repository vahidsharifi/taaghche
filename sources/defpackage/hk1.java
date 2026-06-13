package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.c;
import com.google.android.material.tabs.c.a;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentInvitationBinding;
import ir.mservices.mybook.invitation.main.InvitationViewModel;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class hk1 extends pb1 {
    public static final /* synthetic */ int z = 0;
    public View p;
    public FragmentInvitationBinding q;
    public LayoutInflater r;
    public final bq1 s;
    public Map<Integer, View> y = new LinkedHashMap();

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

    public hk1() {
        bq1 bq1VarP = t81.p(new b(new a(this)));
        this.s = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(InvitationViewModel.class), new c(bq1VarP), new d(bq1VarP), new e(this, bq1VarP));
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        FragmentInvitationBinding fragmentInvitationBinding = this.q;
        if (fragmentInvitationBinding == null) {
            kb.m("binding");
            throw null;
        }
        fragmentInvitationBinding.getRoot().setBackground(mcVar.L(this.h));
        FragmentInvitationBinding fragmentInvitationBinding2 = this.q;
        if (fragmentInvitationBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        fragmentInvitationBinding2.divider.setBackgroundColor(mcVar.u0(this.h));
        FragmentInvitationBinding fragmentInvitationBinding3 = this.q;
        if (fragmentInvitationBinding3 == null) {
            kb.m("binding");
            throw null;
        }
        fragmentInvitationBinding3.tabLayout.setBackgroundColor(mcVar.S1(this.h));
        FragmentInvitationBinding fragmentInvitationBinding4 = this.q;
        if (fragmentInvitationBinding4 == null) {
            kb.m("binding");
            throw null;
        }
        TabLayout tabLayout = fragmentInvitationBinding4.tabLayout;
        int iS = mcVar.S(this.h);
        int iQ1 = mcVar.Q1(this.h);
        tabLayout.getClass();
        tabLayout.setTabTextColors(TabLayout.g(iS, iQ1));
    }

    @Override // defpackage.pb1, defpackage.t42, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        kb.f(context, "mactivity");
        super.onAttach(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kb.e(layoutInflaterFrom, "from(context)");
        this.r = layoutInflaterFrom;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = this.r;
        if (layoutInflater == null) {
            kb.m("inflater");
            throw null;
        }
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(layoutInflater, R.layout.fragment_invitation, null, false);
        kb.e(viewDataBindingInflate, "inflate(inflater, R.layo…_invitation, null, false)");
        FragmentInvitationBinding fragmentInvitationBinding = (FragmentInvitationBinding) viewDataBindingInflate;
        this.q = fragmentInvitationBinding;
        fragmentInvitationBinding.setViewModel((InvitationViewModel) this.s.getValue());
        FragmentInvitationBinding fragmentInvitationBinding2 = this.q;
        if (fragmentInvitationBinding2 != null) {
            fragmentInvitationBinding2.setLifecycleOwner(this);
        } else {
            kb.m("binding");
            throw null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        View view = this.p;
        if (view != null) {
            return view;
        }
        FragmentInvitationBinding fragmentInvitationBinding = this.q;
        if (fragmentInvitationBinding == null) {
            kb.m("binding");
            throw null;
        }
        this.p = fragmentInvitationBinding.getRoot();
        MservicesActivity mservicesActivity = this.h;
        kb.e(mservicesActivity, "activity");
        ml1 ml1Var = new ml1(mservicesActivity);
        ml1Var.a = fm1.e(new nk1(), new bl1());
        FragmentInvitationBinding fragmentInvitationBinding2 = this.q;
        if (fragmentInvitationBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        fragmentInvitationBinding2.viewPager.setSaveEnabled(false);
        fragmentInvitationBinding2.viewPager.setAdapter(ml1Var);
        fragmentInvitationBinding2.viewPager.setCurrentItem(1, false);
        fragmentInvitationBinding2.viewPager.setUserInputEnabled(false);
        TabLayout tabLayout = fragmentInvitationBinding2.tabLayout;
        ViewPager2 viewPager2 = fragmentInvitationBinding2.viewPager;
        com.google.android.material.tabs.c cVar = new com.google.android.material.tabs.c(tabLayout, viewPager2, new cr1(this));
        if (cVar.e) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.Adapter<?> adapter = viewPager2.getAdapter();
        cVar.d = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        cVar.e = true;
        viewPager2.registerOnPageChangeCallback(new c.C0083c(tabLayout));
        c.d dVar = new c.d(viewPager2, true);
        cVar.f = dVar;
        tabLayout.a(dVar);
        c.a aVar = cVar.new a();
        cVar.g = aVar;
        cVar.d.registerAdapterDataObserver(aVar);
        cVar.a();
        tabLayout.o(viewPager2.getCurrentItem(), 0.0f, true, true);
        this.h.Z();
        return this.p;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.y.clear();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        String string = getString(R.string.invitation_friends);
        kb.e(string, "getString(R.string.invitation_friends)");
        return string;
    }
}
