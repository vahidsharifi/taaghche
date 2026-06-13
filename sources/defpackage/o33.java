package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.taaghche.features.search.databinding.FragmentSearchBinding;
import ir.taaghche.features.search.databinding.ItemSearchInputBinding;
import ir.taaghche.features.search.databinding.SearchResultBinding;
import ir.taaghche.features.search.main.SearchViewModel;
import ir.taaghche.features.search.ui.SearchHistoryView;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import ir.taaghche.features.search.ui.SearchResultView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class o33 extends ed1 {
    public static final /* synthetic */ int B = 0;
    public Map<Integer, View> A = new LinkedHashMap();
    public oi3 p;
    public final bq1 q;
    public FragmentSearchBinding r;
    public b33 s;
    public int y;
    public boolean z;

    @ie0(c = "ir.taaghche.features.search.main.SearchFragment$configSearchHistoryOrQuickLinkItem$1", f = "SearchFragment.kt", l = {220, 222, 226}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public ArrayList a;
        public int b;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;

        /* JADX INFO: renamed from: o33$a$a, reason: collision with other inner class name */
        @ie0(c = "ir.taaghche.features.search.main.SearchFragment$configSearchHistoryOrQuickLinkItem$1$1", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0163a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ o33 b;
            public final /* synthetic */ List<jp> c;
            public final /* synthetic */ List<l32> d;
            public final /* synthetic */ boolean e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0163a(boolean z, o33 o33Var, List<? extends jp> list, List<l32> list2, boolean z2, x90<? super C0163a> x90Var) {
                super(2, x90Var);
                this.a = z;
                this.b = o33Var;
                this.c = list;
                this.d = list2;
                this.e = z2;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new C0163a(this.a, this.b, this.c, this.d, this.e, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                return ((C0163a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
            @Override // defpackage.zi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 237
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: o33.a.C0163a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, x90<? super a> x90Var) {
            super(2, x90Var);
            this.d = z;
            this.e = z2;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return o33.this.new a(this.d, this.e, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00d1 A[RETURN] */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: o33.a.invokeSuspend(java.lang.Object):java.lang.Object");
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

    @ie0(c = "ir.taaghche.features.search.main.SearchFragment$startSearch$1", f = "SearchFragment.kt", l = {668}, m = "invokeSuspend")
    public static final class g extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ String c;

        public static final class a<T> implements vz0 {
            public final /* synthetic */ o33 a;
            public final /* synthetic */ String b;

            public a(o33 o33Var, String str) {
                this.a = o33Var;
                this.b = str;
            }

            @Override // defpackage.vz0
            public final Object emit(Object obj, x90 x90Var) {
                zx2 zx2Var = (zx2) obj;
                if (zx2Var instanceof zx2.c) {
                    fi0 fi0Var = ql0.a;
                    return m80.k(lz1.a, new x33(this.a, zx2Var, this.b, null), x90Var);
                }
                if (zx2Var instanceof zx2.b) {
                    o33 o33Var = this.a;
                    int i = o33.B;
                    o33Var.Z2(true);
                } else if (zx2Var instanceof zx2.a) {
                    fi0 fi0Var2 = ql0.a;
                    return m80.k(lz1.a, new y33(zx2Var, this.a, null), x90Var);
                }
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, x90<? super g> x90Var) {
            super(2, x90Var);
            this.c = str;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return o33.this.new g(this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((g) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                o33 o33Var = o33.this;
                int i2 = o33.B;
                if (kb.a(o33Var.U2().f, this.c)) {
                    return jq3.a;
                }
                SearchViewModel searchViewModelU2 = o33.this.U2();
                String str = this.c;
                searchViewModelU2.getClass();
                kb.f(str, FirebaseAnalytics.Param.TERM);
                c13 c13Var = new c13(new n53(searchViewModelU2, str, null));
                a aVar = new a(o33.this, this.c);
                this.a = 1;
                if (c13Var.collect(aVar, this) == ya0Var) {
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

    public o33() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(SearchViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
        this.y = 2;
    }

    public static final ry0 P2(o33 o33Var, int i, int i2, String str, String str2) {
        o33Var.getClass();
        ry0 ry0Var = new ry0();
        ry0Var.refId = str2;
        ry0Var.addItem(i, i2, str);
        return ry0Var;
    }

    public static final void Q2(o33 o33Var, boolean z, hy hyVar) {
        SearchQuickLinksView searchQuickLinksView;
        SearchQuickLinksView searchQuickLinksView2;
        if (z) {
            FragmentSearchBinding fragmentSearchBinding = o33Var.r;
            if (fragmentSearchBinding == null || (searchQuickLinksView2 = fragmentSearchBinding.rootCategoryView) == null) {
                return;
            }
            kb.f(hyVar, "category");
            p43 p43Var = searchQuickLinksView2.a;
            if (p43Var != null) {
                p43Var.c(hyVar);
                return;
            }
            return;
        }
        FragmentSearchBinding fragmentSearchBinding2 = o33Var.r;
        if (fragmentSearchBinding2 == null || (searchQuickLinksView = fragmentSearchBinding2.subcategoryView) == null) {
            return;
        }
        kb.f(hyVar, "category");
        p43 p43Var2 = searchQuickLinksView.a;
        if (p43Var2 != null) {
            p43Var2.c(hyVar);
        }
    }

    public static final void R2(o33 o33Var, ry0 ry0Var) {
        b33 b33Var = o33Var.s;
        if (b33Var != null) {
            ((MainActivity) b33Var).a1(ry0Var, 0);
        }
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return true;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        SearchQuickLinksView searchQuickLinksView;
        p43 p43Var;
        SearchQuickLinksView searchQuickLinksView2;
        p43 p43Var2;
        SearchHistoryView searchHistoryView;
        SearchResultView searchResultView;
        LinearLayoutCompat linearLayoutCompat;
        TextView textView;
        RecyclerView recyclerView;
        carbon.widget.RecyclerView recyclerView2;
        ItemSearchInputBinding itemSearchInputBinding;
        kb.f(mcVar, "appTheme");
        FragmentSearchBinding fragmentSearchBinding = this.r;
        if (fragmentSearchBinding != null && (itemSearchInputBinding = fragmentSearchBinding.rootSearchInput) != null) {
            itemSearchInputBinding.topLinear.setBackground(mcVar.L(this.h));
            itemSearchInputBinding.searchPanel.setBackgroundColor(mcVar.r0(this.h));
            DrawableCompat.setTint(DrawableCompat.wrap(itemSearchInputBinding.btnSearchIcon.getDrawable()), mcVar.F1(this.h));
            DrawableCompat.setTint(DrawableCompat.wrap(itemSearchInputBinding.btnCloseSearch.getDrawable()), mcVar.F1(this.h));
            EditText editText = itemSearchInputBinding.txtSearch;
            editText.setTextColor(mcVar.Q1(this.h));
            editText.setHintTextColor(mcVar.S(this.h));
            editText.setHighlightColor(ContextCompat.getColor(this.h, R.color.green_light));
        }
        FragmentSearchBinding fragmentSearchBinding2 = this.r;
        if (fragmentSearchBinding2 != null && (searchResultView = fragmentSearchBinding2.searchResultView) != null) {
            SearchResultBinding searchResultBinding = searchResultView.b;
            if (searchResultBinding != null && (recyclerView2 = searchResultBinding.categoryRCV) != null) {
                recyclerView2.setBackgroundColor(mcVar.S1(searchResultView.getContext()));
            }
            SearchResultBinding searchResultBinding2 = searchResultView.b;
            if (searchResultBinding2 != null && (recyclerView = searchResultBinding2.searchRCV) != null) {
                recyclerView.setBackgroundColor(mcVar.S1(searchResultView.getContext()));
            }
            SearchResultBinding searchResultBinding3 = searchResultView.b;
            if (searchResultBinding3 != null && (textView = searchResultBinding3.txtMessage) != null) {
                textView.setTextColor(mcVar.Q1(searchResultView.getContext()));
            }
            SearchResultBinding searchResultBinding4 = searchResultView.b;
            if (searchResultBinding4 != null && (linearLayoutCompat = searchResultBinding4.bottomLayout) != null) {
                linearLayoutCompat.setBackgroundColor(qk3.b().S1(searchResultView.getContext()));
            }
            ux uxVar = searchResultView.d;
            if (uxVar != null) {
                uxVar.notifyDataSetChanged();
            }
            nh3 nh3Var = searchResultView.e;
            if (nh3Var != null) {
                nh3Var.notifyDataSetChanged();
            }
        }
        FragmentSearchBinding fragmentSearchBinding3 = this.r;
        if (fragmentSearchBinding3 != null && (searchHistoryView = fragmentSearchBinding3.searchHistoryView) != null) {
            oq1 oq1Var = searchHistoryView.i;
            if (oq1Var != null) {
                oq1Var.notifyDataSetChanged();
            }
            i43 i43Var = searchHistoryView.j;
            if (i43Var != null) {
                i43Var.notifyDataSetChanged();
            }
            RecyclerView recyclerView3 = searchHistoryView.e;
            if (recyclerView3 != null) {
                recyclerView3.setBackground(mcVar.L(searchHistoryView.getContext()));
            }
            RecyclerView recyclerView4 = searchHistoryView.f;
            if (recyclerView4 != null) {
                recyclerView4.setBackground(mcVar.L(searchHistoryView.getContext()));
            }
            android.widget.TextView textView2 = searchHistoryView.b;
            if (textView2 != null) {
                textView2.setTextColor(mcVar.o1(searchHistoryView.getContext()));
            }
            TextView textView3 = searchHistoryView.c;
            if (textView3 != null) {
                textView3.setTextColor(mcVar.o1(searchHistoryView.getContext()));
            }
            TextView textView4 = searchHistoryView.d;
            if (textView4 != null) {
                textView4.setTextColor(mcVar.o1(searchHistoryView.getContext()));
            }
        }
        FragmentSearchBinding fragmentSearchBinding4 = this.r;
        if (fragmentSearchBinding4 != null && (searchQuickLinksView2 = fragmentSearchBinding4.rootCategoryView) != null && (p43Var2 = searchQuickLinksView2.a) != null) {
            p43Var2.notifyDataSetChanged();
        }
        FragmentSearchBinding fragmentSearchBinding5 = this.r;
        if (fragmentSearchBinding5 == null || (searchQuickLinksView = fragmentSearchBinding5.subcategoryView) == null || (p43Var = searchQuickLinksView.a) == null) {
            return;
        }
        p43Var.notifyDataSetChanged();
    }

    public final void S2(int i) {
        this.y = i;
        a3();
    }

    public final void T2(boolean z, boolean z2) {
        m80.f(ic.b(ql0.c), null, 0, new a(z2, z, null), 3);
    }

    public final SearchViewModel U2() {
        return (SearchViewModel) this.q.getValue();
    }

    public final void V2() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        FragmentSearchBinding fragmentSearchBinding = this.r;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = null;
        ScrollView scrollView = fragmentSearchBinding != null ? fragmentSearchBinding.rootSearchHistory : null;
        boolean z = false;
        if (scrollView != null) {
            if (!(scrollView.getVisibility() == 0)) {
                z = true;
            }
        }
        if (z) {
            scrollView.setVisibility(8);
            return;
        }
        if (scrollView != null && (viewPropertyAnimatorAnimate = scrollView.animate()) != null) {
            viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setDuration(200L);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateInterpolator());
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setListener(new tv3(scrollView, 8));
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.start();
        }
    }

    public final void W2() {
        FragmentSearchBinding fragmentSearchBinding = this.r;
        ScrollView scrollView = fragmentSearchBinding != null ? fragmentSearchBinding.rootNoConnection : null;
        if (scrollView == null) {
            return;
        }
        scrollView.setVisibility(8);
    }

    public final void X2() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ItemSearchInputBinding itemSearchInputBinding;
        FragmentSearchBinding fragmentSearchBinding = this.r;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = null;
        View root = (fragmentSearchBinding == null || (itemSearchInputBinding = fragmentSearchBinding.rootSearchInput) == null) ? null : itemSearchInputBinding.getRoot();
        boolean z = false;
        if (root != null) {
            root.setVisibility(0);
        }
        FragmentSearchBinding fragmentSearchBinding2 = this.r;
        ShimmerFrameLayout shimmerFrameLayout = fragmentSearchBinding2 != null ? fragmentSearchBinding2.quickLinkShimmerContainer : null;
        if (shimmerFrameLayout != null) {
            if (!(shimmerFrameLayout.getVisibility() == 0)) {
                z = true;
            }
        }
        if (z) {
            shimmerFrameLayout.setVisibility(8);
            return;
        }
        if (shimmerFrameLayout != null && (viewPropertyAnimatorAnimate = shimmerFrameLayout.animate()) != null) {
            viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setDuration(200L);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateInterpolator());
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setListener(new tv3(shimmerFrameLayout, 8));
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.start();
        }
    }

    public final void Y2() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        FragmentSearchBinding fragmentSearchBinding = this.r;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = null;
        SearchResultView searchResultView = fragmentSearchBinding != null ? fragmentSearchBinding.searchResultView : null;
        boolean z = false;
        if (searchResultView != null) {
            if (!(searchResultView.getVisibility() == 0)) {
                z = true;
            }
        }
        if (z) {
            searchResultView.setVisibility(8);
            return;
        }
        if (searchResultView != null && (viewPropertyAnimatorAnimate = searchResultView.animate()) != null) {
            viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setDuration(200L);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateInterpolator());
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setListener(new tv3(searchResultView, 8));
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.start();
        }
    }

    public final boolean Z2(boolean z) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        if (wv2.m() && !z) {
            return true;
        }
        NoConnectionLayoutBinding noConnectionLayoutBindingInflate = NoConnectionLayoutBinding.inflate(LayoutInflater.from(getContext()));
        kb.e(noConnectionLayoutBindingInflate, "inflate(LayoutInflater.from(context))");
        FragmentSearchBinding fragmentSearchBinding = this.r;
        if (fragmentSearchBinding != null && (frameLayout2 = fragmentSearchBinding.frameNoConnection) != null) {
            frameLayout2.removeAllViews();
        }
        FragmentSearchBinding fragmentSearchBinding2 = this.r;
        if (fragmentSearchBinding2 != null && (frameLayout = fragmentSearchBinding2.frameNoConnection) != null) {
            frameLayout.addView(noConnectionLayoutBindingInflate.getRoot());
        }
        mc mcVarB = qk3.b();
        noConnectionLayoutBindingInflate.getRoot().setBackgroundColor(mcVarB.S1(this.h));
        noConnectionLayoutBindingInflate.title.setTextColor(mcVarB.Q1(this.h));
        noConnectionLayoutBindingInflate.icon.setImageDrawable(mcVarB.G1(this.h));
        ButtonWithLoading buttonWithLoading = noConnectionLayoutBindingInflate.retry;
        kb.e(buttonWithLoading, "retry");
        je0.D(buttonWithLoading, new qj(noConnectionLayoutBindingInflate, this, 2));
        S2(1);
        return false;
    }

    public final void a3() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        SearchQuickLinksView searchQuickLinksView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        int iB = t6.b(this.y);
        viewPropertyAnimatorAlpha = null;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = null;
        viewPropertyAnimatorAlpha = null;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2 = null;
        viewPropertyAnimatorAlpha = null;
        ViewPropertyAnimator viewPropertyAnimatorAlpha3 = null;
        if (iB == 0) {
            FragmentSearchBinding fragmentSearchBinding = this.r;
            ScrollView scrollView = fragmentSearchBinding != null ? fragmentSearchBinding.rootNoConnection : null;
            if (scrollView != null) {
                scrollView.setVisibility(0);
            }
            X2();
            V2();
            Y2();
            return;
        }
        if (iB == 1) {
            W2();
            V2();
            Y2();
            FragmentSearchBinding fragmentSearchBinding2 = this.r;
            qk2.s((fragmentSearchBinding2 == null || (searchQuickLinksView = fragmentSearchBinding2.rootCategoryView) == null) ? null : searchQuickLinksView.getRootView());
            if (Z2(false)) {
                LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new k33(this, null));
            }
            b3();
            FragmentSearchBinding fragmentSearchBinding3 = this.r;
            ShimmerFrameLayout shimmerFrameLayout = fragmentSearchBinding3 != null ? fragmentSearchBinding3.quickLinkShimmerContainer : null;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setAlpha(0.0f);
            }
            if (shimmerFrameLayout != null && (viewPropertyAnimatorAnimate = shimmerFrameLayout.animate()) != null) {
                viewPropertyAnimatorAlpha3 = viewPropertyAnimatorAnimate.alpha(1.0f);
            }
            if (viewPropertyAnimatorAlpha3 != null) {
                viewPropertyAnimatorAlpha3.setDuration(700L);
            }
            if (viewPropertyAnimatorAlpha3 != null) {
                viewPropertyAnimatorAlpha3.setInterpolator(new DecelerateInterpolator());
            }
            if (viewPropertyAnimatorAlpha3 != null) {
                viewPropertyAnimatorAlpha3.setListener(new tv3(shimmerFrameLayout, 0));
            }
            if (viewPropertyAnimatorAlpha3 != null) {
                viewPropertyAnimatorAlpha3.start();
                return;
            }
            return;
        }
        if (iB == 2) {
            W2();
            X2();
            V2();
            b3();
            FragmentSearchBinding fragmentSearchBinding4 = this.r;
            SearchResultView searchResultView = fragmentSearchBinding4 != null ? fragmentSearchBinding4.searchResultView : null;
            if (searchResultView != null) {
                searchResultView.setAlpha(0.0f);
            }
            if (searchResultView != null && (viewPropertyAnimatorAnimate2 = searchResultView.animate()) != null) {
                viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f);
            }
            if (viewPropertyAnimatorAlpha2 != null) {
                viewPropertyAnimatorAlpha2.setDuration(700L);
            }
            if (viewPropertyAnimatorAlpha2 != null) {
                viewPropertyAnimatorAlpha2.setInterpolator(new DecelerateInterpolator());
            }
            if (viewPropertyAnimatorAlpha2 != null) {
                viewPropertyAnimatorAlpha2.setListener(new tv3(searchResultView, 0));
            }
            if (viewPropertyAnimatorAlpha2 != null) {
                viewPropertyAnimatorAlpha2.start();
                return;
            }
            return;
        }
        if (iB != 3) {
            if (iB != 4) {
                return;
            }
            W2();
            Y2();
            X2();
            V2();
            b3();
            return;
        }
        W2();
        Y2();
        X2();
        m80.f(ic.b(ql0.c), null, 0, new n33(this, null), 3);
        b3();
        FragmentSearchBinding fragmentSearchBinding5 = this.r;
        ScrollView scrollView2 = fragmentSearchBinding5 != null ? fragmentSearchBinding5.rootSearchHistory : null;
        if (scrollView2 != null) {
            scrollView2.setAlpha(0.0f);
        }
        if (scrollView2 != null) {
            scrollView2.scrollTo(0, 0);
        }
        if (scrollView2 != null && (viewPropertyAnimatorAnimate3 = scrollView2.animate()) != null) {
            viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate3.alpha(1.0f);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setDuration(1000L);
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setInterpolator(new DecelerateInterpolator());
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.setListener(new tv3(scrollView2, 0));
        }
        if (viewPropertyAnimatorAlpha != null) {
            viewPropertyAnimatorAlpha.start();
        }
    }

    public final void b3() {
        ItemSearchInputBinding itemSearchInputBinding;
        FragmentSearchBinding fragmentSearchBinding = this.r;
        View root = (fragmentSearchBinding == null || (itemSearchInputBinding = fragmentSearchBinding.rootSearchInput) == null) ? null : itemSearchInputBinding.getRoot();
        if (root == null) {
            return;
        }
        root.setVisibility(0);
    }

    public final void c3(String str) {
        if (!(str.length() == 0) && str.length() >= 2 && Z2(false)) {
            if (this.y != 3) {
                S2(3);
            }
            LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new g(str, null));
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Z2(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        FragmentSearchBinding fragmentSearchBinding = this.r;
        if (fragmentSearchBinding != null) {
            View root = fragmentSearchBinding.getRoot();
            kb.e(root, "binding.root");
            return root;
        }
        FragmentSearchBinding fragmentSearchBindingInflate = FragmentSearchBinding.inflate(layoutInflater);
        this.r = fragmentSearchBindingInflate;
        kb.c(fragmentSearchBindingInflate);
        EditText editText = fragmentSearchBindingInflate.rootSearchInput.txtSearch;
        kb.e(editText, "binding.rootSearchInput.txtSearch");
        db2 db2Var = new db2(new kk3(editText));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        v13 v13Var = c23.b;
        if (timeUnit == null) {
            throw new NullPointerException("unit is null");
        }
        if (v13Var == null) {
            throw new NullPointerException("scheduler is null");
        }
        new za2(db2Var, v13Var).d(v5.a()).h(c23.c).f(new gp1(new d33(this, 0), new e33(this, 0)));
        FragmentSearchBinding fragmentSearchBinding2 = this.r;
        kb.c(fragmentSearchBinding2);
        fragmentSearchBinding2.rootCategoryView.setStartAnimationDelegate(new i33(this));
        fragmentSearchBinding2.rootCategoryView.setOpenBookDelegate(new j33(this));
        FragmentSearchBinding fragmentSearchBinding3 = this.r;
        kb.c(fragmentSearchBinding3);
        fragmentSearchBinding3.subcategoryView.setStartAnimationDelegate(new r33(this));
        fragmentSearchBinding3.subcategoryView.setOpenBookDelegate(new s33(this));
        FragmentSearchBinding fragmentSearchBinding4 = this.r;
        kb.c(fragmentSearchBinding4);
        fragmentSearchBinding4.rootCategoryView.setOnItemClickListener(new v33(this));
        FragmentSearchBinding fragmentSearchBinding5 = this.r;
        kb.c(fragmentSearchBinding5);
        View root2 = fragmentSearchBinding5.getRoot();
        kb.e(root2, "binding.root");
        return root2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.A.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (U2().d()) {
            return;
        }
        if (U2().f.length() == 0) {
            int i = this.y;
            if (i == 5 || i == 3) {
                this.z = false;
                this.y = 2;
            }
        }
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ItemSearchInputBinding itemSearchInputBinding;
        ImageView imageView;
        ItemSearchInputBinding itemSearchInputBinding2;
        EditText editText;
        ItemSearchInputBinding itemSearchInputBinding3;
        EditText editText2;
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        int i = 1;
        if (!this.z) {
            this.z = true;
            if (Z2(false)) {
                a3();
            }
        }
        FragmentSearchBinding fragmentSearchBinding = this.r;
        kb.c(fragmentSearchBinding);
        fragmentSearchBinding.searchResultView.setOnCategoryItemClick(new h33(this));
        FragmentSearchBinding fragmentSearchBinding2 = this.r;
        kb.c(fragmentSearchBinding2);
        fragmentSearchBinding2.searchResultView.setOnSuggestionItemClick(new t33(this));
        FragmentSearchBinding fragmentSearchBinding3 = this.r;
        if (fragmentSearchBinding3 != null && (itemSearchInputBinding3 = fragmentSearchBinding3.rootSearchInput) != null && (editText2 = itemSearchInputBinding3.txtSearch) != null) {
            editText2.setOnEditorActionListener(new y3(this, i));
        }
        FragmentSearchBinding fragmentSearchBinding4 = this.r;
        if (fragmentSearchBinding4 != null && (itemSearchInputBinding2 = fragmentSearchBinding4.rootSearchInput) != null && (editText = itemSearchInputBinding2.txtSearch) != null) {
            editText.setOnTouchListener(new View.OnTouchListener() { // from class: f33
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    o33 o33Var = this.a;
                    int i2 = o33.B;
                    kb.f(o33Var, "this$0");
                    if (motionEvent.getAction() == 1) {
                        int iE = o33Var.U2().c.e();
                        if (iE == -1) {
                            iE = 0;
                        }
                        y23 y23Var = ic.a;
                        if (y23Var != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("user_id", iE);
                            y23Var.c("sch_click_searchbox", bundle2);
                        }
                        if (o33Var.y == 2) {
                            o33Var.T2(true, false);
                        }
                    }
                    return false;
                }
            });
        }
        FragmentSearchBinding fragmentSearchBinding5 = this.r;
        if (fragmentSearchBinding5 == null || (itemSearchInputBinding = fragmentSearchBinding5.rootSearchInput) == null || (imageView = itemSearchInputBinding.btnCloseSearch) == null) {
            return;
        }
        imageView.setOnClickListener(new br1(this, 7));
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // defpackage.t42
    public final boolean u2() {
        boolean z;
        FragmentSearchBinding fragmentSearchBinding = this.r;
        kb.c(fragmentSearchBinding);
        SearchQuickLinksView searchQuickLinksView = fragmentSearchBinding.subcategoryView;
        p43 p43Var = searchQuickLinksView.a;
        if (p43Var == null || (z = p43Var.d) || z || !(!p43Var.c.isEmpty())) {
            return false;
        }
        Integer num = 0;
        int iIntValue = num.intValue();
        int i = SearchQuickLinksView.i;
        searchQuickLinksView.e(iIntValue, new q43(new xs2(), searchQuickLinksView), false);
        p43Var.d = true;
        return true;
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        String string = getString(R.string.search);
        kb.e(string, "getString(R.string.search)");
        return string;
    }
}
