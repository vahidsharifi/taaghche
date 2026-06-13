package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.fn3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentTransactionsBinding;
import ir.mservices.mybook.transaction.TransactionViewModel;
import ir.taaghche.generics.base.MservicesActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ln3 extends sd1 implements nn3 {
    public static final /* synthetic */ int y = 0;
    public final bq1 p;
    public FragmentTransactionsBinding q;
    public final dn3 r;
    public Map<Integer, View> s = new LinkedHashMap();

    @ie0(c = "ir.mservices.mybook.transaction.TransactionFragment$onViewCreated$1", f = "TransactionFragment.kt", l = {63}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;

        /* JADX INFO: renamed from: ln3$a$a, reason: collision with other inner class name */
        public static final class C0161a<T> implements vz0 {
            public final /* synthetic */ ln3 a;

            public C0161a(ln3 ln3Var) {
                this.a = ln3Var;
            }

            @Override // defpackage.vz0
            public final Object emit(Object obj, x90 x90Var) {
                fn3 fn3Var = (fn3) obj;
                if (kb.a(fn3Var, fn3.a.a)) {
                    final ln3 ln3Var = this.a;
                    FragmentTransactionsBinding fragmentTransactionsBinding = ln3Var.q;
                    kb.c(fragmentTransactionsBinding);
                    FragmentTransactionsBinding fragmentTransactionsBinding2 = ln3Var.q;
                    kb.c(fragmentTransactionsBinding2);
                    fragmentTransactionsBinding2.buttonWithLoadingShop.setOnClickListener(new lz0(ln3Var, 8));
                    RecyclerView recyclerView = fragmentTransactionsBinding.rvPaymentRecords;
                    recyclerView.setItemAnimator(null);
                    ln3Var.postponeEnterTransition();
                    recyclerView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: hn3
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            ln3 ln3Var2 = ln3Var;
                            int i = ln3.y;
                            kb.f(ln3Var2, "this$0");
                            ln3Var2.startPostponedEnterTransition();
                            return true;
                        }
                    });
                    dn3 dn3Var = ln3Var.r;
                    recyclerView.setAdapter(dn3Var.withLoadStateFooter(new ke2(dn3Var)));
                    fragmentTransactionsBinding.swipeRefreshTransaction.setOnRefreshListener(new z70(ln3Var));
                    fragmentTransactionsBinding.srlEmptyList.setOnRefreshListener(new ek3(ln3Var));
                    LifecycleOwner viewLifecycleOwner = ln3Var.getViewLifecycleOwner();
                    kb.e(viewLifecycleOwner, "viewLifecycleOwner");
                    m80.f(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, 0, new in3(ln3Var, null), 3);
                    LifecycleOwner viewLifecycleOwner2 = ln3Var.getViewLifecycleOwner();
                    kb.e(viewLifecycleOwner2, "viewLifecycleOwner");
                    m80.f(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, 0, new jn3(ln3Var, null), 3);
                    ln3Var.r.addLoadStateListener(new kn3(ln3Var));
                    mc mcVarB = qk3.b();
                    kb.e(mcVarB, "getCurrentTheme()");
                    ln3Var.N2(mcVarB);
                } else if (fn3Var instanceof fn3.b) {
                    ln3 ln3Var2 = this.a;
                    int i = ((fn3.b) fn3Var).a;
                    int i2 = ln3.y;
                    MservicesActivity mservicesActivity = ln3Var2.h;
                    kb.d(mservicesActivity, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
                    ((MainActivity) mservicesActivity).J0(i, null, 0);
                }
                return jq3.a;
            }
        }

        public a(x90<? super a> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return ln3.this.new a(x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                tz0<fn3> tz0Var = ln3.this.P2().e;
                C0161a c0161a = new C0161a(ln3.this);
                this.a = 1;
                if (tz0Var.collect(c0161a, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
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

    public ln3() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.p = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(TransactionViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
        this.r = new dn3(this);
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return true;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        FragmentTransactionsBinding fragmentTransactionsBinding = this.q;
        kb.c(fragmentTransactionsBinding);
        fragmentTransactionsBinding.getRoot().setBackground(mcVar.L(getContext()));
        fragmentTransactionsBinding.tvHint.setTextColor(mcVar.o1(getContext()));
        fragmentTransactionsBinding.tvHint3.setTextColor(mcVar.o1(getContext()));
        fragmentTransactionsBinding.tvHint2.setTextColor(mcVar.o1(getContext()));
        fragmentTransactionsBinding.clTransactionContent.setBackgroundColor(mcVar.w1(getContext()));
        ImageView imageView = fragmentTransactionsBinding.ivEmptyList;
        getContext();
        imageView.setImageResource(mcVar.t1());
    }

    public final TransactionViewModel P2() {
        return (TransactionViewModel) this.p.getValue();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentTransactionsBinding fragmentTransactionsBindingInflate = FragmentTransactionsBinding.inflate(layoutInflater, viewGroup, false);
        this.q = fragmentTransactionsBindingInflate;
        kb.c(fragmentTransactionsBindingInflate);
        return fragmentTransactionsBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.q = null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.s.clear();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kb.e(viewLifecycleOwner, "viewLifecycleOwner");
        LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner).launchWhenCreated(new a(null));
        TransactionViewModel transactionViewModelP2 = P2();
        transactionViewModelP2.getClass();
        m80.f(ViewModelKt.getViewModelScope(transactionViewModelP2), null, 0, new rn3(transactionViewModelP2, null), 3);
    }

    @Override // defpackage.nn3
    public final void w0(int i) {
        TransactionViewModel transactionViewModelP2 = P2();
        transactionViewModelP2.getClass();
        m80.f(ViewModelKt.getViewModelScope(transactionViewModelP2), null, 0, new tn3(transactionViewModelP2, i, null), 3);
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        String string = getString(R.string.transaction);
        kb.e(string, "getString(R.string.transaction)");
        return string;
    }
}
